package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para a classe Evento
 */
public class EventoTest {

    @Test
    public void testCriarEventoSemValor() {
        Evento evento = new Evento(TipoEvento.NENHUM);
        assertNotNull(evento);
        assertEquals(TipoEvento.NENHUM, evento.getTipo());
        assertEquals(0, evento.getValor());
    }

    @Test
    public void testCriarEventoComValor() {
        Evento evento = new Evento(TipoEvento.JOGADA_EXTRA, 2);
        assertEquals(TipoEvento.JOGADA_EXTRA, evento.getTipo());
        assertEquals(2, evento.getValor());
    }

    @Test
    public void testEventoNenhum() {
        Evento evento = new Evento(TipoEvento.NENHUM);
        assertEquals(TipoEvento.NENHUM, evento.getTipo());
    }

    @Test
    public void testEventoJogadaExtra() {
        Evento evento = new Evento(TipoEvento.JOGADA_EXTRA, 1);
        assertEquals(TipoEvento.JOGADA_EXTRA, evento.getTipo());
        assertEquals(1, evento.getValor());
    }

    @Test
    public void testEventoTrocarPosicao() {
        Evento evento = new Evento(TipoEvento.TROCAR_POSICAO);
        assertEquals(TipoEvento.TROCAR_POSICAO, evento.getTipo());
    }

    @Test
    public void testEventoRecuar() {
        Evento evento = new Evento(TipoEvento.RECUAR, 1);
        assertEquals(TipoEvento.RECUAR, evento.getTipo());
        assertEquals(1, evento.getValor());
    }

    @Test
    public void testEventoBloqueado() {
        Evento evento = new Evento(TipoEvento.BLOQUEADO, 2);
        assertEquals(TipoEvento.BLOQUEADO, evento.getTipo());
        assertEquals(2, evento.getValor());
    }

    @Test
    public void testEventoTrocarTodos() {
        Evento evento = new Evento(TipoEvento.TROCAR_TODOS);
        assertEquals(TipoEvento.TROCAR_TODOS, evento.getTipo());
    }

    @Test
    public void testGetMensagemNenhum() {
        Evento evento = new Evento(TipoEvento.NENHUM);
        String mensagem = evento.getMensagem();
        assertNotNull(mensagem);
    }

    @Test
    public void testGetMensagemJogadaExtra() {
        Evento evento = new Evento(TipoEvento.JOGADA_EXTRA, 1);
        String mensagem = evento.getMensagem();
        assertTrue(mensagem.contains("1"));
    }

    @Test
    public void testGetMensagemBloqueado() {
        Evento evento = new Evento(TipoEvento.BLOQUEADO, 2);
        String mensagem = evento.getMensagem();
        assertTrue(mensagem.contains("2"));
    }

    @Test
    public void testGetMensagemRecuar() {
        Evento evento = new Evento(TipoEvento.RECUAR, 1);
        String mensagem = evento.getMensagem();
        assertTrue(mensagem.contains("1"));
    }

    @Test
    public void testGerarEventoAleatorio() {
        Evento evento = Evento.gerarEventoAleatorio();
        assertNotNull(evento);
        assertNotNull(evento.getTipo());
    }

    @Test
    public void testGerarMultiplosEventosAleatorios() {
        // Gerar varios eventos para verificar que funciona
        for (int i = 0; i < 10; i++) {
            Evento evento = Evento.gerarEventoAleatorio();
            assertNotNull(evento);
            assertNotNull(evento.getTipo());
        }
    }

    @Test
    public void testToString() {
        Evento evento = new Evento(TipoEvento.JOGADA_EXTRA, 1);
        String resultado = evento.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("Evento"));
    }

    @Test
    public void testGetTipo() {
        Evento evento = new Evento(TipoEvento.NENHUM);
        assertEquals(TipoEvento.NENHUM, evento.getTipo());
    }

    @Test
    public void testGetValor() {
        Evento evento = new Evento(TipoEvento.BLOQUEADO, 3);
        assertEquals(3, evento.getValor());
    }

    @Test
    public void testEventoComValorZero() {
        Evento evento = new Evento(TipoEvento.NENHUM, 0);
        assertEquals(0, evento.getValor());
    }
}

