
package whitebox;
import com.example.todo.model.Task;
import com.example.todo.service.ToDoService;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class WhiteBoxTests {
    private ToDoService svc;

    @BeforeEach
    void setup() {
        svc = new ToDoService();
        svc.clearAll();
    }

    @Test
    void constructorValidation_branch_titleEmpty() {
        assertThrows(IllegalArgumentException.class, () -> svc.addTask(" ", null, "baja"));
    }

    @Test
    void switchCases_priorityFromString_allCases() {
        Task a = svc.addTask("A", null, "alta");
        Task b = svc.addTask("B", null, "media");
        Task c = svc.addTask("C", null, "baja");
        List<Task> all = svc.listAll();
        assertEquals(3, all.size());
    }

    @Test
    void loopWithZeroOneN() {
        // 0 elements
        assertTrue(svc.listAll().isEmpty());

        // 1 element
        svc.addTask("Uno", "", "alta");
        assertEquals(1, svc.listAll().size());

        // N elements
        for (int i = 0; i < 5; i++) svc.addTask("T"+i, "", "baja");
        assertEquals(6, svc.listAll().size());
    }

    @Test
    void completeNonExisting_throws() {
        assertThrows(NoSuchElementException.class, () -> svc.completeTask(1000));
    }

    @Test
    void internalIdIncrementing_and_delete_removesCorrect() {
        Task t1 = svc.addTask("t1", "", "alta");
        Task t2 = svc.addTask("t2", "", "baja");
        assertEquals(t1.getId() + 1, t2.getId());
        svc.deleteTask(t1.getId());
        assertEquals(1, svc.internalCount());
    }
}
