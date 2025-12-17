package estruturas;

import java.util.Iterator;

/**
 * Grafo utilizando listas de adjacência (LinkedList).
 *
 * VANTAGENS sobre matriz de adjacência:
 * - Usa menos memória para grafos esparsos (poucos corredores)
 * - Adicionar arestas é O(1)
 * - Iterar sobre vizinhos é mais eficiente
 *
 * DESVANTAGENS:
 * - Verificar se existe aresta é O(grau do vértice) em vez de O(1)
 */
public class GraphLinkedList<T> implements GraphADT<T> {

    protected final int DEFAULT_CAPACITY = 10;
    protected int numVertices;
    protected T[] vertices;
    protected LinearNode<Integer>[] adjList;

    /**
     * Cria um grafo vazio
     */
    @SuppressWarnings("unchecked")
    public GraphLinkedList() {
        numVertices = 0;
        this.vertices = (T[]) new Object[DEFAULT_CAPACITY];
        this.adjList = new LinearNode[DEFAULT_CAPACITY];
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
        adjList[numVertices] = null;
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
            addToList(index1, index2);
            addToList(index2, index1);
        }
    }

    /**
     * Adiciona um índice à lista de adjacência de um vértice
     */
    private void addToList(int vertexIndex, int neighborIndex) {
        LinearNode<Integer> current = adjList[vertexIndex];
        while (current != null) {
            if (current.getElement() == neighborIndex) {
                return;
            }
            current = current.getNext();
        }

        LinearNode<Integer> newNode = new LinearNode<>(neighborIndex);
        newNode.setNext(adjList[vertexIndex]);
        adjList[vertexIndex] = newNode;
    }

    /**
     * Remove um vertice
     */
    @Override
    public void removeVertex(T vertex) {
        int index = getIndex(vertex);

        if (!indexIsValid(index)) {
            return;
        }

        for (int i = 0; i < numVertices; i++) {
            if (i != index) {
                removeFromList(i, index);
            }
        }

        for (int i = index; i < numVertices - 1; i++) {
            vertices[i] = vertices[i + 1];
            adjList[i] = adjList[i + 1];
        }

        numVertices--;

        for (int i = 0; i < numVertices; i++) {
            updateIndicesInList(i, index);
        }
    }

    /**
     * Remove um índice da lista de adjacência
     */
    private void removeFromList(int vertexIndex, int neighborIndex) {
        if (adjList[vertexIndex] == null) {
            return;
        }

        if (adjList[vertexIndex].getElement() == neighborIndex) {
            adjList[vertexIndex] = adjList[vertexIndex].getNext();
            return;
        }

        LinearNode<Integer> current = adjList[vertexIndex];
        while (current.getNext() != null) {
            if (current.getNext().getElement() == neighborIndex) {
                current.setNext(current.getNext().getNext());
                return;
            }
            current = current.getNext();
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
            removeFromList(index1, index2);
            removeFromList(index2, index1);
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
        LinearNode<Integer>[] novaAdjList = new LinearNode[vertices.length * 2];

        for (int i = 0; i < numVertices; i++) {
            novoVertices[i] = vertices[i];
            novaAdjList[i] = adjList[i];
        }

        vertices = novoVertices;
        adjList = novaAdjList;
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

            LinearNode<Integer> current = adjList[x];
            while (current != null) {
                int neighbor = current.getElement();
                if (!visited[neighbor]) {
                    queue.enqueue(neighbor);
                    visited[neighbor] = true;
                }
                current = current.getNext();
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

            LinearNode<Integer> current = adjList[x];
            while (current != null && !found) {
                int neighbor = current.getElement();
                if (!visited[neighbor]) {
                    stack.push(neighbor);
                    result.addToRear(vertices[neighbor]);
                    visited[neighbor] = true;
                    found = true;
                }
                current = current.getNext();
            }

            if (!found && !stack.isEmpty()) {
                stack.pop();
            }
        }

        return result.iterator();
    }

    private void updateIndicesInList(int vertexIndex, int removedIndex) {
        LinearNode<Integer> current = adjList[vertexIndex];
        while (current != null) {
            if (current.getElement() > removedIndex) {
                current.setElement(current.getElement() - 1);
            }
            current = current.getNext();
        }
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

            LinearNode<Integer> neighbor = adjList[current];
            while (neighbor != null) {
                int i = neighbor.getElement();
                if (!visited[i]) {
                    parent[i] = current;
                    visited[i] = true;
                    queue.enqueue(i);

                    if (i == targetIndex) {
                        break;
                    }
                }
                neighbor = neighbor.getNext();
            }
        }

        if (!visited[targetIndex]) {
            return result.iterator();
        }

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
     * Retorna um iterador sobre as arestas do grafo
     */
    public Iterator<T[]> iteratorEdges() {
        ArrayUnorderedList<T[]> edges = new ArrayUnorderedList<>();

        for (int i = 0; i < numVertices; i++) {
            LinearNode<Integer> current = adjList[i];
            while (current != null) {
                int j = current.getElement();
                if (i < j) {
                    @SuppressWarnings("unchecked")
                    T[] edge = (T[]) new Object[2];
                    edge[0] = vertices[i];
                    edge[1] = vertices[j];
                    edges.addToRear(edge);
                }
                current = current.getNext();
            }
        }

        return edges.iterator();
    }

    @Override
    public boolean isEmpty() {
        return numVertices == 0;
    }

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

    public T getVertex(int index) {
        if (indexIsValid(index)) {
            return vertices[index];
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Grafo (Lista de Adjacência) com ").append(numVertices).append(" vertices\n");
        return sb.toString();
    }
}
