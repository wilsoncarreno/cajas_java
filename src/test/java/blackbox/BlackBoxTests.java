package blackbox;


import com.example.todo.model.Task;
import com.example.todo.service.ToDoService;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BlackBoxTests {
    private static ToDoService svc;

    @BeforeAll
    static void setup() {
        svc = new ToDoService();
    }

    @BeforeEach
    void clean() { svc.clearAll(); }

    @Test @Order(1)
    void addTaskWithoutTitle_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> svc.addTask("", "desc", "alta"));
    }

    @Test @Order(2)
    void addTaskInvalidPriority_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> svc.addTask("T", "D", "urgente"));
    }

    @Test @Order(3)
    void deleteNonExistentId_shouldThrow() {
        assertThrows(NoSuchElementException.class, () -> svc.deleteTask(999));
    }

    @Test @Order(4)
    void listOnEmpty_shouldReturnEmpty() {
        List<Task> all = svc.listAll();
        assertTrue(all.isEmpty());
    }

    @Test @Order(5)
    void fullFlow_add_list_complete_delete() {
        Task t = svc.addTask("Comprar", "leche", "alta");
        assertNotNull(t);
        assertEquals("Comprar", t.getTitle());
        assertEquals(1, svc.listAll().size());

        svc.completeTask(t.getId());
        assertTrue(svc.listByState(true).stream().anyMatch(task -> task.getId() == t.getId()));

        svc.deleteTask(t.getId());
        assertTrue(svc.listAll().isEmpty());
    }
}
