package io;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para a classe JsonObject
 */
public class JsonObjectTest {

    private JsonObject json;

    @BeforeEach
    public void setUp() {
        json = new JsonObject();
    }

    @Test
    public void testCriarJsonObjectVazio() {
        assertNotNull(json);
        assertEquals(0, json.getKeys().size());
    }

    @Test
    public void testPutString() {
        json.put("nome", "João");
        assertEquals("João", json.get("nome"));
    }

    @Test
    public void testPutInt() {
        json.put("idade", 20);
        assertEquals(20, json.get("idade"));
    }

    @Test
    public void testPutBoolean() {
        json.put("ativo", true);
        assertEquals(true, json.get("ativo"));
    }

    @Test
    public void testGetString() {
        json.put("cidade", "Porto");
        assertEquals("Porto", json.getString("cidade"));
    }

    @Test
    public void testGetInt() {
        json.put("numero", 42);
        assertEquals(42, json.getInt("numero"));
    }

    @Test
    public void testGetBoolean() {
        json.put("flag", false);
        assertFalse(json.getBoolean("flag"));
    }

    @Test
    public void testGetChaveInexistente() {
        assertNull(json.get("naoExiste"));
    }

    @Test
    public void testGetStringChaveInexistente() {
        assertNull(json.getString("naoExiste"));
    }

    @Test
    public void testGetIntChaveInexistente() {
        assertEquals(0, json.getInt("naoExiste"));
    }

    @Test
    public void testGetBooleanChaveInexistente() {
        assertFalse(json.getBoolean("naoExiste"));
    }

    @Test
    public void testContainsKey() {
        json.put("chave", "valor");
        assertTrue(json.containsKey("chave"));
    }

    @Test
    public void testContainsKeyFalso() {
        assertFalse(json.containsKey("naoExiste"));
    }

    @Test
    public void testPutMultiplosValores() {
        json.put("nome", "Maria");
        json.put("idade", 25);
        json.put("cidade", "Lisboa");
        assertEquals(3, json.getKeys().size());
    }

    @Test
    public void testGetKeys() {
        json.put("a", 1);
        json.put("b", 2);
        json.put("c", 3);
        assertEquals(3, json.getKeys().size());
    }

    @Test
    public void testPutJsonObject() {
        JsonObject inner = new JsonObject();
        inner.put("x", 10);
        json.put("objeto", inner);
        
        JsonObject recuperado = json.getObject("objeto");
        assertNotNull(recuperado);
        assertEquals(10, recuperado.getInt("x"));
    }

    @Test
    public void testPutJsonArray() {
        JsonArray array = new JsonArray();
        array.add("item1");
        array.add("item2");
        json.put("lista", array);
        
        JsonArray recuperado = json.getArray("lista");
        assertNotNull(recuperado);
        assertEquals(2, recuperado.size());
    }

    @Test
    public void testGetObjectNull() {
        json.put("texto", "nao é objeto");
        assertNull(json.getObject("texto"));
    }

    @Test
    public void testGetArrayNull() {
        json.put("texto", "nao é array");
        assertNull(json.getArray("texto"));
    }

    @Test
    public void testToString() {
        json.put("nome", "João");
        String resultado = json.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("nome"));
        assertTrue(resultado.contains("João"));
    }

    @Test
    public void testToStringVazio() {
        String resultado = json.toString();
        assertEquals("{}", resultado);
    }

    @Test
    public void testPutComValorNull() {
        json.put("vazio", null);
        assertNull(json.get("vazio"));
    }

    @Test
    public void testMultiplosPutMesmaChave() {
        json.put("chave", "valor1");
        json.put("chave", "valor2");
        // Pode ter comportamento de sobrescrever ou duplicar
        // Apenas verificamos que nao da erro
        assertNotNull(json.get("chave"));
    }

    @Test
    public void testGetIntComString() {
        json.put("texto", "abc");
        // Deve retornar 0 se nao for numero
        assertEquals(0, json.getInt("texto"));
    }

    @Test
    public void testGetBooleanComString() {
        json.put("texto", "abc");
        // Deve retornar false se nao for boolean
        assertFalse(json.getBoolean("texto"));
    }
}

