package modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para a classe Divisao
 */
public class DivisaoTest {

    private Divisao divisao;

    @BeforeEach
    public void setUp() {
        divisao = new Divisao("Sala Central", TipoDivisao.NORMAL);
    }

    @Test
    public void testCriarDivisao() {
        assertNotNull(divisao);
        assertEquals("Sala Central", divisao.getNome());
        assertEquals(TipoDivisao.NORMAL, divisao.getTipo());
    }

    @Test
    public void testDivisaoNaoBloqueadaPorPadrao() {
        assertFalse(divisao.isBloqueada());
    }

    @Test
    public void testBloquearDivisao() {
        divisao.setBloqueada(true);
        assertTrue(divisao.isBloqueada());
    }

    @Test
    public void testDesbloquearDivisao() {
        divisao.setBloqueada(true);
        divisao.setBloqueada(false);
        assertFalse(divisao.isBloqueada());
    }

    @Test
    public void testDivisaoEntrada() {
        Divisao entrada = new Divisao("Entrada Principal", TipoDivisao.ENTRADA);
        assertEquals(TipoDivisao.ENTRADA, entrada.getTipo());
    }

    @Test
    public void testDivisaoTesouro() {
        Divisao tesouro = new Divisao("Sala do Tesouro", TipoDivisao.TESOURO);
        assertEquals(TipoDivisao.TESOURO, tesouro.getTipo());
    }

    @Test
    public void testAdicionarEnigma() {
        Enigma enigma = new Enigma("E001", "Quanto é 2+2?", 1);
        divisao.setEnigma(enigma);
        assertNotNull(divisao.getEnigma());
        assertEquals("E001", divisao.getEnigma().getId());
    }

    @Test
    public void testAlavancaNaoAtivadaPorPadrao() {
        Divisao alavanca = new Divisao("Sala da Alavanca", TipoDivisao.ALAVANCA);
        assertFalse(alavanca.isAlavancaAtivada());
    }

    @Test
    public void testAtivarAlavanca() {
        Divisao alavanca = new Divisao("Sala da Alavanca", TipoDivisao.ALAVANCA);
        alavanca.setAlavancaAtivada(true);
        assertTrue(alavanca.isAlavancaAtivada());
    }

    @Test
    public void testAdicionarPassagemDesbloqueada() {
        Divisao alavanca = new Divisao("Sala da Alavanca", TipoDivisao.ALAVANCA);
        alavanca.addPassagemDesbloqueada("Sala Secreta");
        assertEquals(1, alavanca.getPassagensDesbloqueadas().size());
    }

    @Test
    public void testAdicionarMultiplasPassagensDesbloqueadas() {
        Divisao alavanca = new Divisao("Sala da Alavanca", TipoDivisao.ALAVANCA);
        alavanca.addPassagemDesbloqueada("Sala 1");
        alavanca.addPassagemDesbloqueada("Sala 2");
        alavanca.addPassagemDesbloqueada("Sala 3");
        assertEquals(3, alavanca.getPassagensDesbloqueadas().size());
    }

    @Test
    public void testEqualsComMesmoNome() {
        Divisao divisao1 = new Divisao("Sala A", TipoDivisao.NORMAL);
        Divisao divisao2 = new Divisao("Sala A", TipoDivisao.ENIGMA);
        // Duas divisoes com o mesmo nome sao iguais
        assertEquals(divisao1, divisao2);
    }

    @Test
    public void testEqualsComNomesDiferentes() {
        Divisao divisao1 = new Divisao("Sala A", TipoDivisao.NORMAL);
        Divisao divisao2 = new Divisao("Sala B", TipoDivisao.NORMAL);
        assertNotEquals(divisao1, divisao2);
    }

    @Test
    public void testHashCodeIgualParaMesmoNome() {
        Divisao divisao1 = new Divisao("Sala A", TipoDivisao.NORMAL);
        Divisao divisao2 = new Divisao("Sala A", TipoDivisao.ENIGMA);
        assertEquals(divisao1.hashCode(), divisao2.hashCode());
    }

    @Test
    public void testToString() {
        String resultado = divisao.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("Sala Central"));
    }

    @Test
    public void testToStringComBloqueio() {
        divisao.setBloqueada(true);
        String resultado = divisao.toString();
        assertTrue(resultado.contains("BLOQUEADA"));
    }

    @Test
    public void testMudarNome() {
        divisao.setNome("Novo Nome");
        assertEquals("Novo Nome", divisao.getNome());
    }

    @Test
    public void testMudarTipo() {
        divisao.setTipo(TipoDivisao.ENIGMA);
        assertEquals(TipoDivisao.ENIGMA, divisao.getTipo());
    }
}

