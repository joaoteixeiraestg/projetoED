package jogo;

import modelo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;

/**
 * Testes para a classe Labirinto
 */
public class LabirintoTest {

    private Labirinto labirinto;
    private Divisao entrada;
    private Divisao sala1;
    private Divisao sala2;
    private Divisao tesouro;

    @BeforeEach
    public void setUp() {
        labirinto = new Labirinto("Labirinto Teste");
        entrada = new Divisao("Entrada", TipoDivisao.ENTRADA);
        sala1 = new Divisao("Sala 1", TipoDivisao.NORMAL);
        sala2 = new Divisao("Sala 2", TipoDivisao.NORMAL);
        tesouro = new Divisao("Tesouro", TipoDivisao.TESOURO);
    }

    @Test
    public void testCriarLabirinto() {
        assertNotNull(labirinto);
        assertEquals("Labirinto Teste", labirinto.getNome());
    }

    @Test
    public void testAddDivisao() {
        labirinto.addDivisao(entrada);
        assertEquals(1, labirinto.getDivisoes().size());
    }

    @Test
    public void testAddMultiplasDivisoes() {
        labirinto.addDivisao(entrada);
        labirinto.addDivisao(sala1);
        labirinto.addDivisao(sala2);
        assertEquals(3, labirinto.getDivisoes().size());
    }

    @Test
    public void testAddDivisaoEntrada() {
        labirinto.addDivisao(entrada);
        assertEquals(1, labirinto.getEntradas().size());
    }

    @Test
    public void testAddDivisaoTesouro() {
        labirinto.addDivisao(tesouro);
        assertEquals(tesouro, labirinto.getTesouro());
    }

    @Test
    public void testGetDivisaoPorNome() {
        labirinto.addDivisao(sala1);
        Divisao encontrada = labirinto.getDivisaoPorNome("Sala 1");
        assertNotNull(encontrada);
        assertEquals("Sala 1", encontrada.getNome());
    }

    @Test
    public void testGetDivisaoPorNomeInexistente() {
        labirinto.addDivisao(sala1);
        Divisao encontrada = labirinto.getDivisaoPorNome("Nao Existe");
        assertNull(encontrada);
    }

    @Test
    public void testAddCorredor() {
        labirinto.addDivisao(entrada);
        labirinto.addDivisao(sala1);
        labirinto.addCorredor(entrada, sala1);
        // Verificar que nao da erro
        assertNotNull(labirinto);
    }

    @Test
    public void testAddCorredorPorNome() {
        labirinto.addDivisao(entrada);
        labirinto.addDivisao(sala1);
        labirinto.addCorredor("Entrada", "Sala 1");
        // Verificar que nao da erro
        assertNotNull(labirinto);
    }

    @Test
    public void testRemoveDivisao() {
        labirinto.addDivisao(entrada);
        labirinto.addDivisao(sala1);
        labirinto.removeDivisao(sala1);
        assertEquals(1, labirinto.getDivisoes().size());
    }

    @Test
    public void testRemoveDivisaoTesouro() {
        labirinto.addDivisao(tesouro);
        labirinto.removeDivisao(tesouro);
        assertNull(labirinto.getTesouro());
    }

    @Test
    public void testRemoveCorredor() {
        labirinto.addDivisao(entrada);
        labirinto.addDivisao(sala1);
        labirinto.addCorredor(entrada, sala1);
        labirinto.removeCorredor(entrada, sala1);
        // Verificar que nao da erro
        assertNotNull(labirinto);
    }

    @Test
    public void testLabirintoVazioNaoValido() {
        assertFalse(labirinto.isValido());
    }

    @Test
    public void testLabirintoSemTesouroNaoValido() {
        labirinto.addDivisao(entrada);
        labirinto.addDivisao(sala1);
        labirinto.addCorredor(entrada, sala1);
        assertFalse(labirinto.isValido());
    }

    @Test
    public void testLabirintoSemEntradaNaoValido() {
        labirinto.addDivisao(sala1);
        labirinto.addDivisao(tesouro);
        labirinto.addCorredor(sala1, tesouro);
        assertFalse(labirinto.isValido());
    }

    @Test
    public void testLabirintoValidoSimples() {
        labirinto.addDivisao(entrada);
        labirinto.addDivisao(tesouro);
        labirinto.addCorredor(entrada, tesouro);
        assertTrue(labirinto.isValido());
    }

    @Test
    public void testGetNome() {
        assertEquals("Labirinto Teste", labirinto.getNome());
    }

    @Test
    public void testGetDivisoes() {
        assertNotNull(labirinto.getDivisoes());
        assertEquals(0, labirinto.getDivisoes().size());
    }

    @Test
    public void testGetEntradas() {
        assertNotNull(labirinto.getEntradas());
        assertEquals(0, labirinto.getEntradas().size());
    }

    @Test
    public void testGetTesouroInicial() {
        assertNull(labirinto.getTesouro());
    }
}

