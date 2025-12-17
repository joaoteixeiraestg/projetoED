package estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para a LinkedQueue
 */
public class LinkedQueueTest {

    private LinkedQueue<String> queue;

    @BeforeEach
    public void setUp() {
        queue = new LinkedQueue<>();
    }

    @Test
    public void testQueueVazia() {
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    public void testEnqueue() {
        queue.enqueue("A");
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
    }

    @Test
    public void testEnqueueMultiplos() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        assertEquals(3, queue.size());
    }

    @Test
    public void testDequeue() {
        queue.enqueue("A");
        queue.enqueue("B");
        String elemento = queue.dequeue();
        assertEquals("A", elemento);
        assertEquals(1, queue.size());
    }

    @Test
    public void testDequeueOrdemFIFO() {
        // FIFO = First In First Out
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        assertEquals("C", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testFirst() {
        queue.enqueue("A");
        queue.enqueue("B");
        String elemento = queue.first();
        assertEquals("A", elemento);
        // first nao remove
        assertEquals(2, queue.size());
    }

    @Test
    public void testDequeueQueueVazia() {
        assertThrows(EmptyCollectionException.class, () -> {
            queue.dequeue();
        });
    }

    @Test
    public void testFirstQueueVazia() {
        assertThrows(EmptyCollectionException.class, () -> {
            queue.first();
        });
    }
}

