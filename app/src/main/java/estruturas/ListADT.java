package estruturas;

import java.util.Iterator;

/**
 * Interface para uma Lista
 */
public interface ListADT<T> extends Iterable<T> {

    /**
     * Remove e retorna o primeiro elemento
     */
    public T removeFirst() throws EmptyCollectionException;

    /**
     * Remove e retorna o ultimo elemento
     */
    public T removeLast() throws EmptyCollectionException;

    /**
     * Remove e retorna um elemento especifico
     */
    public T remove(T element) throws EmptyCollectionException, ElementNotFoundException;

    /**
     * Retorna o primeiro elemento sem remover
     */
    public T first() throws EmptyCollectionException;

    /**
     * Retorna o ultimo elemento sem remover
     */
    public T last() throws EmptyCollectionException;

    /**
     * Verifica se contem um elemento
     */
    public boolean contains(T target);

    /**
     * Verifica se esta vazia
     */
    public boolean isEmpty();

    /**
     * Retorna o numero de elementos
     */
    public int size();

    /**
     * Retorna um iterador
     */
    @Override
    public Iterator<T> iterator();

    @Override
    public String toString();
}

