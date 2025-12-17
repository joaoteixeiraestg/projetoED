package jogo;

import estruturas.*;
import java.util.Scanner;
import modelo.*;

/**
 * Modo de jogo para jogadores humanos.
 *
 * <p>Neste modo, todas as decisões são feitas pelo utilizador através
 * da consola (System.in). O jogador escolhe:
 * <ul>
 * <li>Para onde mover</li>
 * <li>Se ativa alavancas</li>
 * <li>Respostas a enigmas</li>
 * <li>Com quem trocar de posição</li>
 * </ul>
 *
 * @author ED2025
 * @see ModoJogo
 * @see ModoAutomatico
 */
public class ModoManual implements ModoJogo {

    /** Scanner para ler input do utilizador */
    private Scanner scanner;

    /**
     * Cria um modo manual com um novo Scanner para System.in.
     */
    public ModoManual() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Cria um modo manual com um Scanner específico.
     * Útil para testes.
     *
     * @param scanner o scanner a usar
     */
    public ModoManual(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Pede ao utilizador para escolher para onde mover.
     * Mostra a lista de divisões possíveis e lê a escolha.
     *
     * @param jogo o estado atual do jogo
     * @param jogador o jogador que vai mover
     * @param opcoes as divisões disponíveis
     * @return a divisão escolhida
     */
    @Override
    public Divisao escolherMovimento(Jogo jogo, Jogador jogador, ArrayUnorderedList<Divisao> opcoes) {
        System.out.println("\n" + jogador.getNome() + ", escolhe para onde mover:");
        System.out.println("   Posicao atual: " + jogador.getPosicaoAtual().getNome());
        System.out.println();

        int i = 1;
        for (Divisao d : opcoes) {
            System.out.println("   " + i + ") " + d);
            i++;
        }

        System.out.print("\n   Opcao: ");
        int escolha = lerInteiro(1, opcoes.size()) - 1;

        i = 0;
        for (Divisao d : opcoes) {
            if (i == escolha) return d;
            i++;
        }
        return null;
    }

    /**
     * Pergunta ao utilizador se quer ativar uma alavanca.
     *
     * @param jogo o estado atual do jogo
     * @param jogador o jogador
     * @param alavanca a divisão com a alavanca
     * @return true se o utilizador escolher ativar
     */
    @Override
    public boolean decidirAlavanca(Jogo jogo, Jogador jogador, Divisao alavanca) {
        System.out.println("\nEncontraste uma alavanca em " + alavanca.getNome() + "!");
        System.out.println("   Esta alavanca pode desbloquear passagens.");
        System.out.print("   Queres ativar? (S/N): ");

        String resposta = scanner.nextLine().trim().toUpperCase();
        return resposta.equals("S") || resposta.equals("SIM");
    }

    /**
     * Mostra um enigma ao utilizador e lê a resposta.
     *
     * @param jogo o estado atual do jogo
     * @param jogador o jogador
     * @param enigma o enigma a responder
     * @return o índice da resposta escolhida (0-based)
     */
    @Override
    public int responderEnigma(Jogo jogo, Jogador jogador, Enigma enigma) {
        System.out.println("\nENIGMA para " + jogador.getNome() + "!");
        System.out.println(enigma);
        System.out.print("\n   A tua resposta (1-" + enigma.getNumOpcoes() + "): ");

        return lerInteiro(1, enigma.getNumOpcoes()) - 1;
    }

    /**
     * Pede ao utilizador para escolher com qual jogador trocar de posição.
     *
     * @param jogo o estado atual do jogo
     * @param jogadorAtual o jogador que faz a escolha
     * @param outrosJogadores lista de outros jogadores
     * @return o jogador escolhido
     */
    @Override
    public Jogador escolherJogadorParaTrocar(Jogo jogo, Jogador jogadorAtual, ArrayUnorderedList<Jogador> outrosJogadores) {
        System.out.println("\nPodes trocar de posicao com outro jogador!");
        System.out.println("   Escolhe com quem trocar:");

        int i = 1;
        for (Jogador j : outrosJogadores) {
            String posicao = (j.getPosicaoAtual() != null) ? j.getPosicaoAtual().getNome() : "Sem posicao";
            System.out.println("   " + i + ") " + j.getNome() + " @ " + posicao);
            i++;
        }

        System.out.print("\n   Opcao: ");
        int escolha = lerInteiro(1, outrosJogadores.size()) - 1;

        i = 0;
        for (Jogador j : outrosJogadores) {
            if (i == escolha) return j;
            i++;
        }
        return null;
    }

    /**
     * Lê um número inteiro do utilizador dentro de um intervalo.
     * Continua a pedir até receber um valor válido.
     *
     * @param min valor mínimo aceite
     * @param max valor máximo aceite
     * @return o número lido
     */
    private int lerInteiro(int min, int max) {
        while (true) {
            try {
                String linha = scanner.nextLine().trim();
                int valor = Integer.parseInt(linha);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.print("   Valor invalido (" + min + "-" + max + "): ");
            } catch (NumberFormatException e) {
                System.out.print("   Numero invalido: ");
            }
        }
    }
}

