package jogo;

import estruturas.*;
import java.util.Iterator;
import java.util.Random;
import modelo.*;

/**
 * Modo de jogo para bots (jogadores automáticos).
 *
 * <p>Os bots podem usar duas estratégias:
 * <ul>
 * <li><b>ALEATORIO</b> - Escolhe movimentos aleatoriamente</li>
 * <li><b>INTELIGENTE</b> - Usa BFS para encontrar o caminho mais curto
 *     para o tesouro e escolhe a divisão que minimiza a distância</li>
 * </ul>
 *
 * <p>A estratégia inteligente:
 * <ul>
 * <li>Calcula o caminho mais curto de cada opção até ao tesouro</li>
 * <li>Escolhe a opção com menor distância</li>
 * <li>Ao trocar de posição, escolhe o jogador mais próximo do tesouro</li>
 * </ul>
 *
 * @author ED2025
 * @see ModoJogo
 * @see ModoManual
 */
public class ModoAutomatico implements ModoJogo {

    /**
     * Estratégias disponíveis para os bots.
     */
    public enum Estrategia {
        /** Escolhe movimentos aleatoriamente */
        ALEATORIO,
        /** Usa BFS para escolher o caminho mais curto para o tesouro */
        INTELIGENTE
    }

    /** Gerador de números aleatórios */
    private Random random;

    /** Estratégia usada pelo bot */
    private Estrategia estrategia;

    /**
     * Cria um bot com estratégia aleatória.
     */
    public ModoAutomatico() {
        this(Estrategia.ALEATORIO);
    }

    /**
     * Cria um bot com a estratégia especificada.
     *
     * @param estrategia a estratégia a usar (ALEATORIO ou INTELIGENTE)
     */
    public ModoAutomatico(Estrategia estrategia) {
        this.random = new Random();
        this.estrategia = estrategia;
    }

    /**
     * Escolhe para onde o bot deve mover.
     * Usa a estratégia definida (aleatória ou inteligente).
     *
     * @param jogo o estado atual do jogo
     * @param jogador o bot que vai mover
     * @param opcoes as divisões disponíveis
     * @return a divisão escolhida
     */
    @Override
    public Divisao escolherMovimento(Jogo jogo, Jogador jogador, ArrayUnorderedList<Divisao> opcoes) {
        if (opcoes.isEmpty()) return null;

        System.out.println("[BOT] " + jogador.getNome() + " esta a pensar...");

        try { Thread.sleep(500); } catch (InterruptedException e) {}

        Divisao escolha;
        if (estrategia == Estrategia.INTELIGENTE) {
            escolha = escolherInteligente(jogo, jogador, opcoes);
        } else {
            escolha = escolherAleatorio(opcoes);
        }

        System.out.println("[BOT] " + jogador.getNome() + " escolheu: " + escolha.getNome());
        return escolha;
    }

    /**
     * Escolhe uma divisão aleatoriamente.
     *
     * @param opcoes as divisões disponíveis
     * @return uma divisão aleatória
     */
    private Divisao escolherAleatorio(ArrayUnorderedList<Divisao> opcoes) {
        int indice = random.nextInt(opcoes.size());
        int i = 0;
        for (Divisao d : opcoes) {
            if (i == indice) return d;
            i++;
        }
        return null;
    }

    /**
     * Escolhe a divisão que minimiza a distância até ao tesouro.
     *
     * <p>Algoritmo:
     * <ol>
     * <li>Se o tesouro está nas opções, escolhe-o imediatamente</li>
     * <li>Caso contrário, calcula o caminho mais curto (BFS) de cada opção até ao tesouro</li>
     * <li>Escolhe a opção com menor distância</li>
     * <li>Se nenhum caminho existir, escolhe aleatoriamente</li>
     * </ol>
     *
     * @param jogo o estado atual do jogo
     * @param jogador o bot
     * @param opcoes as divisões disponíveis
     * @return a divisão que minimiza a distância ao tesouro
     */
    private Divisao escolherInteligente(Jogo jogo, Jogador jogador, ArrayUnorderedList<Divisao> opcoes) {
        Labirinto lab = jogo.getLabirinto();
        Divisao tesouro = lab.getTesouro();

        // Se o tesouro está nas opções, vai direto
        for (Divisao d : opcoes) {
            if (d.equals(tesouro)) {
                return d;
            }
        }

        // Encontra a opção com menor distância ao tesouro
        Divisao melhor = null;
        int menorDistancia = Integer.MAX_VALUE;

        for (Divisao opcao : opcoes) {
            Iterator<Divisao> caminho = lab.getCaminhoMaisCurto(opcao, tesouro);
            int distancia = 0;
            while (caminho.hasNext()) {
                caminho.next();
                distancia++;
            }

            if (distancia > 0 && distancia < menorDistancia) {
                menorDistancia = distancia;
                melhor = opcao;
            }
        }

        return melhor != null ? melhor : escolherAleatorio(opcoes);
    }

    /**
     * Decide se ativa uma alavanca.
     * Os bots sempre ativam alavancas (podem desbloquear passagens úteis).
     *
     * @param jogo o estado atual do jogo
     * @param jogador o bot
     * @param alavanca a divisão com a alavanca
     * @return sempre true
     */
    @Override
    public boolean decidirAlavanca(Jogo jogo, Jogador jogador, Divisao alavanca) {
        System.out.println("[BOT] " + jogador.getNome() + " ativou a alavanca!");
        return true;
    }

    /**
     * Responde a um enigma aleatoriamente.
     * Os bots não "sabem" as respostas, escolhem aleatoriamente.
     *
     * @param jogo o estado atual do jogo
     * @param jogador o bot
     * @param enigma o enigma a responder
     * @return o índice da resposta escolhida (0-based)
     */
    @Override
    public int responderEnigma(Jogo jogo, Jogador jogador, Enigma enigma) {
        System.out.println("[BOT] " + jogador.getNome() + " esta a responder ao enigma...");

        try { Thread.sleep(800); } catch (InterruptedException e) {}

        int resposta = random.nextInt(enigma.getNumOpcoes());
        System.out.println("[BOT] " + jogador.getNome() + " respondeu: " + (resposta + 1));
        return resposta;
    }

    /**
     * Escolhe com qual jogador trocar de posição.
     *
     * <p>Se a estratégia for INTELIGENTE:
     * <ul>
     * <li>Calcula a distância de cada jogador até ao tesouro</li>
     * <li>Escolhe o jogador mais próximo do tesouro (para roubar a posição)</li>
     * </ul>
     *
     * <p>Se a estratégia for ALEATORIO ou não houver caminho:
     * <ul>
     * <li>Escolhe um jogador aleatoriamente</li>
     * </ul>
     *
     * @param jogo o estado atual do jogo
     * @param jogadorAtual o bot que faz a escolha
     * @param outrosJogadores lista de outros jogadores
     * @return o jogador escolhido
     */
    @Override
    public Jogador escolherJogadorParaTrocar(Jogo jogo, Jogador jogadorAtual, ArrayUnorderedList<Jogador> outrosJogadores) {
        if (outrosJogadores.isEmpty()) return null;

        if (estrategia == Estrategia.INTELIGENTE) {
            Labirinto lab = jogo.getLabirinto();
            Jogador melhor = null;
            int menorDistancia = Integer.MAX_VALUE;

            // Encontra o jogador mais próximo do tesouro
            for (Jogador j : outrosJogadores) {
                Iterator<Divisao> caminho = lab.getCaminhoParaTesouro(j.getPosicaoAtual());
                int distancia = 0;
                while (caminho.hasNext()) {
                    caminho.next();
                    distancia++;
                }
                if (distancia > 0 && distancia < menorDistancia) {
                    menorDistancia = distancia;
                    melhor = j;
                }
            }

            if (melhor != null) {
                System.out.println("[BOT] " + jogadorAtual.getNome() + " troca com " + melhor.getNome());
                return melhor;
            }
        }

        // Escolha aleatória
        int indice = random.nextInt(outrosJogadores.size());
        int i = 0;
        for (Jogador j : outrosJogadores) {
            if (i == indice) {
                System.out.println("[BOT] " + jogadorAtual.getNome() + " troca com " + j.getNome());
                return j;
            }
            i++;
        }
        return null;
    }
}

