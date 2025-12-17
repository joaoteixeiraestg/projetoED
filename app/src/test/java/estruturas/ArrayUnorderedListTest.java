package estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;

/**
 * Testes para a ArrayUnorderedList
 */
public class ArrayUnorderedListTest {

    private ArrayUnorderedList<String> lista;

    @BeforeEach
    public void setUp() {
        lista = new ArrayUnorderedList<>();
    }

    @Test
    public void testListaVazia() {
        assertTrue(lista.isEmpty());
        assertEquals(0, lista.size());
    }

    @Test
    public void testAddToFront() {
        lista.addToFront("A");
        assertFalse(lista.isEmpty());
        assertEquals(1, lista.size());
        assertEquals("A", lista.first());
    }

    @Test
    public void testAddToRear() {
        lista.addToRear("A");
        assertFalse(lista.isEmpty());
        assertEquals(1, lista.size());
        assertEquals("A", lista.last());
    }

    @Test
    public void testAddToFrontMultiplos() {
        lista.addToFront("A");
        lista.addToFront("B");
        lista.addToFront("C");
        // ordem: C, B, A
        assertEquals("C", lista.first());
        assertEquals("A", lista.last());
    }

    @Test
    public void testAddToRearMultiplos() {
        lista.addToRear("A");
        lista.addToRear("B");
        lista.addToRear("C");
        // ordem: A, B, C
        assertEquals("A", lista.first());
        assertEquals("C", lista.last());
    }

    @Test
    public void testAddAfter() {
        lista.addToRear("A");
        lista.addToRear("C");
        lista.addAfter("B", "A");
        // ordem: A, B, C
        assertEquals(3, lista.size());
    }

    @Test
    public void testRemoveFirst() {
        lista.addToRear("A");
        lista.addToRear("B");
        String removido = lista.removeFirst();
        assertEquals("A", removido);
        assertEquals(1, lista.size());
    }

    @Test
    public void testRemoveLast() {
        lista.addToRear("A");
        lista.addToRear("B");
        String removido = lista.removeLast();
        assertEquals("B", removido);
        assertEquals(1, lista.size());
    }

    @Test
    public void testRemove() {
        lista.addToRear("A");
        lista.addToRear("B");
        lista.addToRear("C");
        String removido = lista.remove("B");
        assertEquals("B", removido);
        assertEquals(2, lista.size());
    }

    @Test
    public void testContains() {
        lista.addToRear("A");
        lista.addToRear("B");
        assertTrue(lista.contains("A"));
        assertTrue(lista.contains("B"));
        assertFalse(lista.contains("C"));
    }

    @Test
    public void testIterator() {
        lista.addToRear("A");
        lista.addToRear("B");
        lista.addToRear("C");

        Iterator<String> it = lista.iterator();
        assertTrue(it.hasNext());
        assertEquals("A", it.next());
        assertEquals("B", it.next());
        assertEquals("C", it.next());
        assertFalse(it.hasNext());
    }

    @Test
    public void testRemoveListaVazia() {
        assertThrows(EmptyCollectionException.class, () -> {
            lista.removeFirst();
        });
    }

    @Test
    public void testAddAfterNaoEncontrado() {
        lista.addToRear("A");
        assertThrows(ElementNotFoundException.class, () -> {
            lista.addAfter("B", "X");
        });
    }
}

