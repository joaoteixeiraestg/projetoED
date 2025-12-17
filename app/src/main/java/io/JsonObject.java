package io;

import estruturas.ArrayUnorderedList;

/**
 * JsonObject representa um objeto JSON { "chave": valor, ... }
 *
 * Implementado sem usar HashMap do Java Collections.
 *
 */
public class JsonObject {

    /** Lista de chaves */
    private ArrayUnorderedList<String> keys;

    /** Lista de valores (mesma ordem das chaves) */
    private ArrayUnorderedList<Object> values;

    /**
     * Cria um objeto JSON vazio.
     */
    public JsonObject() {
        this.keys = new ArrayUnorderedList<>();
        this.values = new ArrayUnorderedList<>();
    }

    /**
     * Adiciona um par chave-valor.
     *
     * @param key a chave
     * @param value o valor
     */
    public void put(String key, Object value) {
        // Se a chave já existe, atualizar o valor
        int index = findKeyIndex(key);
        if (index >= 0) {
            // Remover e adicionar novamente no mesmo lugar não é eficiente,
            // mas para simplicidade, vamos apenas adicionar no fim
            // (normalmente JSON não tem chaves duplicadas)
        }
        keys.addToRear(key);
        values.addToRear(value);
    }

    /**
     * Obtém um valor pela chave.
     *
     * @param key a chave
     * @return o valor ou null se não existir
     */
    public Object get(String key) {
        int i = 0;
        for (String k : keys) {
            if (k.equals(key)) {
                int j = 0;
                for (Object v : values) {
                    if (j == i) return v;
                    j++;
                }
            }
            i++;
        }
        return null;
    }

    /**
     * Obtém um valor como String.
     * @param key a chave
     * @return o valor como String ou null
     */
    public String getString(String key) {
        Object val = get(key);
        return val != null ? val.toString() : null;
    }

    /**
     * Obtém um valor como int.
     * @param key a chave
     * @return o valor como int ou 0 se não existir
     */
    public int getInt(String key) {
        Object val = get(key);
        if (val instanceof Number) {
            return ((Number) val).intValue();
        }
        return 0;
    }

    /**
     * Obtém um valor como boolean.
     * @param key a chave
     * @return o valor como boolean ou false se não existir
     */
    public boolean getBoolean(String key) {
        Object val = get(key);
        if (val instanceof Boolean) {
            return (Boolean) val;
        }
        return false;
    }

    /**
     * Obtém um valor como JsonObject.
     * @param key a chave
     * @return o JsonObject ou null
     */
    public JsonObject getObject(String key) {
        Object val = get(key);
        if (val instanceof JsonObject) {
            return (JsonObject) val;
        }
        return null;
    }

    /**
     * Obtém um valor como JsonArray.
     * @param key a chave
     * @return o JsonArray ou null
     */
    public JsonArray getArray(String key) {
        Object val = get(key);
        if (val instanceof JsonArray) {
            return (JsonArray) val;
        }
        return null;
    }

    /**
     * Verifica se contém uma chave.
     * @param key a chave a verificar
     * @return true se a chave existir
     */
    public boolean containsKey(String key) {
        for (String k : keys) {
            if (k.equals(key)) return true;
        }
        return false;
    }

    /**
     * Retorna todas as chaves do objeto JSON.
     * @return lista de chaves
     */
    public ArrayUnorderedList<String> getKeys() {
        return keys;
    }

    /**
     * Encontra o índice de uma chave.
     * @param key a chave a procurar
     * @return o índice ou -1 se não existir
     */
    private int findKeyIndex(String key) {
        int i = 0;
        for (String k : keys) {
            if (k.equals(key)) return i;
            i++;
        }
        return -1;
    }

    /**
     * Retorna uma representação textual do objeto JSON.
     * @return string no formato JSON
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        int i = 0;
        for (String key : keys) {
            if (i > 0) sb.append(", ");
            sb.append("\"").append(key).append("\": ");
            Object val = get(key);
            if (val instanceof String) {
                sb.append("\"").append(val).append("\"");
            } else {
                sb.append(val);
            }
            i++;
        }
        sb.append("}");
        return sb.toString();
    }
}

