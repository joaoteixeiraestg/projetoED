package jogo;

import estruturas.ArrayUnorderedList;
import io.EscritorJSON;
import java.io.IOException;
import modelo.*;

/**
 * GestorDeMapas é responsável por criar, editar e salvar novos labirintos.
 */
public class GestorDeMapas {

    private Labirinto labirintoAtual;
    private EscritorJSON escritor;
    private int contadorDivisoes = 1;

    public GestorDeMapas() {
        this.escritor = new EscritorJSON();
    }

    /**
     * Define um labirinto já existente como o labirinto atual em edição.
     * @param labirinto O labirinto carregado.
     */
    public void setLabirintoAtual(Labirinto labirinto) {
        this.labirintoAtual = labirinto;
        this.contadorDivisoes = (labirinto != null) ? labirinto.getNumDivisoes() + 1 : 1;
    }

    /**
     * Inicia a criação de um novo labirinto.
     * @param nome O nome a dar ao novo labirinto.
     */
    public void criarNovoLabirinto(String nome) {
        this.labirintoAtual = new Labirinto(nome);
        this.contadorDivisoes = 1;
        System.out.println("\n--- Editor de Mapas ---");
        System.out.println("Labirinto '" + nome + "' criado. Comece a adicionar divisões.");
    }

    /**
     * Adiciona uma nova divisão ao labirinto atual.
     * @param nome Nome da divisão.
     * @param tipo Tipo da divisão (ENTRADA, NORMAL, TESOURO, etc.).
     */
    public void adicionarDivisao(String nome, TipoDivisao tipo) {
        if (labirintoAtual == null) {
            System.err.println("Erro: Crie um labirinto primeiro.");
            return;
        }

        if (tipo == TipoDivisao.TESOURO && labirintoAtual.getTesouro() != null) {
            System.err.println("Erro: Já existe um Tesouro no mapa.");
            return;
        }

        Divisao novaDivisao = new Divisao(nome, tipo);

        labirintoAtual.addDivisao(novaDivisao);
        System.out.println("Divisão adicionada: " + nome + " (" + tipo + ")");
        contadorDivisoes++;
    }

    /**
     * Adiciona um corredor (ligação) entre duas divisões existentes.
     * @param nomeDivisaoA Nome da primeira divisão.
     * @param nomeDivisaoB Nome da segunda divisão.
     */
    public void adicionarCorredor(String nomeDivisaoA, String nomeDivisaoB) {
        Divisao d1 = labirintoAtual.getDivisaoPorNome(nomeDivisaoA);
        Divisao d2 = labirintoAtual.getDivisaoPorNome(nomeDivisaoB);

        if (d1 == null || d2 == null) {
            System.err.println("Erro: Uma ou ambas as divisões não existem.");
            return;
        }

        labirintoAtual.addCorredor(d1, d2);
        System.out.println("Corredor adicionado: " + nomeDivisaoA + " <--> " + nomeDivisaoB);
    }

    /**
     * Adiciona uma passagem desbloqueável a uma divisão Alavanca.
     * @param nomeAlavanca Nome da divisão ALAVANCA.
     * @param nomePassagem Nome da divisão a ser desbloqueada.
     */
    public void configurarAlavanca(String nomeAlavanca, String nomePassagem) {
        Divisao alavanca = labirintoAtual.getDivisaoPorNome(nomeAlavanca);
        Divisao passagem = labirintoAtual.getDivisaoPorNome(nomePassagem);

        if (alavanca == null || alavanca.getTipo() != TipoDivisao.ALAVANCA) {
            System.err.println("Erro: " + nomeAlavanca + " não é uma Alavanca válida.");
            return;
        }
        if (passagem == null) {
            System.err.println("Erro: A passagem " + nomePassagem + " não existe.");
            return;
        }

        alavanca.addPassagemDesbloqueada(nomePassagem);
        passagem.setBloqueada(true);

        System.out.println("Alavanca " + nomeAlavanca + " configurada para desbloquear " + nomePassagem);
    }

    /**
     * Remove uma divisão do labirinto ativo.
     * @param nome nome da divisão.
     */
    public void eliminarDivisao(String nome) {
        if (labirintoAtual == null) return;

        Divisao d = labirintoAtual.getDivisaoPorNome(nome);
        if (d == null) {
            System.err.println("Erro: Divisão '" + nome + "' não encontrada.");
            return;
        }

        labirintoAtual.removeDivisao(d);
        System.out.println("Divisão eliminada: " + nome);
    }

    /**
     * Remove um corredor entre duas divisões.
     * @param nome1 nome da primeira divisão.
     * @param nome2 nome da segunda divisão.
     */
    public void eliminarCorredor(String nome1, String nome2) {
        if (labirintoAtual == null) return;

        Divisao d1 = labirintoAtual.getDivisaoPorNome(nome1);
        Divisao d2 = labirintoAtual.getDivisaoPorNome(nome2);

        if (d1 == null || d2 == null) {
            System.err.println("Erro: Uma ou ambas as divisões não existem.");
            return;
        }

        labirintoAtual.removeCorredor(d1, d2);
        System.out.println("Corredor eliminado: " + nome1 + " <--> " + nome2);
    }

    /**
     * Salva o labirinto atual no disco.
     * @param nomeFicheiro Nome para o ficheiro JSON (ex: "mapa_novo.json")
     * @param pasta A pasta de destino (ex: "maps")
     */
    public void salvarLabirinto(String nomeFicheiro, String pasta) {
        if (labirintoAtual == null) {
            System.err.println("Erro: Nenhum labirinto ativo para salvar.");
            return;
        }

        if (!labirintoAtual.isValido()) {
            System.err.println(" Aviso: O labirinto não é válido (falta tesouro ou entradas suficientes).");
        }

        try {
            escritor.gravarLabirinto(labirintoAtual, nomeFicheiro, pasta);
        } catch (IOException e) {
            System.err.println("Falha ao salvar o labirinto: " + e.getMessage());
        }
    }

    public Labirinto getLabirintoAtual() {
        return labirintoAtual;
    }
}