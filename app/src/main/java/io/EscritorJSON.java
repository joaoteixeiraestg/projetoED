package io;

import estruturas.*;
import java.io.*;
import java.util.Iterator;
import jogo.*;
import modelo.*;

/**
 * Gera ficheiros JSON com os resultados do jogo e labirintos (mapas).
 *
 * <p>Esta classe é responsável por:
 * <ul>
 * <li>Gerar relatórios JSON do jogo terminado (estatísticas, vencedor, histórico)</li>
 * <li>Gravar labirintos em ficheiros JSON (para edição de mapas)</li>
 * </ul>
 *
 * @author ED2025
 * @see Jogo
 * @see LeitorJSON
 */
public class EscritorJSON {

    /**
     * Gera um relatório JSON com os resultados do jogo.
     *
     * <p>O relatório inclui:
     * <ul>
     * <li>Nome do labirinto</li>
     * <li>Número total de turnos</li>
     * <li>Vencedor (se houver)</li>
     * <li>Estatísticas de todos os jogadores</li>
     * <li>Histórico de ações</li>
     * </ul>
     *
     * @param jogo o jogo terminado
     * @param caminhoFicheiro caminho onde gravar o relatório
     * @throws IOException se houver erro ao escrever o ficheiro
     */
    public void gerarRelatorio(Jogo jogo, String caminhoFicheiro) throws IOException {
        StringBuilder json = new StringBuilder();

        json.append("{\n");

        json.append("  \"labirinto\": \"").append(jogo.getLabirinto().getNome()).append("\",\n");
        json.append("  \"turnosTotal\": ").append(jogo.getTurnoAtual()).append(",\n");
        json.append("  \"jogoTerminado\": ").append(jogo.isJogoTerminado()).append(",\n");

        Jogador vencedor = jogo.getVencedor();
        if (vencedor != null) {
            json.append("  \"vencedor\": {\n");
            json.append("    \"id\": ").append(vencedor.getId()).append(",\n");
            json.append("    \"nome\": \"").append(vencedor.getNome()).append("\",\n");
            json.append("    \"isBot\": ").append(vencedor.isBot()).append(",\n");
            json.append("    \"enigmasResolvidos\": ").append(vencedor.getEnigmasResolvidos()).append(",\n");
            json.append("    \"alavancasAtivadas\": ").append(vencedor.getAlavancasAtivadas()).append("\n");
            json.append("  },\n");
        } else {
            json.append("  \"vencedor\": null,\n");
        }

        json.append("  \"jogadores\": [\n");
        boolean primeiro = true;
        for (Jogador j : jogo.getJogadores()) {
            if (!primeiro) json.append(",\n");
            primeiro = false;

            json.append("    {\n");
            json.append("      \"id\": ").append(j.getId()).append(",\n");
            json.append("      \"nome\": \"").append(j.getNome()).append("\",\n");
            json.append("      \"isBot\": ").append(j.isBot()).append(",\n");
            json.append("      \"vencedor\": ").append(j.isVencedor()).append(",\n");
            json.append("      \"enigmasResolvidos\": ").append(j.getEnigmasResolvidos()).append(",\n");
            json.append("      \"alavancasAtivadas\": ").append(j.getAlavancasAtivadas()).append(",\n");

            json.append("      \"historico\": [");
            boolean primeiraPos = true;
            for (Divisao d : j.getHistorico()) {
                if (!primeiraPos) json.append(", ");
                primeiraPos = false;
                json.append("\"").append(d.getNome()).append("\"");
            }
            json.append("]\n");

            json.append("    }");
        }
        json.append("\n  ],\n");

        json.append("  \"historicoAcoes\": [\n");
        primeiro = true;
        for (String acao : jogo.getHistoricoAcoes()) {
            if (!primeiro) json.append(",\n");
            primeiro = false;
            String acaoEscapada = acao.replace("\\", "\\\\").replace("\"", "\\\"");
            json.append("    \"").append(acaoEscapada).append("\"");
        }
        json.append("\n  ]\n");

        json.append("}\n");

        try (PrintWriter writer = new PrintWriter(new FileWriter(caminhoFicheiro))) {
            writer.print(json.toString());
        }

        System.out.println("Relatório do jogo guardado em: " + caminhoFicheiro);
    }

    /**
     * Gera um relatório automático com nome baseado no timestamp.
     * Cria o diretório se não existir.
     *
     * @param jogo o jogo terminado
     * @param pasta a pasta onde gravar (ex: "relatorios")
     * @return o caminho completo do ficheiro criado
     * @throws IOException se houver erro ao criar o diretório ou escrever o ficheiro
     */
    public String gerarRelatorioAutomatico(Jogo jogo, String pasta) throws IOException {

        File diretorioRelatorios = new File(pasta);

        if (!diretorioRelatorios.exists()) {
            System.out.println("Diretório de relatórios não encontrado. A tentar criar: " + pasta);
            if (!diretorioRelatorios.mkdirs()) {
                throw new IOException("Falha ao criar o diretório: " + pasta + ". Verifique as permissões de escrita.");
            }
        }

        String separador = File.separator;
        long timestamp = System.currentTimeMillis();
        String nomeFicheiro = "relatorio_" + timestamp + ".json";
        String caminhoCompleto = pasta + separador + nomeFicheiro;

        gerarRelatorio(jogo, caminhoCompleto);

        return caminhoCompleto;
    }

    /**
     * Converte o objeto Labirinto num String JSON.
     *
     * @param labirinto o objeto Labirinto a serializar
     * @return String JSON formatada
     */
    public String serializarLabirinto(Labirinto labirinto) {
        StringBuilder json = new StringBuilder();

        json.append("{\n");
        json.append("  \"nome\": \"").append(labirinto.getNome()).append("\",\n");

        json.append("  \"divisoes\": [\n");
        boolean primeiraDivisao = true;

        for (Divisao d : labirinto.getDivisoes()) {
            if (!primeiraDivisao) json.append(",\n");
            primeiraDivisao = false;

            json.append("    {\n");
            json.append("      \"nome\": \"").append(d.getNome()).append("\",\n");
            json.append("      \"tipo\": \"").append(d.getTipo().toString()).append("\"");

            if (d.isBloqueada()) {
                json.append(",\n      \"bloqueada\": true");
            }

            if (d.getTipo() == TipoDivisao.ALAVANCA) {
                ArrayUnorderedList<String> passagens = d.getPassagensDesbloqueadas();
                if (passagens != null && passagens.size() > 0) {
                    json.append(",\n      \"desbloqueiaPassagens\": [");
                    boolean primeiroPassagem = true;
                    for (String p : passagens) {
                        if (!primeiroPassagem) json.append(", ");
                        primeiroPassagem = false;
                        json.append("\"").append(p).append("\"");
                    }
                    json.append("]");
                }
            }

            json.append("\n    }");
        }
        json.append("\n  ],\n");

        json.append("  \"corredores\": [\n");
        boolean primeiroCorredor = true;

        Iterator edgeIterator = labirinto.getMapa().iteratorEdges();

        while (edgeIterator.hasNext()) {
            Object[] edge = (Object[]) edgeIterator.next();

            Divisao de = (Divisao) edge[0];
            Divisao para = (Divisao) edge[1];

            if (de.equals(para)) continue;

            if (!primeiroCorredor) json.append(",\n");
            primeiroCorredor = false;

            json.append("    {\n");
            json.append("      \"de\": \"").append(de.getNome()).append("\",\n");
            json.append("      \"para\": \"").append(para.getNome()).append("\"\n");
            json.append("    }");
        }

        json.append("\n  ]\n");

        json.append("}\n");

        return json.toString();
    }


    /**
     * Grava um Labirinto num ficheiro JSON.
     * Reutiliza a lógica de criação de diretórios da função de relatórios.
     *
     * @param labirinto O labirinto a ser salvo
     * @param nomeFicheiro O nome do ficheiro (ex: "meu_mapa.json")
     * @param pasta A pasta onde salvar (ex: "maps")
     * @throws IOException Se houver erro de escrita ou criação de diretório
     */
    public void gravarLabirinto(Labirinto labirinto, String nomeFicheiro, String pasta) throws IOException {

        File diretorio = new File(pasta);
        if (!diretorio.exists()) {
            if (!diretorio.mkdirs()) {
                throw new IOException("Falha ao criar o diretório: " + pasta);
            }
        }

        String separador = File.separator;
        String caminhoCompleto = pasta + separador + nomeFicheiro;
        String jsonConteudo = serializarLabirinto(labirinto);

        try (PrintWriter writer = new PrintWriter(new FileWriter(caminhoCompleto))) {
            writer.print(jsonConteudo);
        }

        System.out.println("Labirinto guardado em: " + caminhoCompleto);
    }
}