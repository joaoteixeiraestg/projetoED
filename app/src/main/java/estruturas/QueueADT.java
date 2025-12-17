package estruturas;

/**
 * Interface para uma Queue (fila)
 */
public interface QueueADT<T> {

    /**
     * Adiciona um elemento ao fim da fila
     */
    public void enqueue(T element);

    /**
     * Remove e retorna o elemento da frente
     */
    public T dequeue() throws EmptyCollectionException;

    /**
     * Retorna o elemento da frente sem remover
     */
    public T first() throws EmptyCollectionException;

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

