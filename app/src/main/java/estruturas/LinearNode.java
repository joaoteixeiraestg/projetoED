package estruturas;

/**
 * Nó para uma lista ligada
 */
public class LinearNode<T> {

    private LinearNode<T> next; // referencia para o proximo no
    private T element; // elemento guardado neste no

    /**
     * Cria um no vazio
     */
    public LinearNode() {
        next = null;
        element = null;
    }

    /**
     * Cria um no com um elemento
     */
    public LinearNode(T elem) {
        next = null;
        element = elem;
    }

    /**
     * Retorna o proximo no
     */
    public LinearNode<T> getNext() {
        return next;
    }

    /**
     * Define o proximo no
     */
    public void setNext(LinearNode<T> node) {
        next = node;
    }

    /**
     * Retorna o elemento
     */
    public T getElement() {
        return element;
    }

    /**
     * Define o elemento
     */
    public void setElement(T elem) {
        element = elem;
    }
}

