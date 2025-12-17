package modelo;

/**
 * TipoDivisao representa os diferentes tipos de divisões (salas) do labirinto.
 */
public enum TipoDivisao {

    /**
     * Ponto de entrada - onde os jogadores começam.
     * Pode haver vários pontos de entrada no labirinto.
     */
    ENTRADA("Entrada"),

    /**
     * Sala normal - apenas passagem, sem obstáculos.
     */
    NORMAL("Normal"),

    /**
     * Sala com alavanca - o jogador deve tentar ativá-la
     * para desbloquear passagens. Se errar, tenta noutra jogada.
     */
    ALAVANCA("Alavanca"),

    /**
     * Sala com enigma - o jogador responde a uma pergunta.
     * Se acertar, continua. Se errar, tenta noutra jogada.
     */
    ENIGMA("Enigma"),

    /**
     * Sala central com o tesouro - OBJETIVO DO JOGO!
     * O primeiro a chegar aqui GANHA!
     */
    TESOURO("Tesouro");

    /** Descrição legível do tipo */
    private final String descricao;

    /**
     * Construtor do enum.
     *
     * @param descricao a descrição do tipo
     */
    TipoDivisao(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Retorna a descrição do tipo.
     *
     * @return a descrição
     */
    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}

