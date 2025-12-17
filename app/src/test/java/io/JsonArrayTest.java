package io;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;

/**
 * Testes para a classe JsonArray
 */
public class JsonArrayTest {

    private JsonArray array;

    @BeforeEach
    public void setUp() {
        array = new JsonArray();
    }

    @Test
    public void testCriarJsonArrayVazio() {
        assertNotNull(array);
        assertTrue(array.isEmpty());
        assertEquals(0, array.size());
    }

    @Test
    public void testAddElemento() {
        array.add("elemento");
        assertFalse(array.isEmpty());
        assertEquals(1, array.size());
    }

    @Test
    public void testAddMultiplosElementos() {
        array.add("A");
        array.add("B");
        array.add("C");
        assertEquals(3, array.size());
    }

    @Test
    public void testGetPorIndice() {
        array.add("primeiro");
        array.add("segundo");
        assertEquals("primeiro", array.get(0));
        assertEquals("segundo", array.get(1));
    }

    @Test
    public void testGetIndiceInvalido() {
        array.add("elemento");
        assertNull(array.get(10));
    }

    @Test
    public void testGetString() {
        array.add("texto");
        assertEquals("texto", array.getString(0));
    }

    @Test
    public void testGetInt() {
        array.add(42);
        assertEquals(42, array.getInt(0));
    }

    @Test
    public void testGetIntIndiceInvalido() {
        assertEquals(0, array.getInt(10));
    }

    @Test
    public void testAddNumeros() {
        array.add(10);
        array.add(20);
        array.add(30);
        assertEquals(10, array.getInt(0));
        assertEquals(20, array.getInt(1));
        assertEquals(30, array.getInt(2));
    }

    @Test
    public void testAddMisturado() {
        array.add("texto");
        array.add(123);
        array.add(true);
        assertEquals(3, array.size());
    }

    @Test
    public void testGetObject() {
        JsonObject obj = new JsonObject();
        obj.put("chave", "valor");
        array.add(obj);
        
        JsonObject recuperado = array.getObject(0);
        assertNotNull(recuperado);
        assertEquals("valor", recuperado.getString("chave"));
    }

    @Test
    public void testGetArray() {
        JsonArray inner = new JsonArray();
        inner.add("item");
        array.add(inner);
        
        JsonArray recuperado = array.getArray(0);
        assertNotNull(recuperado);
        assertEquals(1, recuperado.size());
    }

    @Test
    public void testGetObjectNull() {
        array.add("nao é objeto");
        assertNull(array.getObject(0));
    }

    @Test
    public void testGetArrayNull() {
        array.add("nao é array");
        assertNull(array.getArray(0));
    }

    @Test
    public void testIterator() {
        array.add("A");
        array.add("B");
        array.add("C");
        
        Iterator<Object> it = array.iterator();
        assertTrue(it.hasNext());
        assertEquals("A", it.next());
        assertEquals("B", it.next());
        assertEquals("C", it.next());
        assertFalse(it.hasNext());
    }

    @Test
    public void testIteratorVazio() {
        Iterator<Object> it = array.iterator();
        assertFalse(it.hasNext());
    }

    @Test
    public void testToString() {
        array.add("item1");
        array.add("item2");
        String resultado = array.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("item1"));
        assertTrue(resultado.contains("item2"));
    }

    @Test
    public void testToStringVazio() {
        String resultado = array.toString();
        assertEquals("[]", resultado);
    }

    @Test
    public void testSize() {
        assertEquals(0, array.size());
        array.add("1");
        assertEquals(1, array.size());
        array.add("2");
        assertEquals(2, array.size());
    }

    @Test
    public void testIsEmpty() {
        assertTrue(array.isEmpty());
        array.add("elemento");
        assertFalse(array.isEmpty());
    }

    @Test
    public void testGetStringNull() {
        array.add(null);
        assertNull(array.getString(0));
    }

    @Test
    public void testAddNull() {
        array.add(null);
        assertEquals(1, array.size());
        assertNull(array.get(0));
    }

    @Test
    public void testArrayAninhado() {
        JsonArray inner1 = new JsonArray();
        inner1.add("A");
        JsonArray inner2 = new JsonArray();
        inner2.add("B");
        
        array.add(inner1);
        array.add(inner2);
        
        assertEquals(2, array.size());
        assertEquals(1, array.getArray(0).size());
        assertEquals(1, array.getArray(1).size());
    }
}

