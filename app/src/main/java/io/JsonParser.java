package io;

import estruturas.ArrayUnorderedList;
import java.io.*;
import java.nio.charset.StandardCharsets;
import main.LabirintoDaGloria;

/**
 * JsonParser é um parser JSON simples, implementado sem bibliotecas externas.
 *
 * Suporta:
 * - Objetos { }
 * - Arrays [ ]
 * - Strings "..."
 * - Números
 * - Boolean (true/false)
 */
public class JsonParser {

    private String json;
    private int pos;

    /**
     * @param caminhoFicheiro caminho RELATIVO ao diretório resources (ex: "mapas/mapa_exemplo.json")
     * @return conteúdo do ficheiro
     * @throws IOException se o ficheiro não for encontrado ou houver erro de leitura
     */
    public static String lerFicheiro(String caminhoFicheiro) throws IOException {

        // Normaliza o caminho para usar / em vez de \ (Windows)
        String caminhoNormalizado = caminhoFicheiro.replace('\\', '/');

        InputStream inputStream = LabirintoDaGloria.class.getClassLoader()
                .getResourceAsStream(caminhoNormalizado);

        if (inputStream == null) {
            throw new FileNotFoundException("Erro: Recurso não encontrado em src/main/resources/" + caminhoNormalizado);
        }

        StringBuilder sb = new StringBuilder();
        try (InputStreamReader isr = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(isr)) {

            String linha;
            while ((linha = reader.readLine()) != null) {
                sb.append(linha).append("\n");
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e) {
            }
        }
        return sb.toString();
    }

    /**
     * Faz parse de uma string JSON.
     *
     * @param jsonString a string JSON
     * @return um JsonObject ou JsonArray
     */
    public Object parse(String jsonString) {
        this.json = jsonString.trim();
        this.pos = 0;
        return parseValue();
    }

    private Object parseValue() {
        skipWhitespace();
        if (pos >= json.length()) return null;

        char c = json.charAt(pos);

        if (c == '{') return parseObject();
        if (c == '[') return parseArray();
        if (c == '"') return parseString();
        if (c == 't' || c == 'f') return parseBoolean();
        if (c == 'n') return parseNull();
        if (Character.isDigit(c) || c == '-') return parseNumber();

        return null;
    }

    private JsonObject parseObject() {
        JsonObject obj = new JsonObject();
        pos++;
        skipWhitespace();

        while (pos < json.length() && json.charAt(pos) != '}') {
            skipWhitespace();
            if (json.charAt(pos) == '}') break;

            String key = parseString();
            skipWhitespace();
            pos++;
            skipWhitespace();

            Object value = parseValue();
            obj.put(key, value);

            skipWhitespace();
            if (pos < json.length() && json.charAt(pos) == ',') {
                pos++;
            }
        }
        pos++;
        return obj;
    }

    private JsonArray parseArray() {
        JsonArray arr = new JsonArray();
        pos++;
        skipWhitespace();

        while (pos < json.length() && json.charAt(pos) != ']') {
            skipWhitespace();
            if (json.charAt(pos) == ']') break;

            Object value = parseValue();
            arr.add(value);

            skipWhitespace();
            if (pos < json.length() && json.charAt(pos) == ',') {
                pos++;
            }
        }
        pos++;
        return arr;
    }

    private String parseString() {
        pos++;
        StringBuilder sb = new StringBuilder();

        while (pos < json.length() && json.charAt(pos) != '"') {
            if (json.charAt(pos) == '\\') {
                pos++;
                if (pos < json.length()) {
                    char escaped = json.charAt(pos);
                    switch (escaped) {
                        case 'n': sb.append('\n'); break;
                        case 't': sb.append('\t'); break;
                        case 'r': sb.append('\r'); break;
                        default: sb.append(escaped);
                    }
                }
            } else {
                sb.append(json.charAt(pos));
            }
            pos++;
        }
        pos++;
        return sb.toString();
    }

    private Number parseNumber() {
        int start = pos;
        if (json.charAt(pos) == '-') pos++;
        while (pos < json.length() && (Character.isDigit(json.charAt(pos)) || json.charAt(pos) == '.')) {
            pos++;
        }
        String numStr = json.substring(start, pos);
        if (numStr.contains(".")) {
            return Double.parseDouble(numStr);
        }
        return Integer.parseInt(numStr);
    }

    private Boolean parseBoolean() {
        if (json.substring(pos).startsWith("true")) {
            pos += 4;
            return true;
        }
        pos += 5;
        return false;
    }

    private Object parseNull() {
        pos += 4;
        return null;
    }

    private void skipWhitespace() {
        while (pos < json.length() && Character.isWhitespace(json.charAt(pos))) {
            pos++;
        }
    }
}