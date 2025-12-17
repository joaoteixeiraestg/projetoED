package modelo;

import java.util.Random;

/**
 * Representa um evento aleatório que pode acontecer quando um jogador
 * atravessa um corredor no labirinto.
 *
 * <p>Eventos possíveis:
 * <ul>
 * <li>NENHUM (50%) - Nada acontece</li>
 * <li>JOGADA_EXTRA (10%) - Ganha uma jogada extra</li>
 * <li>TROCAR_POSICAO (10%) - Pode trocar de posição com outro jogador</li>
 * <li>RECUAR (15%) - Volta para a divisão anterior</li>
 * <li>BLOQUEADO (10%) - Fica bloqueado por 1-2 turnos</li>
 * <li>TROCAR_TODOS (5%) - Todos os jogadores trocam de posição</li>
 * </ul>
 *
 * @author ED2025
 * @see TipoEvento
 */
public class Evento {

    /** Tipo do evento */
    private TipoEvento tipo;

    /** Valor associado ao evento (ex: número de turnos bloqueados) */
    private int valor;

    /** Gerador de números aleatórios para criar eventos */
    private static final Random random = new Random();

    /**
     * Cria um evento sem valor associado.
     *
     * @param tipo o tipo de evento
     */
    public Evento(TipoEvento tipo) {
        this.tipo = tipo;
        this.valor = 0;
    }

    /**
     * Cria um evento com um valor associado.
     *
     * @param tipo o tipo de evento
     * @param valor o valor do evento (ex: número de jogadas extra)
     */
    public Evento(TipoEvento tipo, int valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    /**
     * Gera um evento aleatório com base em probabilidades definidas.
     *
     * <p>Probabilidades:
     * <ul>
     * <li>50% - NENHUM</li>
     * <li>10% - JOGADA_EXTRA</li>
     * <li>10% - TROCAR_POSICAO</li>
     * <li>15% - RECUAR</li>
     * <li>10% - BLOQUEADO</li>
     * <li>5% - TROCAR_TODOS</li>
     * </ul>
     *
     * @return um evento aleatório
     */
    public static Evento gerarEventoAleatorio() {
        int chance = random.nextInt(100);

        if (chance < 50) {
            return new Evento(TipoEvento.NENHUM);
        } else if (chance < 60) {
            return new Evento(TipoEvento.JOGADA_EXTRA, 1);
        } else if (chance < 70) {
            return new Evento(TipoEvento.TROCAR_POSICAO);
        } else if (chance < 85) {
            return new Evento(TipoEvento.RECUAR, 1);
        } else if (chance < 95) {
            return new Evento(TipoEvento.BLOQUEADO, random.nextInt(2) + 1);
        } else {
            return new Evento(TipoEvento.TROCAR_TODOS);
        }
    }

    /**
     * Retorna o tipo do evento.
     * @return o tipo de evento
     */
    public TipoEvento getTipo() { return tipo; }

    /**
     * Retorna o valor associado ao evento.
     * @return o valor do evento
     */
    public int getValor() { return valor; }

    /**
     * Retorna a mensagem descritiva do evento, incluindo o valor se aplicável.
     *
     * @return mensagem do evento
     */
    public String getMensagem() {
        switch (tipo) {
            case JOGADA_EXTRA:
                return tipo.getMensagem() + " (+" + valor + " jogada)";
            case BLOQUEADO:
                return tipo.getMensagem() + " (" + valor + " turnos)";
            case RECUAR:
                return tipo.getMensagem() + " (" + valor + " casas)";
            default:
                return tipo.getMensagem();
        }
    }

    /**
     * Retorna uma representação textual do evento.
     * @return string representando o evento
     */
    @Override
    public String toString() {
        return "Evento: " + tipo.getNome();
    }
}

