package modelo;

/**
 * TipoEvento representa os diferentes eventos aleatórios
 * que podem acontecer quando um jogador atravessa um corredor.
 */
public enum TipoEvento {

    /**
     * Nenhum evento - corredor normal, sem efeitos.
     */
    NENHUM("Nenhum evento", "Passas o corredor sem problemas."),

    /**
     * Jogada extra - o jogador ganha uma jogada adicional.
     */
    JOGADA_EXTRA("Jogada Extra", "Encontraste uma poção de velocidade! Ganhas uma jogada extra."),

    /**
     * Trocar posição - o jogador troca de posição com outro à escolha.
     */
    TROCAR_POSICAO("Trocar Posição", "Um portal mágico! Podes trocar de posição com outro jogador."),

    /**
     * Recuar casas - o jogador é forçado a recuar algumas divisões.
     */
    RECUAR("Recuar", "Armadilha! Tens de recuar para a divisão anterior."),

    /**
     * Bloqueado - o jogador fica impedido de jogar durante X turnos.
     */
    BLOQUEADO("Bloqueado", "Caíste numa armadilha de sono! Ficas bloqueado alguns turnos."),

    /**
     * Trocar todos - TODOS os jogadores trocam de posição entre si.
     */
    TROCAR_TODOS("Trocar Todos", "Caos dimensional! Todos os jogadores trocam de posição!");

    /** Nome curto do evento */
    private final String nome;

    /** Mensagem descritiva do evento */
    private final String mensagem;

    /**
     * Construtor do enum.
     *
     * @param nome o nome do evento
     * @param mensagem a mensagem a mostrar ao jogador
     */
    TipoEvento(String nome, String mensagem) {
        this.nome = nome;
        this.mensagem = mensagem;
    }

    /**
     * Retorna o nome do evento.
     *
     * @return o nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a mensagem do evento.
     *
     * @return a mensagem
     */
    public String getMensagem() {
        return mensagem;
    }

    @Override
    public String toString() {
        return nome;
    }
}

