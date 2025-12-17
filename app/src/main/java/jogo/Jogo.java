package jogo;

import estruturas.*;
import java.util.Random;
import modelo.*;

/**
 * Controlador principal do jogo "Labirinto da Glória".
 *
 * <p>Esta classe é responsável por:
 * <ul>
 * <li>Gerir os turnos dos jogadores (usando uma Queue)</li>
 * <li>Processar movimentos e eventos</li>
 * <li>Verificar condições de vitória</li>
 * <li>Manter histórico de ações</li>
 * <li>Gerir enigmas e alavancas</li>
 * </ul>
 *
 * <p>O jogo termina quando um jogador chega à divisão TESOURO.
 *
 * @author ED2025
 * @see Labirinto
 * @see Jogador
 */
public class Jogo {

    /** O labirinto onde decorre o jogo */
    private Labirinto labirinto;

    /** Lista de todos os jogadores */
    private ArrayUnorderedList<Jogador> jogadores;

    /** Lista de enigmas disponíveis */
    private ArrayUnorderedList<Enigma> enigmas;

    /** Fila de turnos (FIFO - First In First Out) */
    private LinkedQueue<Jogador> filaTurnos;

    /** Jogador que está a jogar no turno atual */
    private Jogador jogadorAtual;

    /** Indica se o jogo terminou */
    private boolean jogoTerminado;

    /** O jogador vencedor (null se o jogo ainda não terminou) */
    private Jogador vencedor;

    /** Número do turno atual */
    private int turnoAtual;

    /** Gerador de números aleatórios */
    private Random random;

    /** Histórico de todas as ações do jogo */
    private ArrayUnorderedList<String> historicoAcoes;

    /**
     * Cria um novo jogo com o labirinto especificado.
     *
     * @param labirinto o labirinto onde o jogo vai decorrer
     */
    public Jogo(Labirinto labirinto) {
        this.labirinto = labirinto;
        this.jogadores = new ArrayUnorderedList<>();
        this.enigmas = new ArrayUnorderedList<>();
        this.filaTurnos = new LinkedQueue<>();
        this.jogoTerminado = false;
        this.vencedor = null;
        this.turnoAtual = 0;
        this.random = new Random();
        this.historicoAcoes = new ArrayUnorderedList<>();
    }

    /**
     * Adiciona um jogador ao jogo.
     * O jogador é adicionado à lista e à fila de turnos.
     *
     * @param jogador o jogador a adicionar
     */
    public void addJogador(Jogador jogador) {
        jogadores.addToRear(jogador);
        filaTurnos.enqueue(jogador);
    }

    /**
     * Define a lista de enigmas disponíveis para o jogo.
     *
     * @param enigmas lista de enigmas
     */
    public void setEnigmas(ArrayUnorderedList<Enigma> enigmas) {
        this.enigmas = enigmas;
    }

    /**
     * Inicializa as posições dos jogadores nas entradas do labirinto.
     * Cada jogador é colocado numa entrada diferente.
     */
    public void inicializarPosicoes() {

        ArrayUnorderedList<Divisao> entradasDisponiveis = labirinto.getEntradas();

        if (entradasDisponiveis.isEmpty()) {
            System.err.println("ERRO: O labirinto não tem divisões de entrada definidas!");
            return;
        }

        for (Jogador jogador : jogadores) {

            if (entradasDisponiveis.isEmpty()) {
                registarAcao(jogador.getNome() + " não foi inicializado: Não há mais entradas disponíveis.");
                break;
            }

            try {
                Divisao pontoDeSaida = entradasDisponiveis.removeFirst();

                jogador.moverPara(pontoDeSaida);
                registarAcao(jogador.getNome() + " comecou em " + pontoDeSaida.getNome());

            } catch (EmptyCollectionException e) {
                registarAcao("Erro fatal ao inicializar jogador " + jogador.getNome() + ": Lista de entradas vazia inesperadamente.");
                break;
            }
        }
    }

    /**
     * Inicia o jogo.
     * Verifica se há jogadores e se o labirinto é válido,
     * inicializa as posições e mostra mensagem de início.
     */
    public void iniciar() {
        if (jogadores.isEmpty()) {
            System.out.println("Nao ha jogadores!");
            return;
        }

        if (!labirinto.isValido()) {
            System.out.println("Labirinto invalido!");
            return;
        }

        inicializarPosicoes();
        turnoAtual = 1;
        registarAcao("=== JOGO INICIADO ===");

        System.out.println("========================================");
        System.out.println("    LABIRINTO DA GLORIA - JOGO INICIADO");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Objetivo: Chegar a " + labirinto.getTesouro().getNome() + "!");
        System.out.println("Jogadores: " + jogadores.size());
        System.out.println();
    }

    /**
     * Avança para o próximo turno.
     * Remove o próximo jogador da fila, verifica se pode jogar
     * (não está bloqueado) e retorna-o.
     *
     * <p>Se o jogador estiver bloqueado, passa automaticamente o turno
     * e chama recursivamente para o próximo jogador.
     *
     * @return o jogador do turno atual, ou null se o jogo terminou
     */
    public Jogador proximoTurno() {
        if (jogoTerminado) return null;

        try {
            jogadorAtual = filaTurnos.dequeue();
        } catch (EmptyCollectionException e) {
            return null;
        }

        jogadorAtual.iniciarTurno();

        // Se o jogador não tem posição (não foi inicializado), passa o turno
        if (jogadorAtual.getPosicaoAtual() == null) {
            registarAcao(jogadorAtual.getNome() + " nao tem posicao inicial. Passa o turno.");
            filaTurnos.enqueue(jogadorAtual);
            return proximoTurno();
        }

        if (!jogadorAtual.podeJogar()) {
            registarAcao(jogadorAtual.getNome() + " esta bloqueado. Passa o turno.");
            filaTurnos.enqueue(jogadorAtual);
            return proximoTurno();
        }

        turnoAtual++;
        return jogadorAtual;
    }

    /**
     * Retorna a lista de divisões para onde o jogador atual pode mover.
     * Apenas divisões vizinhas não bloqueadas são incluídas.
     *
     * @return lista de divisões possíveis
     */
    public ArrayUnorderedList<Divisao> getMovimentosPossiveis() {
        ArrayUnorderedList<Divisao> possiveis = new ArrayUnorderedList<>();
        ArrayUnorderedList<Divisao> vizinhos = labirinto.getVizinhos(jogadorAtual.getPosicaoAtual());

        for (Divisao d : vizinhos) {
            if (!d.isBloqueada()) {
                possiveis.addToRear(d);
            }
        }
        return possiveis;
    }

    /**
     * Move o jogador atual para a divisão de destino.
     *
     * <p>Se o destino for o TESOURO, o jogo termina e o jogador vence.
     * Caso contrário, o jogador volta para a fila de turnos.
     *
     * @param destino a divisão para onde mover
     * @return true se o movimento foi bem-sucedido, false se a divisão estava bloqueada
     */
    public boolean moverJogador(Divisao destino) {
        if (destino.isBloqueada()) {
            registarAcao(jogadorAtual.getNome() + " tentou entrar em " + destino.getNome() + " mas esta bloqueada!");
            return false;
        }

        jogadorAtual.moverPara(destino);
        registarAcao(jogadorAtual.getNome() + " moveu para " + destino.getNome());

        if (destino.getTipo() == TipoDivisao.TESOURO) {
            jogoTerminado = true;
            vencedor = jogadorAtual;
            jogadorAtual.setVencedor(true);
            registarAcao(jogadorAtual.getNome() + " ENCONTROU O TESOURO!");
            return true;
        }

        filaTurnos.enqueue(jogadorAtual);
        return true;
    }

    /**
     * Gera e processa um evento aleatório.
     *
     * <p>Eventos possíveis:
     * <ul>
     * <li>JOGADA_EXTRA - Adiciona jogadas extra ao jogador</li>
     * <li>BLOQUEADO - Bloqueia o jogador por alguns turnos</li>
     * <li>RECUAR - Volta para a divisão anterior</li>
     * <li>TROCAR_POSICAO - Permite trocar com outro jogador</li>
     * <li>TROCAR_TODOS - Todos os jogadores trocam de posição aleatoriamente</li>
     * </ul>
     *
     * @return o evento gerado
     */
    public Evento processarEvento() {
        Evento evento = Evento.gerarEventoAleatorio();

        switch (evento.getTipo()) {
            case JOGADA_EXTRA:
                jogadorAtual.adicionarJogadasExtra(evento.getValor());
                registarAcao(jogadorAtual.getNome() + " ganhou jogada extra!");
                break;
            case BLOQUEADO:
                jogadorAtual.bloquear(evento.getValor());
                registarAcao(jogadorAtual.getNome() + " ficou bloqueado " + evento.getValor() + " turnos!");
                break;
            case RECUAR:
                if (jogadorAtual.getHistorico().size() > 0) {
                    Divisao anterior = jogadorAtual.getHistorico().last();
                    jogadorAtual.setPosicaoAtual(anterior);
                    registarAcao(jogadorAtual.getNome() + " recuou para " + anterior.getNome());
                }
                break;
            case TROCAR_POSICAO:
                registarAcao(jogadorAtual.getNome() + " pode trocar de posicao!");
                break;
            case TROCAR_TODOS:
                trocarTodosDePosicao();
                registarAcao("Todos os jogadores trocaram de posicao!");
                break;
            case NENHUM:
            default:
                break;
        }
        return evento;
    }

    /**
     * Troca as posições de dois jogadores.
     *
     * @param j1 primeiro jogador
     * @param j2 segundo jogador
     */
    public void trocarPosicoes(Jogador j1, Jogador j2) {
        Divisao pos1 = j1.getPosicaoAtual();
        Divisao pos2 = j2.getPosicaoAtual();
        j1.setPosicaoAtual(pos2);
        j2.setPosicaoAtual(pos1);
        registarAcao(j1.getNome() + " trocou de posicao com " + j2.getNome());
    }

    /**
     * Troca as posições de todos os jogadores aleatoriamente.
     * Usa o algoritmo Fisher-Yates para embaralhar as posições.
     */
    private void trocarTodosDePosicao() {
        if (jogadores.size() < 2) return;

        ArrayUnorderedList<Divisao> posicoes = new ArrayUnorderedList<>();
        for (Jogador j : jogadores) {
            if (j.getPosicaoAtual() != null) {
                posicoes.addToRear(j.getPosicaoAtual());
            }
        }

        // Se não há posições suficientes para trocar, não faz nada
        if (posicoes.size() < 2) return;

        int n = posicoes.size();
        Divisao[] posArray = new Divisao[n];
        int idx = 0;
        for (Divisao d : posicoes) {
            posArray[idx++] = d;
        }

        // Fisher-Yates shuffle
        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Divisao temp = posArray[i];
            posArray[i] = posArray[j];
            posArray[j] = temp;
        }

        // Atribui as posições embaralhadas apenas aos jogadores que têm posição
        idx = 0;
        for (Jogador j : jogadores) {
            if (j.getPosicaoAtual() != null) {
                j.setPosicaoAtual(posArray[idx++]);
            }
        }
    }

    /**
     * Retorna a lista de todos os jogadores exceto o jogador atual.
     * Apenas inclui jogadores que têm uma posição válida no labirinto.
     *
     * @return lista de outros jogadores com posição válida
     */
    public ArrayUnorderedList<Jogador> getOutrosJogadores() {
        ArrayUnorderedList<Jogador> outros = new ArrayUnorderedList<>();
        for (Jogador j : jogadores) {
            if (!j.equals(jogadorAtual) && j.getPosicaoAtual() != null) {
                outros.addToRear(j);
            }
        }
        return outros;
    }

    /**
     * Processa a ativação de uma alavanca.
     * Se ativada, desbloqueia as passagens associadas.
     *
     * @param divisao a divisão com a alavanca
     * @param ativar true para ativar a alavanca
     * @return true se a alavanca foi ativada com sucesso
     */
    public boolean processarAlavanca(Divisao divisao, boolean ativar) {
        if (divisao.getTipo() != TipoDivisao.ALAVANCA) return false;

        if (ativar && !divisao.isAlavancaAtivada()) {
            labirinto.desbloquearPassagens(divisao);
            jogadorAtual.incrementarAlavancasAtivadas();
            registarAcao(jogadorAtual.getNome() + " ativou a alavanca em " + divisao.getNome());
            return true;
        }
        return false;
    }

    /**
     * Retorna um enigma aleatório que ainda não foi usado.
     * Se todos os enigmas já foram usados, reinicia a lista.
     *
     * @return um enigma aleatório
     */
    public Enigma getEnigmaAleatorio() {
        ArrayUnorderedList<Enigma> naoUsados = new ArrayUnorderedList<>();
        for (Enigma e : enigmas) {
            if (!e.isUsado()) {
                naoUsados.addToRear(e);
            }
        }

        if (naoUsados.isEmpty()) {
            for (Enigma e : enigmas) {
                e.setUsado(false);
                naoUsados.addToRear(e);
            }
        }

        int indice = random.nextInt(naoUsados.size());
        int i = 0;
        for (Enigma e : naoUsados) {
            if (i == indice) {
                e.setUsado(true);
                return e;
            }
            i++;
        }

        return null;
    }

    /**
     * Processa a resposta a um enigma.
     * Se correto, incrementa o contador de enigmas resolvidos do jogador.
     *
     * @param enigma o enigma a responder
     * @param resposta o índice da resposta escolhida (0-based)
     * @return true se a resposta estiver correta
     */
    public boolean responderEnigma(Enigma enigma, int resposta) {
        boolean correto = enigma.verificarResposta(resposta);

        if (correto) {
            jogadorAtual.incrementarEnigmasResolvidos();
            registarAcao(jogadorAtual.getNome() + " acertou o enigma!");
        } else {
            registarAcao(jogadorAtual.getNome() + " errou o enigma.");
        }
        return correto;
    }

    /**
     * Regista uma ação no histórico do jogo.
     * @param acao a descrição da ação
     */
    private void registarAcao(String acao) {
        historicoAcoes.addToRear("[T" + turnoAtual + "] " + acao);
    }

    public Labirinto getLabirinto() { return labirinto; }

    public ArrayUnorderedList<Jogador> getJogadores() { return jogadores; }

    public Jogador getJogadorAtual() { return jogadorAtual; }

    public boolean isJogoTerminado() { return jogoTerminado; }

    public Jogador getVencedor() { return vencedor; }

    public int getTurnoAtual() { return turnoAtual; }

    public ArrayUnorderedList<String> getHistoricoAcoes() { return historicoAcoes; }

    /**
     * Mostra o estado atual do jogo na consola.
     * Exibe o turno e a posição de todos os jogadores.
     */
    public void mostrarEstado() {
        System.out.println("\n----------------------------------------");
        System.out.println("  TURNO " + turnoAtual);
        System.out.println("----------------------------------------");

        for (Jogador j : jogadores) {
            System.out.println("  " + j);
        }
        System.out.println("----------------------------------------");
    }
}