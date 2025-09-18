
package graybox;
import com.example.todo.model.Task;
import com.example.todo.service.ToDoService;
import org.junit.jupiter.api.*;

import java.util.concurrent.CountDownLatch;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

public class GrayBoxTests {
    private ToDoService svc;

    @BeforeEach
    void setup() {
        svc = new ToDoService();
        svc.clearAll();
    }

    @Test
    void integration_stateAfterDelete() {
        Task t = svc.addTask("x", "desc", "media");
        int id = t.getId();
        assertEquals(1, svc.internalCount());
        svc.deleteTask(id);
        assertEquals(0, svc.internalCount());
        assertTrue(svc.listByState(false).isEmpty());
    }

    @Test
    void performance_1000Tasks_quickly() {
        long start = System.currentTimeMillis();
        IntStream.range(0, 1000).forEach(i -> svc.addTask("t"+i, "d", "baja"));
        long took = System.currentTimeMillis() - start;
        assertEquals(1000, svc.internalCount());
        
        assertTrue(took < 5000, "Took too long: " + took + "ms");
    }

    @Test
    void concurrency_basic_addsConcurrently() throws InterruptedException {
        int threads = 10;
        int perThread = 100;
        CountDownLatch done = new CountDownLatch(threads);
        for (int t=0; t<threads; t++) {
            new Thread(() -> {
                for (int i=0;i<perThread;i++) svc.addTask("c", "", "alta");
                done.countDown();
            }).start();
        }
        done.await();
        assertEquals(threads * perThread, svc.internalCount());
    }
}
