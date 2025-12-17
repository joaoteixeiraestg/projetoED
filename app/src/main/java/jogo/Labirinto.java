package jogo;

import estruturas.*;
import java.util.Iterator;
import modelo.*;

/**
 * Labirinto representa o mapa do jogo.
 *
 * É um GRAFO onde:
 * - Os VÉRTICES são as Divisões (salas)
 * - As ARESTAS são os Corredores (ligações entre salas)
 *
 * Funcionalidades principais:
 * - Adicionar/remover divisões e corredores
 * - Encontrar vizinhos de uma divisão
 * - Calcular caminho mais curto até ao tesouro
 * - Verificar se o labirinto é válido (conexo)
 *
 * @author ED
 */
public class Labirinto {

    /** O grafo que representa o labirinto (usando listas de adjacência) */
    private GraphLinkedList<Divisao> mapa;

    /** Nome do labirinto */
    private String nome;

    /** Lista de todas as divisões (para acesso rápido) */
    private ArrayUnorderedList<Divisao> divisoes;

    /** Lista de pontos de entrada */
    private ArrayUnorderedList<Divisao> entradas;

    /** A divisão central com o tesouro */
    private Divisao tesouro;

    /**
     * Cria um labirinto vazio.
     *
     * @param nome o nome do labirinto
     */
    public Labirinto(String nome) {
        this.nome = nome;
        this.mapa = new GraphLinkedList<>();
        this.divisoes = new ArrayUnorderedList<>();
        this.entradas = new ArrayUnorderedList<>();
        this.tesouro = null;
    }

    /**
     * Adiciona uma divisão ao labirinto.
     *
     * @param divisao a divisão a adicionar
     */
    public void addDivisao(Divisao divisao) {
        mapa.addVertex(divisao);
        divisoes.addToRear(divisao);

        if (divisao.getTipo() == TipoDivisao.ENTRADA) {
            entradas.addToRear(divisao);
        }

        if (divisao.getTipo() == TipoDivisao.TESOURO) {
            tesouro = divisao;
        }
    }

    /**
     * Adiciona um corredor entre duas divisões.
     *
     * @param divisao1 primeira divisão
     * @param divisao2 segunda divisão
     */
    public void addCorredor(Divisao divisao1, Divisao divisao2) {
        mapa.addEdge(divisao1, divisao2);
    }

    /**
     * Adiciona um corredor entre duas divisões pelos nomes.
     *
     * @param nome1 nome da primeira divisão
     * @param nome2 nome da segunda divisão
     */
    public void addCorredor(String nome1, String nome2) {
        Divisao d1 = getDivisaoPorNome(nome1);
        Divisao d2 = getDivisaoPorNome(nome2);

        if (d1 != null && d2 != null) {
            mapa.addEdge(d1, d2);
        }
    }


    /**
     * Remove uma divisão e todos os corredores ligados a ela.
     *
     * @param divisao a divisão a remover.
     */
    public void removeDivisao(Divisao divisao) {
        mapa.removeVertex(divisao);

        divisoes.remove(divisao);

        if (divisao.getTipo() == TipoDivisao.ENTRADA) {
            entradas.remove(divisao);
        }
        if (divisao.getTipo() == TipoDivisao.TESOURO) {
            tesouro = null;
        }
    }

    /**
     * Remove um corredor entre duas divisões.
     *
     * @param divisao1 primeira divisão.
     * @param divisao2 segunda divisão.
     */
    public void removeCorredor(Divisao divisao1, Divisao divisao2) {
        mapa.removeEdge(divisao1, divisao2);
    }


    /**
     * Encontra uma divisão pelo nome.
     *
     * @param nome o nome da divisão
     * @return a divisão ou null se não existir
     */
    public Divisao getDivisaoPorNome(String nome) {
        for (Divisao d : divisoes) {
            if (d.getNome().equals(nome)) {
                return d;
            }
        }
        return null;
    }

    /**
     * Retorna os vizinhos (divisões adjacentes) de uma divisão.
     *
     * @param divisao a divisão
     * @return lista de vizinhos
     */
    public ArrayUnorderedList<Divisao> getVizinhos(Divisao divisao) {
        ArrayUnorderedList<Divisao> vizinhos = new ArrayUnorderedList<>();

        for (Divisao d : divisoes) {
            if (!d.equals(divisao)) {
                Iterator<Divisao> path = mapa.iteratorShortestPath(divisao, d);
                if (path.hasNext()) {
                    path.next();
                    if (path.hasNext()) {
                        Divisao proximo = path.next();
                        if (proximo.equals(d)) {
                            vizinhos.addToRear(d);
                        }
                    }
                }
            }
        }

        return vizinhos;
    }

    /**
     * Calcula o caminho mais curto entre duas divisões.
     *
     * @param origem divisão de origem
     * @param destino divisão de destino
     * @return iterator com o caminho
     */
    public Iterator<Divisao> getCaminhoMaisCurto(Divisao origem, Divisao destino) {
        return mapa.iteratorShortestPath(origem, destino);
    }

    /**
     * Calcula o caminho mais curto até ao tesouro.
     *
     * @param origem divisão de origem
     * @return iterator com o caminho
     */
    public Iterator<Divisao> getCaminhoParaTesouro(Divisao origem) {
        if (tesouro == null) {
            return new ArrayUnorderedList<Divisao>().iterator();
        }
        return mapa.iteratorShortestPath(origem, tesouro);
    }

    /**
     * Verifica se o labirinto é válido.
     * Um labirinto válido é conexo (todas as divisões são acessíveis).
     *
     * @return true se o labirinto é válido
     */
    public boolean isValido() {
        return mapa.isConnected() && tesouro != null && !entradas.isEmpty();
    }

    /**
     * Desbloqueia as divisões associadas a uma alavanca.
     *
     * @param alavanca a divisão com a alavanca ativada
     */
    public void desbloquearPassagens(Divisao alavanca) {
        if (alavanca.getTipo() == TipoDivisao.ALAVANCA) {
            for (String nomeDivisao : alavanca.getPassagensDesbloqueadas()) {
                Divisao d = getDivisaoPorNome(nomeDivisao);
                if (d != null) {
                    d.setBloqueada(false);
                }
            }
            alavanca.setAlavancaAtivada(true);
        }
    }


    public String getNome() {
        return nome;
    }

    public GraphLinkedList<Divisao> getMapa() {
        return mapa;
    }

    public ArrayUnorderedList<Divisao> getDivisoes() {
        return divisoes;
    }

    public ArrayUnorderedList<Divisao> getEntradas() {
        return entradas;
    }

    public Divisao getTesouro() {
        return tesouro;
    }

    public int getNumDivisoes() {
        return divisoes.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════╗\n");
        sb.append("║  LABIRINTO: ").append(nome);
        for (int i = nome.length(); i < 45; i++) sb.append(" ");
        sb.append("║\n");
        sb.append("╠══════════════════════════════════════════════════════════╣\n");

        sb.append("║  Divisões (").append(divisoes.size()).append("):\n");
        for (Divisao d : divisoes) {
            sb.append("║    • ").append(d).append("\n");
        }

        sb.append("╠══════════════════════════════════════════════════════════╣\n");
        sb.append("║  Entradas: ").append(entradas.size()).append("\n");
        sb.append("║  Tesouro: ").append(tesouro != null ? tesouro.getNome() : "NÃO DEFINIDO").append("\n");
        sb.append("║  Válido: ").append(isValido() ? "SIM" : "NÃO").append("\n");
        sb.append("╚══════════════════════════════════════════════════════════╝");

        return sb.toString();
    }
}