package modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para a classe Enigma
 */
public class EnigmaTest {

    private Enigma enigma;

    @BeforeEach
    public void setUp() {
        enigma = new Enigma("E001", "Quanto é 2 + 2?", 1);
        enigma.addOpcao("3");
        enigma.addOpcao("4");
        enigma.addOpcao("5");
        enigma.addOpcao("22");
    }

    @Test
    public void testCriarEnigma() {
        assertNotNull(enigma);
        assertEquals("E001", enigma.getId());
        assertEquals("Quanto é 2 + 2?", enigma.getPergunta());
        assertEquals(1, enigma.getRespostaCorreta());
    }

    @Test
    public void testAdicionarOpcoes() {
        assertEquals(4, enigma.getNumOpcoes());
    }

    @Test
    public void testVerificarRespostaCorreta() {
        assertTrue(enigma.verificarResposta(1));
    }

    @Test
    public void testVerificarRespostaIncorreta() {
        assertFalse(enigma.verificarResposta(0));
        assertFalse(enigma.verificarResposta(2));
        assertFalse(enigma.verificarResposta(3));
    }

    @Test
    public void testEnigmaNaoUsadoPorPadrao() {
        assertFalse(enigma.isUsado());
    }

    @Test
    public void testMarcarEnigmaComoUsado() {
        enigma.setUsado(true);
        assertTrue(enigma.isUsado());
    }

    @Test
    public void testDesmarcarEnigmaUsado() {
        enigma.setUsado(true);
        enigma.setUsado(false);
        assertFalse(enigma.isUsado());
    }

    @Test
    public void testGetOpcoes() {
        assertNotNull(enigma.getOpcoes());
        assertEquals(4, enigma.getOpcoes().size());
    }

    @Test
    public void testEnigmaSemOpcoes() {
        Enigma enigmaVazio = new Enigma("E002", "Pergunta?", 0);
        assertEquals(0, enigmaVazio.getNumOpcoes());
    }

    @Test
    public void testEnigmaComUmaOpcao() {
        Enigma enigmaSimples = new Enigma("E003", "Verdadeiro ou Falso?", 0);
        enigmaSimples.addOpcao("Verdadeiro");
        assertEquals(1, enigmaSimples.getNumOpcoes());
    }

    @Test
    public void testToString() {
        String resultado = enigma.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("ENIGMA"));
        assertTrue(resultado.contains("Quanto é 2 + 2?"));
    }

    @Test
    public void testRespostaCorretaIndiceZero() {
        Enigma e = new Enigma("E004", "Primeira opção é correta?", 0);
        e.addOpcao("Sim");
        e.addOpcao("Não");
        assertTrue(e.verificarResposta(0));
        assertFalse(e.verificarResposta(1));
    }

    @Test
    public void testRespostaCorretaUltimaOpcao() {
        Enigma e = new Enigma("E005", "Última opção é correta?", 2);
        e.addOpcao("Opção 1");
        e.addOpcao("Opção 2");
        e.addOpcao("Opção 3");
        assertTrue(e.verificarResposta(2));
        assertFalse(e.verificarResposta(0));
        assertFalse(e.verificarResposta(1));
    }

    @Test
    public void testEnigmaComMuitasOpcoes() {
        Enigma e = new Enigma("E006", "Muitas opções", 4);
        for (int i = 0; i < 10; i++) {
            e.addOpcao("Opção " + i);
        }
        assertEquals(10, e.getNumOpcoes());
        assertTrue(e.verificarResposta(4));
    }

    @Test
    public void testGetId() {
        assertEquals("E001", enigma.getId());
    }

    @Test
    public void testGetPergunta() {
        assertEquals("Quanto é 2 + 2?", enigma.getPergunta());
    }

    @Test
    public void testGetRespostaCorreta() {
        assertEquals(1, enigma.getRespostaCorreta());
    }
}

