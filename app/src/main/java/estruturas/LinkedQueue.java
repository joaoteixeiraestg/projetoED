package estruturas;

/**
 * Queue usando lista ligada
 */
public class LinkedQueue<T> implements QueueADT<T> {

    private LinearNode<T> front; // frente da fila
    private LinearNode<T> rear; // fim da fila
    private int count; // numero de elementos

    /**
     * Cria uma fila vazia
     */
    public LinkedQueue() {
        front = null;
        rear = null;
        count = 0;
    }

    /**
     * Adiciona um elemento ao fim da fila
     */
    @Override
    public void enqueue(T element) {
        LinearNode<T> node = new LinearNode<>(element);

        if (isEmpty()) {
            front = node;
        } else {
            rear.setNext(node);
        }

        rear = node;
        count++;
    }

    /**
     * Remove e retorna o elemento da frente
     */
    @Override
    public T dequeue() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Queue");
        }

        T result = front.getElement();
        front = front.getNext();
        count--;

        if (isEmpty()) {
            rear = null;
        }

        return result;
    }

    /**
     * Retorna o elemento da frente sem remover
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Queue");
        }
        return front.getElement();
    }

    /**
     * Verifica se esta vazia
     */
    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Retorna o numero de elementos
     */
    @Override
    public int size() {
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        LinearNode<T> current = front;
        while (current != null) {
            sb.append(current.getElement());
            if (current.getNext() != null) {
                sb.append(", ");
            }
            current = current.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
}

