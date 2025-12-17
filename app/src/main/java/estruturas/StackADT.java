package estruturas;

/**
 * Interface para uma Stack
 */
public interface StackADT<T> {

    /**
     * Adiciona um elemento ao topo
     */
    public void push(T element);

    /**
     * Remove e retorna o elemento do topo
     */
    public T pop() throws EmptyCollectionException;

    /**
     * Retorna o elemento do topo sem remover
     */
    public T peek() throws EmptyCollectionException;

    /**
     * Verifica se esta vazia
     */
    public boolean isEmpty();

    /**
     * Retorna o numero de elementos
     */
    public int size();

    @Override
    public String toString();
}

