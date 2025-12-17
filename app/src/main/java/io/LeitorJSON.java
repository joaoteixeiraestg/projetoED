package io;

import estruturas.ArrayUnorderedList;
import java.io.File;
import java.io.IOException;
import jogo.Labirinto;
import modelo.*;

/**
 * LeitorJSON lê ficheiros JSON de mapas e enigmas.
 *
 * Esta classe é responsável por:
 * <ul>
 * <li>Ler ficheiros JSON de mapas de labirinto</li>
 * <li>Ler ficheiros JSON de enigmas</li>
 * <li>Converter JSON em objetos Java (Labirinto, Divisao, Enigma)</li>
 * </ul>
 *
 * @see Labirinto
 * @see Enigma
 */
public class LeitorJSON {

    /** Parser JSON interno */
    private JsonParser parser;

    /**
     * Cria um novo leitor JSON.
     */
    public LeitorJSON() {
        this.parser = new JsonParser();
    }

    /**
     * Lê um labirinto de um ficheiro JSON.
     *
     * @param caminhoFicheiro caminho para o ficheiro JSON
     * @return o labirinto criado
     * @throws IOException se houver erro de leitura
     */
    public Labirinto lerLabirinto(String caminhoFicheiro) throws IOException {

        String caminhoLimpo = caminhoFicheiro;

        if (caminhoFicheiro.contains("app" + File.separator + "src" + File.separator + "main" + File.separator + "resources")) {
            int lastIndex = caminhoFicheiro.lastIndexOf("mapas" + File.separator);
            if (lastIndex != -1) {
                caminhoLimpo = caminhoFicheiro.substring(lastIndex);
            }
        }

        String jsonString = JsonParser.lerFicheiro(caminhoLimpo);
        JsonObject json = (JsonObject) parser.parse(jsonString);

        String nome = json.getString("nome");
        Labirinto labirinto = new Labirinto(nome);

        JsonArray divisoesJson = json.getArray("divisoes");
        for (int i = 0; i < divisoesJson.size(); i++) {
            JsonObject divJson = divisoesJson.getObject(i);

            String nomeDivisao = divJson.getString("nome");
            String tipoStr = divJson.getString("tipo");
            TipoDivisao tipo = TipoDivisao.valueOf(tipoStr);

            Divisao divisao = new Divisao(nomeDivisao, tipo);

            if (divJson.containsKey("bloqueada")) {
                divisao.setBloqueada(divJson.getBoolean("bloqueada"));
            }

            if (divJson.containsKey("desbloqueiaPassagens")) {
                JsonArray passagens = divJson.getArray("desbloqueiaPassagens");
                for (int j = 0; j < passagens.size(); j++) {
                    divisao.addPassagemDesbloqueada(passagens.getString(j));
                }
            }

            labirinto.addDivisao(divisao);
        }

        JsonArray corredoresJson = json.getArray("corredores");
        for (int i = 0; i < corredoresJson.size(); i++) {
            JsonObject corrJson = corredoresJson.getObject(i);

            String de = corrJson.getString("de");
            String para = corrJson.getString("para");

            labirinto.addCorredor(de, para);
        }

        return labirinto;
    }

    /**
     * Lê enigmas de um ficheiro JSON.
     *
     * @param caminhoFicheiro caminho para o ficheiro JSON
     * @return lista de enigmas
     * @throws IOException se houver erro de leitura
     */
    public ArrayUnorderedList<Enigma> lerEnigmas(String caminhoFicheiro) throws IOException {
        String jsonString = JsonParser.lerFicheiro(caminhoFicheiro);
        JsonObject json = (JsonObject) parser.parse(jsonString);

        ArrayUnorderedList<Enigma> enigmas = new ArrayUnorderedList<>();

        JsonArray enigmasJson = json.getArray("enigmas");
        for (int i = 0; i < enigmasJson.size(); i++) {
            JsonObject enigmaJson = enigmasJson.getObject(i);

            String id = enigmaJson.getString("id");
            String pergunta = enigmaJson.getString("pergunta");
            int respostaCorreta = enigmaJson.getInt("respostaCorreta");

            Enigma enigma = new Enigma(id, pergunta, respostaCorreta);

            JsonArray opcoes = enigmaJson.getArray("opcoes");
            for (int j = 0; j < opcoes.size(); j++) {
                enigma.addOpcao(opcoes.getString(j));
            }

            enigmas.addToRear(enigma);
        }

        return enigmas;
    }
}