package estruturas;

/**
 * Stack usando lista ligada
 */
public class LinkedStack<T> implements StackADT<T> {

    private LinearNode<T> top; // topo da stack
    private int count; // numero de elementos

    /**
     * Cria uma stack vazia
     */
    public LinkedStack() {
        top = null;
        count = 0;
    }

    /**
     * Adiciona um elemento ao topo
     */
    @Override
    public void push(T element) {
        LinearNode<T> temp = new LinearNode<>(element);
        temp.setNext(top);
        top = temp;
        count++;
    }

    /**
     * Remove e retorna o elemento do topo
     */
    @Override
    public T pop() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Stack");
        }

        T result = top.getElement();
        top = top.getNext();
        count--;

        return result;
    }

    /**
     * Retorna o elemento do topo sem remover
     */
    @Override
    public T peek() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Stack");
        }
        return top.getElement();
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
        LinearNode<T> current = top;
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

