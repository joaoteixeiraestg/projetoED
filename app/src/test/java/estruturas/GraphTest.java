package estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;

/**
 * Testes para o Graph
 */
public class GraphTest {

    private Graph<String> grafo;

    @BeforeEach
    public void setUp() {
        grafo = new Graph<>();
    }

    @Test
    public void testGrafoVazio() {
        assertTrue(grafo.isEmpty());
        assertEquals(0, grafo.size());
    }

    @Test
    public void testAddVertex() {
        grafo.addVertex("A");
        assertFalse(grafo.isEmpty());
        assertEquals(1, grafo.size());
    }

    @Test
    public void testAddVertexMultiplos() {
        grafo.addVertex("A");
        grafo.addVertex("B");
        grafo.addVertex("C");
        assertEquals(3, grafo.size());
    }

    @Test
    public void testAddEdge() {
        grafo.addVertex("A");
        grafo.addVertex("B");
        grafo.addEdge("A", "B");
        // grafo nao dirigido - aresta nos dois sentidos
        assertEquals(2, grafo.size());
    }

    @Test
    public void testRemoveVertex() {
        grafo.addVertex("A");
        grafo.addVertex("B");
        grafo.removeVertex("A");
        assertEquals(1, grafo.size());
    }

    @Test
    public void testBFS() {
        // criar grafo simples: A -- B -- C
        grafo.addVertex("A");
        grafo.addVertex("B");
        grafo.addVertex("C");
        grafo.addEdge("A", "B");
        grafo.addEdge("B", "C");

        Iterator<String> it = grafo.iteratorBFS("A");
        assertTrue(it.hasNext());
        assertEquals("A", it.next());
        assertEquals("B", it.next());
        assertEquals("C", it.next());
        assertFalse(it.hasNext());
    }

    @Test
    public void testDFS() {
        // criar grafo simples: A -- B -- C
        grafo.addVertex("A");
        grafo.addVertex("B");
        grafo.addVertex("C");
        grafo.addEdge("A", "B");
        grafo.addEdge("B", "C");

        Iterator<String> it = grafo.iteratorDFS("A");
        assertTrue(it.hasNext());
        assertEquals("A", it.next());
        assertEquals("B", it.next());
        assertEquals("C", it.next());
        assertFalse(it.hasNext());
    }

    @Test
    public void testShortestPath() {
        // criar grafo: A -- B -- C
        //              |       |
        //              +-- D --+
        grafo.addVertex("A");
        grafo.addVertex("B");
        grafo.addVertex("C");
        grafo.addVertex("D");
        grafo.addEdge("A", "B");
        grafo.addEdge("B", "C");
        grafo.addEdge("A", "D");
        grafo.addEdge("D", "C");

        // caminho mais curto de A para C pode ser A-B-C ou A-D-C (ambos tamanho 2)
        Iterator<String> it = grafo.iteratorShortestPath("A", "C");
        assertTrue(it.hasNext());
        assertEquals("A", it.next());
        // proximo pode ser B ou D
        it.next();
        assertEquals("C", it.next());
    }

    @Test
    public void testIsConnected() {
        grafo.addVertex("A");
        grafo.addVertex("B");
        grafo.addVertex("C");
        grafo.addEdge("A", "B");
        grafo.addEdge("B", "C");
        assertTrue(grafo.isConnected());
    }

    @Test
    public void testIsNotConnected() {
        grafo.addVertex("A");
        grafo.addVertex("B");
        grafo.addVertex("C");
        grafo.addEdge("A", "B");
        // C nao esta ligado
        assertFalse(grafo.isConnected());
    }
}

