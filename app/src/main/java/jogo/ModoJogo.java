package jogo;

import modelo.*;
import estruturas.*;

/**
 * ModoJogo define a interface para os diferentes modos de jogo.
 *
 * Modos disponíveis:
 *   - Manual: jogadores humanos fazem as escolhas
 *   - Automático: bots fazem as escolhas (aleatório ou com estratégia)
 *
 * @author ED
 */
public interface ModoJogo {

    /**
     * Escolhe para qual divisão o jogador deve mover.
     *
     * @param jogo o estado atual do jogo
     * @param jogador o jogador que vai mover
     * @param opcoes as divisões disponíveis
     * @return a divisão escolhida
     */
    Divisao escolherMovimento(Jogo jogo, Jogador jogador, ArrayUnorderedList<Divisao> opcoes);

    /**
     * Decide se deve ativar uma alavanca.
     *
     * @param jogo o estado atual do jogo
     * @param jogador o jogador
     * @param alavanca a divisão com a alavanca
     * @return true para ativar
     */
    boolean decidirAlavanca(Jogo jogo, Jogador jogador, Divisao alavanca);

    /**
     * Responde a um enigma.
     *
     * @param jogo o estado atual do jogo
     * @param jogador o jogador
     * @param enigma o enigma a responder
     * @return o índice da resposta escolhida (0-based)
     */
    int responderEnigma(Jogo jogo, Jogador jogador, Enigma enigma);

    /**
     * Escolhe um jogador para trocar de posição (evento TROCAR_POSICAO).
     *
     * @param jogo o estado atual do jogo
     * @param jogadorAtual o jogador que faz a escolha
     * @param outrosJogadores lista de outros jogadores
     * @return o jogador escolhido
     */
    Jogador escolherJogadorParaTrocar(Jogo jogo, Jogador jogadorAtual, ArrayUnorderedList<Jogador> outrosJogadores);
}

