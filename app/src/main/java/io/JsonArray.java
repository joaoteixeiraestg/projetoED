package io;

import estruturas.ArrayUnorderedList;
import java.util.Iterator;

/**
 * JsonArray representa um array JSON [ valor1, valor2, ... ]
 *
 * @author ED
 */
public class JsonArray implements Iterable<Object> {

    /** Lista de elementos */
    private ArrayUnorderedList<Object> elements;

    /**
     * Cria um array JSON vazio.
     */
    public JsonArray() {
        this.elements = new ArrayUnorderedList<>();
    }

    /**
     * Adiciona um elemento ao array.
     *
     * @param value o valor a adicionar
     */
    public void add(Object value) {
        elements.addToRear(value);
    }

    /**
     * Obtém um elemento por índice.
     *
     * @param index o índice
     * @return o elemento
     */
    public Object get(int index) {
        int i = 0;
        for (Object elem : elements) {
            if (i == index) return elem;
            i++;
        }
        return null;
    }

    /**
     * Obtém um elemento como String.
     * @param index o índice do elemento
     * @return o elemento como String ou null
     */
    public String getString(int index) {
        Object val = get(index);
        return val != null ? val.toString() : null;
    }

    /**
     * Obtém um elemento como int.
     * @param index o índice do elemento
     * @return o elemento como int ou 0 se não existir
     */
    public int getInt(int index) {
        Object val = get(index);
        if (val instanceof Number) {
            return ((Number) val).intValue();
        }
        return 0;
    }

    /**
     * Obtém um elemento como JsonObject.
     * @param index o índice do elemento
     * @return o JsonObject ou null
     */
    public JsonObject getObject(int index) {
        Object val = get(index);
        if (val instanceof JsonObject) {
            return (JsonObject) val;
        }
        return null;
    }

    /**
     * Obtém um elemento como JsonArray.
     * @param index o índice do elemento
     * @return o JsonArray ou null
     */
    public JsonArray getArray(int index) {
        Object val = get(index);
        if (val instanceof JsonArray) {
            return (JsonArray) val;
        }
        return null;
    }

    /**
     * Retorna o tamanho do array.
     * @return número de elementos
     */
    public int size() {
        return elements.size();
    }

    /**
     * Verifica se o array está vazio.
     * @return true se não tiver elementos
     */
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    /**
     * Retorna um iterador para percorrer os elementos.
     * @return iterador de objetos
     */
    @Override
    public Iterator<Object> iterator() {
        return elements.iterator();
    }

    /**
     * Retorna uma representação textual do array JSON.
     * @return string no formato JSON
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        int i = 0;
        for (Object elem : elements) {
            if (i > 0) sb.append(", ");
            if (elem instanceof String) {
                sb.append("\"").append(elem).append("\"");
            } else {
                sb.append(elem);
            }
            i++;
        }
        sb.append("]");
        return sb.toString();
    }
}

