package estruturas;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista usando array
 */
public abstract class ArrayList<T> implements ListADT<T> {

    private static final int DEFAULT_CAPACITY = 100;
    protected T[] list; // array para guardar os elementos
    protected int rear; // proxima posicao livre

    /**
     * Cria uma lista vazia
     */
    public ArrayList() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Cria uma lista com capacidade especifica
     */
    @SuppressWarnings("unchecked")
    public ArrayList(int initialCapacity) {
        this.list = (T[]) new Object[initialCapacity];
        this.rear = 0;
    }

    /**
     * Remove e retorna o primeiro elemento
     */
    @Override
    public T removeFirst() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }

        T result = list[0];
        rear--;

        // mover elementos para a esquerda
        for (int i = 0; i < rear; i++) {
            list[i] = list[i + 1];
        }
        list[rear] = null;

        return result;
    }

    /**
     * Remove e retorna o ultimo elemento
     */
    @Override
    public T removeLast() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }

        rear--;
        T result = list[rear];
        list[rear] = null;

        return result;
    }

    /**
     * Remove e retorna um elemento especifico
     */
    @Override
    public T remove(T element) throws EmptyCollectionException, ElementNotFoundException {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }

        // procurar o elemento
        int index = -1;
        for (int i = 0; i < rear; i++) {
            if (element.equals(list[i])) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            throw new ElementNotFoundException("List");
        }

        T result = list[index];
        rear--;

        // mover elementos para a esquerda
        for (int i = index; i < rear; i++) {
            list[i] = list[i + 1];
        }
        list[rear] = null;

        return result;
    }

    /**
     * Retorna o primeiro elemento
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        return list[0];
    }

    /**
     * Retorna o ultimo elemento
     */
    @Override
    public T last() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        return list[rear - 1];
    }

    /**
     * Verifica se contem um elemento
     */
    @Override
    public boolean contains(T target) {
        for (int i = 0; i < rear; i++) {
            if (target.equals(list[i])) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica se esta vazia
     */
    @Override
    public boolean isEmpty() {
        return rear == 0;
    }

    /**
     * Retorna o numero de elementos
     */
    @Override
    public int size() {
        return rear;
    }

    /**
     * Duplica o tamanho do array
     */
    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        T[] novo = (T[]) new Object[list.length * 2];
        for (int i = 0; i < list.length; i++) {
            novo[i] = list[i];
        }
        list = novo;
    }

    @Override
    public Iterator<T> iterator() {
        return new ArrayIterator();
    }

    /**
     * Iterador simples para a lista
     */
    private class ArrayIterator implements Iterator<T> {
        private int current = 0;

        @Override
        public boolean hasNext() {
            return current < rear;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return list[current++];
        }
    }
}
