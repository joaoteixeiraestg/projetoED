package estruturas;

import java.util.Iterator;

/**
 * Interface para um Grafo
 */
public interface GraphADT<T> {

    /**
     * Adiciona um vertice ao grafo
     */
    public void addVertex(T vertex);

    /**
     * Remove um vertice do grafo
     */
    public void removeVertex(T vertex);

    /**
     * Adiciona uma aresta entre dois vertices
     */
    public void addEdge(T vertex1, T vertex2);

    /**
     * Remove uma aresta entre dois vertices
     */
    public void removeEdge(T vertex1, T vertex2);

    /**
     * Retorna um iterador BFS (largura) a partir de um vertice
     */
    public Iterator<T> iteratorBFS(T startVertex);

    /**
     * Retorna um iterador DFS (profundidade) a partir de um vertice
     */
    public Iterator<T> iteratorDFS(T startVertex);

    /**
     * Retorna um iterador com o caminho mais curto entre dois vertices
     */
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex);

    /**
     * Verifica se o grafo esta vazio
     */
    public boolean isEmpty();

    /**
     * Verifica se o grafo esta conectado
     */
    public boolean isConnected();

    /**
     * Retorna o numero de vertices
     */
    public int size();

    @Override
    public String toString();
}

