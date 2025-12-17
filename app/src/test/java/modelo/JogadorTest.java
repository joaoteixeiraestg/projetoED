package modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para a classe Jogador
 */
public class JogadorTest {

    private Jogador jogador;
    private Divisao divisao1;
    private Divisao divisao2;

    @BeforeEach
    public void setUp() {
        jogador = new Jogador(1, "João", false);
        divisao1 = new Divisao("Entrada", TipoDivisao.ENTRADA);
        divisao2 = new Divisao("Sala Central", TipoDivisao.NORMAL);
    }

    @Test
    public void testCriarJogador() {
        assertNotNull(jogador);
        assertEquals(1, jogador.getId());
        assertEquals("João", jogador.getNome());
        assertFalse(jogador.isBot());
    }

    @Test
    public void testCriarBot() {
        Jogador bot = new Jogador(2, "Bot1", true);
        assertTrue(bot.isBot());
    }

    @Test
    public void testPosicaoInicialNula() {
        assertNull(jogador.getPosicaoAtual());
    }

    @Test
    public void testMoverParaDivisao() {
        jogador.moverPara(divisao1);
        assertEquals(divisao1, jogador.getPosicaoAtual());
    }

    @Test
    public void testHistoricoVazioInicial() {
        assertEquals(0, jogador.getHistorico().size());
    }

    @Test
    public void testHistoricoAposMover() {
        jogador.moverPara(divisao1);
        jogador.moverPara(divisao2);
        // O historico deve conter a divisao1
        assertEquals(1, jogador.getHistorico().size());
        assertTrue(jogador.getHistorico().contains(divisao1));
    }

    @Test
    public void testHistoricoComMultiplosMovimentos() {
        Divisao div3 = new Divisao("Sala 3", TipoDivisao.NORMAL);
        jogador.moverPara(divisao1);
        jogador.moverPara(divisao2);
        jogador.moverPara(div3);
        assertEquals(2, jogador.getHistorico().size());
    }

    @Test
    public void testPodeJogarInicial() {
        assertTrue(jogador.podeJogar());
    }

    @Test
    public void testBloquearJogador() {
        jogador.bloquear(2);
        assertFalse(jogador.podeJogar());
        assertEquals(2, jogador.getTurnosBloqueados());
    }

    @Test
    public void testIniciarTurnoReduzBloqueio() {
        jogador.bloquear(2);
        jogador.iniciarTurno();
        assertEquals(1, jogador.getTurnosBloqueados());
    }

    @Test
    public void testIniciarTurnoAteBloqueioZero() {
        jogador.bloquear(2);
        jogador.iniciarTurno();
        jogador.iniciarTurno();
        assertEquals(0, jogador.getTurnosBloqueados());
        assertTrue(jogador.podeJogar());
    }

    @Test
    public void testJogadasExtraInicial() {
        assertEquals(0, jogador.getJogadasExtra());
    }

    @Test
    public void testAdicionarJogadasExtra() {
        jogador.adicionarJogadasExtra(2);
        assertEquals(2, jogador.getJogadasExtra());
    }

    @Test
    public void testUsarJogadaExtra() {
        jogador.adicionarJogadasExtra(1);
        assertTrue(jogador.usarJogadaExtra());
        assertEquals(0, jogador.getJogadasExtra());
    }

    @Test
    public void testUsarJogadaExtraSemTer() {
        assertFalse(jogador.usarJogadaExtra());
    }

    @Test
    public void testNaoVencedorInicial() {
        assertFalse(jogador.isVencedor());
    }

    @Test
    public void testMarcarComoVencedor() {
        jogador.setVencedor(true);
        assertTrue(jogador.isVencedor());
    }

    @Test
    public void testEnigmasResolvidosInicial() {
        assertEquals(0, jogador.getEnigmasResolvidos());
    }

    @Test
    public void testIncrementarEnigmasResolvidos() {
        jogador.incrementarEnigmasResolvidos();
        assertEquals(1, jogador.getEnigmasResolvidos());
    }

    @Test
    public void testIncrementarMultiplosEnigmas() {
        jogador.incrementarEnigmasResolvidos();
        jogador.incrementarEnigmasResolvidos();
        jogador.incrementarEnigmasResolvidos();
        assertEquals(3, jogador.getEnigmasResolvidos());
    }

    @Test
    public void testAlavancasAtivadasInicial() {
        assertEquals(0, jogador.getAlavancasAtivadas());
    }

    @Test
    public void testIncrementarAlavancasAtivadas() {
        jogador.incrementarAlavancasAtivadas();
        assertEquals(1, jogador.getAlavancasAtivadas());
    }

    @Test
    public void testToString() {
        String resultado = jogador.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("João"));
    }

    @Test
    public void testToStringComBot() {
        Jogador bot = new Jogador(2, "Bot1", true);
        String resultado = bot.toString();
        assertTrue(resultado.contains("BOT"));
    }

    @Test
    public void testSetPosicaoAtual() {
        jogador.setPosicaoAtual(divisao1);
        assertEquals(divisao1, jogador.getPosicaoAtual());
    }
}

