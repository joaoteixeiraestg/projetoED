package estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para a LinkedStack
 */
public class LinkedStackTest {

    private LinkedStack<String> stack;

    @BeforeEach
    public void setUp() {
        stack = new LinkedStack<>();
    }

    @Test
    public void testStackVazia() {
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    public void testPush() {
        stack.push("A");
        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
    }

    @Test
    public void testPushMultiplos() {
        stack.push("A");
        stack.push("B");
        stack.push("C");
        assertEquals(3, stack.size());
    }

    @Test
    public void testPop() {
        stack.push("A");
        stack.push("B");
        String elemento = stack.pop();
        assertEquals("B", elemento);
        assertEquals(1, stack.size());
    }

    @Test
    public void testPopOrdemLIFO() {
        // LIFO = Last In First Out
        stack.push("A");
        stack.push("B");
        stack.push("C");

        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testPeek() {
        stack.push("A");
        stack.push("B");
        String elemento = stack.peek();
        assertEquals("B", elemento);
        // peek nao remove
        assertEquals(2, stack.size());
    }

    @Test
    public void testPopStackVazia() {
        assertThrows(EmptyCollectionException.class, () -> {
            stack.pop();
        });
    }

    @Test
    public void testPeekStackVazia() {
        assertThrows(EmptyCollectionException.class, () -> {
            stack.peek();
        });
    }
}

