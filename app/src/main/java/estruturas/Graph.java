package estruturas;

import java.util.Iterator;

/**
 * Grafo utilizando matriz de adjacencia
 */
public class Graph<T> implements GraphADT<T> {

    protected final int DEFAULT_CAPACITY = 10;
    protected int numVertices; // numero de vertices
    protected boolean[][] adjMatrix; // matriz de adjacencia
    protected T[] vertices; // vertices

    /**
     * Cria um grafo vazio
     */
    @SuppressWarnings("unchecked")
    public Graph() {
        numVertices = 0;
        this.adjMatrix = new boolean[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
        this.vertices = (T[]) new Object[DEFAULT_CAPACITY];
    }

    /**
     * Adiciona um vertice ao grafo
     */
    @Override
    public void addVertex(T vertex) {
        if (numVertices == vertices.length) {
            expandCapacity();
        }

        vertices[numVertices] = vertex;

        for (int i = 0; i <= numVertices; i++) {
            adjMatrix[numVertices][i] = false;
            adjMatrix[i][numVertices] = false;
        }

        numVertices++;
    }

    /**
     * Adiciona uma aresta entre dois vertices
     */
    @Override
    public void addEdge(T vertex1, T vertex2) {
        addEdge(getIndex(vertex1), getIndex(vertex2));
    }

    /**
     * Adiciona uma aresta entre dois indices
     */
    public void addEdge(int index1, int index2) {
        if (indexIsValid(index1) && indexIsValid(index2)) {
            adjMatrix[index1][index2] = true;
            adjMatrix[index2][index1] = true;
        }
    }

    /**
     * Remove um vertice
     */
    @Override
    public void removeVertex(T vertex) {
        int index = getIndex(vertex);

        if (indexIsValid(index)) {
            numVertices--;

            for (int i = index; i < numVertices; i++) {
                vertices[i] = vertices[i + 1];
            }

            for (int i = index; i < numVertices; i++) {
                for (int j = 0; j <= numVertices; j++) {
                    adjMatrix[i][j] = adjMatrix[i + 1][j];
                }
            }

            for (int i = index; i < numVertices; i++) {
                for (int j = 0; j < numVertices; j++) {
                    adjMatrix[j][i] = adjMatrix[j][i + 1];
                }
            }
        }
    }

    /**
     * Remove uma aresta
     */
    @Override
    public void removeEdge(T vertex1, T vertex2) {
        int index1 = getIndex(vertex1);
        int index2 = getIndex(vertex2);

        if (indexIsValid(index1) && indexIsValid(index2)) {
            adjMatrix[index1][index2] = false;
            adjMatrix[index2][index1] = false;
        }
    }

    /**
     * Retorna o indice de um vertice
     */
    protected int getIndex(T vertex) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Verifica se um indice e valido
     */
    protected boolean indexIsValid(int index) {
        return index >= 0 && index < numVertices;
    }

    /**
     * Duplica a capacidade do grafo
     */
    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        T[] novoVertices = (T[]) new Object[vertices.length * 2];
        boolean[][] novaMatrix = new boolean[vertices.length * 2][vertices.length * 2];

        for (int i = 0; i < numVertices; i++) {
            novoVertices[i] = vertices[i];
            for (int j = 0; j < numVertices; j++) {
                novaMatrix[i][j] = adjMatrix[i][j];
            }
        }

        vertices = novoVertices;
        adjMatrix = novaMatrix;
    }

    /**
     * BFS - pesquisa em largura (usa queue)
     */
    @Override
    public Iterator<T> iteratorBFS(T startVertex) {
        return iteratorBFS(getIndex(startVertex));
    }

    public Iterator<T> iteratorBFS(int startIndex) {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        ArrayUnorderedList<T> result = new ArrayUnorderedList<>();

        if (!indexIsValid(startIndex)) {
            return result.iterator();
        }

        boolean[] visited = new boolean[numVertices];

        queue.enqueue(startIndex);
        visited[startIndex] = true;

        while (!queue.isEmpty()) {
            int x = queue.dequeue();
            result.addToRear(vertices[x]);

            for (int i = 0; i < numVertices; i++) {
                if (adjMatrix[x][i] && !visited[i]) {
                    queue.enqueue(i);
                    visited[i] = true;
                }
            }
        }

        return result.iterator();
    }

    /**
     * DFS - pesquisa em profundidade (usa stack)
     */
    @Override
    public Iterator<T> iteratorDFS(T startVertex) {
        return iteratorDFS(getIndex(startVertex));
    }

    public Iterator<T> iteratorDFS(int startIndex) {
        LinkedStack<Integer> stack = new LinkedStack<>();
        ArrayUnorderedList<T> result = new ArrayUnorderedList<>();

        if (!indexIsValid(startIndex)) {
            return result.iterator();
        }

        boolean[] visited = new boolean[numVertices];

        stack.push(startIndex);
        result.addToRear(vertices[startIndex]);
        visited[startIndex] = true;

        while (!stack.isEmpty()) {
            int x = stack.peek();
            boolean found = false;

            for (int i = 0; i < numVertices && !found; i++) {
                if (adjMatrix[x][i] && !visited[i]) {
                    stack.push(i);
                    result.addToRear(vertices[i]);
                    visited[i] = true;
                    found = true;
                }
            }

            if (!found && !stack.isEmpty()) {
                stack.pop();
            }
        }

        return result.iterator();
    }

    /**
     * Caminho mais curto usando BFS
     */
    @Override
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) {
        int startIndex = getIndex(startVertex);
        int targetIndex = getIndex(targetVertex);

        ArrayUnorderedList<T> result = new ArrayUnorderedList<>();

        if (!indexIsValid(startIndex) || !indexIsValid(targetIndex)) {
            return result.iterator();
        }

        // guarda o pai de cada vertice
        int[] parent = new int[numVertices];
        for (int i = 0; i < numVertices; i++) {
            parent[i] = -1;
        }

        boolean[] visited = new boolean[numVertices];
        LinkedQueue<Integer> queue = new LinkedQueue<>();

        queue.enqueue(startIndex);
        visited[startIndex] = true;

        while (!queue.isEmpty() && !visited[targetIndex]) {
            int current = queue.dequeue();

            for (int i = 0; i < numVertices; i++) {
                if (adjMatrix[current][i] && !visited[i]) {
                    parent[i] = current;
                    visited[i] = true;
                    queue.enqueue(i);

                    if (i == targetIndex) {
                        break;
                    }
                }
            }
        }

        if (!visited[targetIndex]) {
            return result.iterator();
        }

        // reconstruir caminho
        LinkedStack<Integer> path = new LinkedStack<>();
        int current = targetIndex;
        while (current != -1) {
            path.push(current);
            current = parent[current];
        }

        while (!path.isEmpty()) {
            result.addToRear(vertices[path.pop()]);
        }

        return result.iterator();
    }

    /**
     * Retorna um iterador que percorre todas as arestas (ligações) do grafo.
     * Cada elemento devolvido é um array de dois elementos: [vértice_origem, vértice_destino].
     *
     * <p>Nota: Como o grafo é não-direcionado, cada aresta é devolvida apenas uma vez
     * (i menor que j) para evitar duplicação.
     *
     * @return um iterador sobre as arestas do grafo.
     */
    public Iterator<T[]> iteratorEdges() {
        ArrayUnorderedList<T[]> edges = new ArrayUnorderedList<>();

        for (int i = 0; i < numVertices; i++) {
            for (int j = i + 1; j < numVertices; j++) {

                // Verifica se existe uma aresta (ligação) entre i e j
                if (adjMatrix[i][j]) {

                    @SuppressWarnings("unchecked")
                    T[] edge = (T[]) new Object[2];

                    // Os vértices são obtidos pela ordem dos índices (i, j)
                    edge[0] = vertices[i];
                    edge[1] = vertices[j];

                    edges.addToRear(edge);
                }
            }
        }

        return edges.iterator();
    }

    @Override
    public boolean isEmpty() {
        return numVertices == 0;
    }

    /**
     * Verifica se o grafo esta ligado
     */
    @Override
    public boolean isConnected() {
        if (isEmpty()) {
            return false;
        }

        Iterator<T> it = iteratorBFS(0);
        int count = 0;
        while (it.hasNext()) {
            it.next();
            count++;
        }

        return count == numVertices;
    }

    @Override
    public int size() {
        return numVertices;
    }

    /**
     * Devolve um vertice pelo indice
     */
    public T getVertex(int index) {
        if (indexIsValid(index)) {
            return vertices[index];
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Grafo com ").append(numVertices).append(" vertices\n");
        return sb.toString();
    }
}