package estruturas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para o LinearNode
 */
public class LinearNodeTest {

    @Test
    public void testCriarNoVazio() {
        LinearNode<String> node = new LinearNode<>();
        assertNull(node.getElement());
        assertNull(node.getNext());
    }

    @Test
    public void testCriarNoComElemento() {
        LinearNode<String> node = new LinearNode<>("A");
        assertEquals("A", node.getElement());
        assertNull(node.getNext());
    }

    @Test
    public void testSetElement() {
        LinearNode<String> node = new LinearNode<>();
        node.setElement("B");
        assertEquals("B", node.getElement());
    }

    @Test
    public void testSetNext() {
        LinearNode<String> node1 = new LinearNode<>("A");
        LinearNode<String> node2 = new LinearNode<>("B");
        node1.setNext(node2);
        assertEquals(node2, node1.getNext());
        assertEquals("B", node1.getNext().getElement());
    }

    @Test
    public void testLigarNos() {
        // criar lista: A -> B -> C
        LinearNode<String> nodeA = new LinearNode<>("A");
        LinearNode<String> nodeB = new LinearNode<>("B");
        LinearNode<String> nodeC = new LinearNode<>("C");

        nodeA.setNext(nodeB);
        nodeB.setNext(nodeC);

        assertEquals("B", nodeA.getNext().getElement());
        assertEquals("C", nodeA.getNext().getNext().getElement());
        assertNull(nodeC.getNext());
    }
}

