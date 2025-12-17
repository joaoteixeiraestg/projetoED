package modelo;

import estruturas.ArrayUnorderedList;

/**
 * Representa um jogador no labirinto.
 *
 * <p>Cada jogador tem:
 * <ul>
 * <li>Uma posição atual no labirinto</li>
 * <li>Um histórico de divisões visitadas</li>
 * <li>Estatísticas (enigmas resolvidos, alavancas ativadas)</li>
 * <li>Estados temporários (bloqueado, jogadas extra)</li>
 * </ul>
 *
 * <p>O jogador pode ser humano ou bot (controlado automaticamente).
 *
 * @author ED2025
 */
public class Jogador {

    /** Identificador único do jogador */
    private int id;

    /** Nome do jogador */
    private String nome;

    /** Divisão onde o jogador se encontra atualmente */
    private Divisao posicaoAtual;

    /** Histórico de divisões visitadas pelo jogador */
    private ArrayUnorderedList<Divisao> historico;

    /** Número de turnos que o jogador fica bloqueado (não pode jogar) */
    private int turnosBloqueados;

    /** Número de jogadas extra que o jogador tem */
    private int jogadasExtra;

    /** Indica se o jogador é um bot (true) ou humano (false) */
    private boolean isBot;

    /** Indica se o jogador venceu o jogo */
    private boolean vencedor;

    /** Contador de enigmas resolvidos corretamente */
    private int enigmasResolvidos;

    /** Contador de alavancas ativadas */
    private int alavancasAtivadas;

    /**
     * Cria um novo jogador.
     *
     * @param id identificador único do jogador
     * @param nome nome do jogador
     * @param isBot true se for um bot, false se for humano
     */
    public Jogador(int id, String nome, boolean isBot) {
        this.id = id;
        this.nome = nome;
        this.isBot = isBot;
        this.posicaoAtual = null;
        this.historico = new ArrayUnorderedList<>();
        this.turnosBloqueados = 0;
        this.jogadasExtra = 0;
        this.vencedor = false;
        this.enigmasResolvidos = 0;
        this.alavancasAtivadas = 0;
    }

    /**
     * Move o jogador para uma nova divisão.
     * Adiciona a divisão atual ao histórico antes de mover.
     *
     * @param novaDivisao a divisão de destino
     */
    public void moverPara(Divisao novaDivisao) {
        if (posicaoAtual != null) {
            historico.addToRear(posicaoAtual);
        }
        posicaoAtual = novaDivisao;
    }

    /**
     * Verifica se o jogador pode jogar neste turno.
     *
     * @return true se não está bloqueado
     */
    public boolean podeJogar() {
        return turnosBloqueados == 0;
    }

    /**
     * Processa o início de um turno.
     * Reduz o contador de bloqueio se necessário.
     */
    public void iniciarTurno() {
        if (turnosBloqueados > 0) {
            turnosBloqueados--;
        }
    }

    /**
     * Bloqueia o jogador por X turnos.
     *
     * @param turnos número de turnos
     */
    public void bloquear(int turnos) {
        this.turnosBloqueados = turnos;
    }

    /**
     * Adiciona jogadas extra.
     *
     * @param quantidade número de jogadas extra
     */
    public void adicionarJogadasExtra(int quantidade) {
        this.jogadasExtra += quantidade;
    }

    /**
     * Usa uma jogada extra se disponível.
     *
     * @return true se tinha jogadas extra e usou uma, false caso contrário
     */
    public boolean usarJogadaExtra() {
        if (jogadasExtra > 0) {
            jogadasExtra--;
            return true;
        }
        return false;
    }

    public int getId() { return id; }

    public String getNome() { return nome; }

    public Divisao getPosicaoAtual() { return posicaoAtual; }

    public void setPosicaoAtual(Divisao posicaoAtual) { this.posicaoAtual = posicaoAtual; }

    public ArrayUnorderedList<Divisao> getHistorico() { return historico; }

    public int getTurnosBloqueados() { return turnosBloqueados; }

    public int getJogadasExtra() { return jogadasExtra; }

    public boolean isBot() { return isBot; }

    public boolean isVencedor() { return vencedor; }

    public void setVencedor(boolean vencedor) { this.vencedor = vencedor; }

    /**
     * Retorna o número de enigmas resolvidos.
     * @return número de enigmas resolvidos
     */
    public int getEnigmasResolvidos() { return enigmasResolvidos; }

    /**
     * Incrementa o contador de enigmas resolvidos.
     */
    public void incrementarEnigmasResolvidos() { this.enigmasResolvidos++; }

    /**
     * Retorna o número de alavancas ativadas.
     * @return número de alavancas ativadas
     */
    public int getAlavancasAtivadas() { return alavancasAtivadas; }

    /**
     * Incrementa o contador de alavancas ativadas.
     */
    public void incrementarAlavancasAtivadas() { this.alavancasAtivadas++; }

    /**
     * Retorna uma representação textual do jogador.
     * Inclui nome, posição, estado (bloqueado, jogadas extra) e se é vencedor.
     *
     * @return string representando o jogador
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(isBot ? "[BOT] " : "");
        sb.append(nome);
        if (posicaoAtual != null) {
            sb.append(" @ ").append(posicaoAtual.getNome());
        }
        if (turnosBloqueados > 0) {
            sb.append(" [Bloqueado: ").append(turnosBloqueados).append(" turnos]");
        }
        if (jogadasExtra > 0) {
            sb.append(" [+").append(jogadasExtra).append(" jogadas]");
        }
        if (vencedor) {
            sb.append(" VENCEDOR!");
        }
        return sb.toString();
    }
}

