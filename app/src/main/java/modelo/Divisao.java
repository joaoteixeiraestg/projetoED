package modelo;

import estruturas.ArrayUnorderedList;

/**
 * Divisao representa uma sala/divisão do labirinto.
 *
 * Cada divisão é um VÉRTICE no grafo do labirinto.
 *
 *   - nome: identificador único (ex: "Sala das Sombras")
 *   - tipo: ENTRADA, NORMAL, ALAVANCA, ENIGMA ou TESOURO
 *   - bloqueada: se a passagem está bloqueada (desbloqueada por alavanca)
 *   - enigma: se for do tipo ENIGMA, contém a pergunta
 *   - passagensDesbloqueadas: divisões que esta alavanca desbloqueia
 */
public class Divisao {

    /** Nome/identificador único da divisão */
    private String nome;

    /** Tipo da divisão */
    private TipoDivisao tipo;

    /** Indica se a entrada nesta divisão está bloqueada */
    private boolean bloqueada;

    /** Enigma associado (se tipo == ENIGMA) */
    private Enigma enigma;

    /** Lista de nomes de divisões que esta alavanca desbloqueia (se tipo == ALAVANCA) */
    private ArrayUnorderedList<String> passagensDesbloqueadas;

    /** Indica se a alavanca já foi ativada */
    private boolean alavancaAtivada;

    /**
     * Cria uma nova divisão.
     * @param nome o nome da divisão
     * @param tipo o tipo da divisão
     */
    public Divisao(String nome, TipoDivisao tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.bloqueada = false;
        this.enigma = null;
        this.passagensDesbloqueadas = new ArrayUnorderedList<>();
        this.alavancaAtivada = false;
    }

    /**
     * Adiciona uma divisão à lista de passagens que esta alavanca desbloqueia.
     *
     * @param nomeDivisao nome da divisão a desbloquear
     */
    public void addPassagemDesbloqueada(String nomeDivisao) {
        passagensDesbloqueadas.addToRear(nomeDivisao);
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoDivisao getTipo() {
        return tipo;
    }

    public void setTipo(TipoDivisao tipo) {
        this.tipo = tipo;
    }

    public boolean isBloqueada() {
        return bloqueada;
    }

    public void setBloqueada(boolean bloqueada) {
        this.bloqueada = bloqueada;
    }

    public Enigma getEnigma() {
        return enigma;
    }

    public void setEnigma(Enigma enigma) {
        this.enigma = enigma;
    }

    public ArrayUnorderedList<String> getPassagensDesbloqueadas() {
        return passagensDesbloqueadas;
    }

    public boolean isAlavancaAtivada() {
        return alavancaAtivada;
    }

    public void setAlavancaAtivada(boolean alavancaAtivada) {
        this.alavancaAtivada = alavancaAtivada;
    }

    /**
     * Compara duas divisões.
     * Duas divisões são iguais se tiverem o mesmo nome.
     *
     * @param obj o objeto a comparar
     * @return true se forem iguais
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Divisao divisao = (Divisao) obj;
        return nome.equals(divisao.nome);
    }

    /**
     * Retorna o código hash da divisão baseado no nome.
     * @return código hash
     */
    @Override
    public int hashCode() {
        return nome.hashCode();
    }

    /**
     * Retorna uma representação textual da divisão.
     * Inclui tipo, nome, estado de bloqueio e se a alavanca foi ativada.
     *
     * @return string representando a divisão
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(tipo).append("] ").append(nome);
        if (bloqueada) sb.append(" BLOQUEADA ");
        if (tipo == TipoDivisao.ALAVANCA && alavancaAtivada) sb.append(" ✓");
        return sb.toString();
    }
}

