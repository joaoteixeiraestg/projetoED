package modelo;

import estruturas.ArrayUnorderedList;

/**
 * Enigma representa uma pergunta de raciocínio com várias opções de resposta.
 * Exemplo de enigma:
 *   Pergunta: "Quanto é 2 + 2?"
 *   Opções: ["3", "4", "5", "22"]
 *   Resposta correta: 1 (índice da opção "4")
 *
 */
public class Enigma {

    /** Identificador único do enigma */
    private String id;

    /** A pergunta a fazer ao jogador */
    private String pergunta;

    /** Lista de opções de resposta */
    private ArrayUnorderedList<String> opcoes;

    /** Índice da resposta correta*/
    private int respostaCorreta;

    /** Indica se este enigma já foi usado nesta partida */
    private boolean usado;

    /**
     * Cria um novo enigma.
     *
     * @param id identificador único
     * @param pergunta a pergunta
     * @param respostaCorreta índice da resposta correta
     */
    public Enigma(String id, String pergunta, int respostaCorreta) {
        this.id = id;
        this.pergunta = pergunta;
        this.opcoes = new ArrayUnorderedList<>();
        this.respostaCorreta = respostaCorreta;
        this.usado = false;
    }

    /**
     * Adiciona uma opção de resposta.
     *
     * @param opcao a opção a adicionar
     */
    public void addOpcao(String opcao) {
        opcoes.addToRear(opcao);
    }

    /**
     * Verifica se uma resposta está correta.
     *
     * @param indice o índice da resposta escolhida
     * @return true se a resposta está correta
     */
    public boolean verificarResposta(int indice) {
        return indice == respostaCorreta;
    }


    public String getId() {
        return id;
    }

    public String getPergunta() {
        return pergunta;
    }

    public ArrayUnorderedList<String> getOpcoes() {
        return opcoes;
    }

    public int getRespostaCorreta() {
        return respostaCorreta;
    }

    public boolean isUsado() {
        return usado;
    }

    public void setUsado(boolean usado) {
        this.usado = usado;
    }

    /**
     * Retorna o número de opções.
     *
     * @return número de opções
     */
    public int getNumOpcoes() {
        return opcoes.size();
    }

    /**
     * Retorna uma representação textual do enigma formatada.
     * Inclui a pergunta e todas as opções numeradas.
     *
     * @return string formatada com o enigma
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════╗\n");
        sb.append("║  ENIGMA                                  ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append("║ ").append(pergunta).append("\n");
        sb.append("╠══════════════════════════════════════════╣\n");

        int i = 1;
        for (String opcao : opcoes) {
            sb.append("║  ").append(i).append(") ").append(opcao).append("\n");
            i++;
        }

        sb.append("╚══════════════════════════════════════════╝");
        return sb.toString();
    }
}

