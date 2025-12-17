package estruturas;

/**
 * Interface para uma lista nao ordenada
 */
public interface UnorderedListADT<T> extends ListADT<T> {

    /**
     * Adiciona um elemento no inicio da lista
     */
    public void addToFront(T element);

    /**
     * Adiciona um elemento no fim da lista
     */
    public void addToRear(T element);

    /**
     * Adiciona um elemento depois de outro
     */
    public void addAfter(T element, T target) throws ElementNotFoundException;
}

