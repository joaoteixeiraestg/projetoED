package main;

import estruturas.*;
import io.*;
import java.io.File;
import java.util.InputMismatchException;
import java.util.Scanner;
import jogo.*;
import modelo.*;


/**
 * Classe principal do jogo Labirinto da Gloria
 *
 */
public class LabirintoDaGloria {

    private static final String PASTA_RECURSOS = "";
    private static Scanner scanner = new Scanner(System.in);
    private static LeitorJSON leitorJSON = new LeitorJSON();

    private static GestorDeMapas gestorMapas = new GestorDeMapas();

    public static void main(String[] args) {
        mostrarBanner();
        menuPrincipal();
    }

    private static void mostrarBanner() {
        System.out.println();
        System.out.println("=======================");
        System.out.println("  Labirinto Da Gloria  ");
        System.out.println("         ED2025       ");
        System.out.println("=======================");
        System.out.println();
    }

    private static void menuPrincipal() {
        while (true) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("  1) Iniciar um novo jogo em modo manual");
            System.out.println("  2) Iniciar um novo jogo em modo automático");
            System.out.println("  3) Ver Mapas");
            System.out.println("  4) Ver Enigmas");
            System.out.println("  5) Gestor/Editor de Mapas");
            System.out.println("  6) Sair");
            System.out.print("\n  Escolha: ");

            int opcao = lerInteiro(1, 6);

            switch (opcao) {
                case 1: novoJogo(false); break;
                case 2: novoJogo(true); break;
                case 3: verMapa(); break;
                case 4: verEnigmas(); break;
                case 5: gestorDeMapas(); break;
                case 6:
                    System.out.println("\nAté breve!!!");
                    return;
            }
        }
    }

    private static void novoJogo(boolean automatico) {
        try {
            String caminhoMapa = escolherMapa();
            if (caminhoMapa == null) return;

            Labirinto lab = leitorJSON.lerLabirinto(caminhoMapa);

            ArrayUnorderedList<Enigma> enigmas = leitorJSON.lerEnigmas(PASTA_RECURSOS + "enigmas/enigmas.json");

            Jogo jogo = new Jogo(lab);
            jogo.setEnigmas(enigmas);

            if (automatico) {
                configurarJogadoresAutomaticos(jogo);
            } else {
                configurarJogadoresManuais(jogo);
            }

            jogo.iniciar();

            ModoJogo modo = automatico ? new ModoAutomatico(ModoAutomatico.Estrategia.INTELIGENTE) : new ModoManual(scanner);

            while (!jogo.isJogoTerminado()) {
                jogo.mostrarEstado();

                Jogador jogadorAtual = jogo.proximoTurno();
                if (jogadorAtual == null) break;

                ArrayUnorderedList<Divisao> movimentos = jogo.getMovimentosPossiveis();

                if (movimentos.isEmpty()) {
                    System.out.println(jogadorAtual.getNome() + " nao tem movimentos possiveis!");
                    continue;
                }

                Divisao destino = modo.escolherMovimento(jogo, jogadorAtual, movimentos);
                jogo.moverJogador(destino);

                processarDivisao(jogo, jogadorAtual, destino, modo);

                Evento evento = jogo.processarEvento();
                if (evento.getTipo() != TipoEvento.NENHUM) {
                    System.out.println("\n>> " + evento.getMensagem());

                    if (evento.getTipo() == TipoEvento.TROCAR_POSICAO) {
                        ArrayUnorderedList<Jogador> outros = jogo.getOutrosJogadores();
                        if (!outros.isEmpty()) {
                            Jogador alvo = modo.escolherJogadorParaTrocar(jogo, jogadorAtual, outros);
                            if (alvo != null) {
                                jogo.trocarPosicoes(jogadorAtual, alvo);
                            }
                        }
                    }
                }

                if (automatico) {
                    try { Thread.sleep(1000); } catch (InterruptedException e) {}
                }
            }

            mostrarResultado(jogo);
            guardarRelatorio(jogo);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void guardarRelatorio(Jogo jogo) {
        System.out.print("\n  Deseja guardar o relatorio do jogo? (S/N): ");
        String resposta = scanner.nextLine().trim().toUpperCase();

        if (resposta.equals("S") || resposta.equals("SIM")) {
            try {
                EscritorJSON escritor = new EscritorJSON();
                String caminho = escritor.gerarRelatorioAutomatico(jogo, "relatorios");
                System.out.println("Relatorio guardado em: " + caminho);
            } catch (Exception e) {
                System.out.println("Erro ao guardar relatorio: " + e.getMessage());
            }
        }
    }

    private static void processarDivisao(Jogo jogo, Jogador jogador, Divisao divisao, ModoJogo modo) {
        switch (divisao.getTipo()) {
            case ALAVANCA:
                if (!divisao.isAlavancaAtivada()) {
                    boolean ativar = modo.decidirAlavanca(jogo, jogador, divisao);
                    jogo.processarAlavanca(divisao, ativar);
                }
                break;
            case ENIGMA:
                Enigma enigma = jogo.getEnigmaAleatorio();
                if (enigma != null) {
                    int resposta = modo.responderEnigma(jogo, jogador, enigma);
                    boolean acertou = jogo.responderEnigma(enigma, resposta);
                    System.out.println(acertou ? "Correto!" : "Errado!");
                }
                break;
            default:
                break;
        }
    }

    private static void configurarJogadoresManuais(Jogo jogo) {
        System.out.print("\n  Quantos jogadores? (2-4): ");
        int numJogadores = lerInteiro(2, 4);

        for (int i = 1; i <= numJogadores; i++) {
            System.out.print("  Nome do Jogador " + i + ": ");
            String nome = scanner.nextLine().trim();
            if (nome.isEmpty()) nome = "Jogador " + i;
            jogo.addJogador(new Jogador(i, nome, false));
        }
    }

    private static void configurarJogadoresAutomaticos(Jogo jogo) {
        System.out.print("\n  Quantos bots? (2-4): ");
        int numBots = lerInteiro(2, 4);

        String[] nomes = {"BotCyber", "BotVector", "BotOmega", "BotCyclen"};
        for (int i = 0; i < numBots; i++) {
            jogo.addJogador(new Jogador(i + 1, nomes[i], true));
        }
    }

    private static void mostrarResultado(Jogo jogo) {
        System.out.println("\n========================================");
        System.out.println("           FIM DO JOGO");
        System.out.println("========================================");

        Jogador vencedor = jogo.getVencedor();
        if (vencedor != null) {
            System.out.println("  VENCEDOR: " + vencedor.getNome());
            System.out.println("  Turnos: " + jogo.getTurnoAtual());
            System.out.println("  Enigmas resolvidos: " + vencedor.getEnigmasResolvidos());
            System.out.println("  Alavancas ativadas: " + vencedor.getAlavancasAtivadas());
        }

        System.out.println("\n  HISTORICO:");
        int count = 0;
        for (String acao : jogo.getHistoricoAcoes()) {
            if (count < 10) {
                System.out.println("    " + acao);
            }
            count++;
        }
        if (count > 10) {
            System.out.println("    ... e mais " + (count - 10) + " acoes");
        }
        System.out.println("========================================");
    }

    private static void verEnigmas() {
        try {
            ArrayUnorderedList<Enigma> enigmas = leitorJSON.lerEnigmas(PASTA_RECURSOS + "enigmas/enigmas.json");
            System.out.println("\n--- ENIGMAS DISPONIVEIS ---\n");
            for (Enigma e : enigmas) {
                System.out.println(e);
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("Erro ao ler enigmas: " + e.getMessage());
        }
    }

    /**
     * Procura todos os ficheiros JSON de mapas nos locais esperados.
     *
     * @return ArrayUnorderedList<String> com os caminhos que o LeitorJSON consegue usar.
     */
    private static ArrayUnorderedList<String> getMapFiles() {
        ArrayUnorderedList<String> mapPaths = new ArrayUnorderedList<>();

        String[] dirsToScan = {
                "mapas",
                "app" + File.separator + "src" + File.separator + "main" + File.separator + "resources" + File.separator + "mapas"
        };

        for (String dirPath : dirsToScan) {
            File mapsDir = new File(dirPath);

            if (mapsDir.exists() && mapsDir.isDirectory()) {
                File[] files = mapsDir.listFiles();

                if (files != null) {
                    for (File file : files) {
                        String fileName = file.getName();

                        if (file.isFile() && fileName.toLowerCase().endsWith(".json")) {

                            String pathForLeitor;

                            if (dirPath.contains("resources")) {
                                pathForLeitor = "mapas" + File.separator + fileName;
                            } else {
                                pathForLeitor = dirPath + File.separator + fileName;
                            }

                            boolean isDuplicate = false;
                            java.util.Iterator<String> it = mapPaths.iterator();
                            while (it.hasNext()) {
                                if (it.next().equals(pathForLeitor)) {
                                    isDuplicate = true;
                                    break;
                                }
                            }

                            if (!isDuplicate) {
                                mapPaths.addToRear(pathForLeitor);
                            }
                        }
                    }
                }
            }
        }

        return mapPaths;
    }

    private static String escolherMapa() {
        ArrayUnorderedList<String> mapasDisponiveis = getMapFiles();
        int numMapas = mapasDisponiveis.size();

        System.out.println("\n=== ESCOLHER MAPA ===");

        if (numMapas == 0) {
            System.out.println("  Nenhum mapa disponível na pasta 'mapas'.");
            System.out.println("  1) Voltar");
            System.out.print("\n  Escolha: ");
            lerInteiro(1, 1);
            return null;
        }

        String[] caminhos = new String[numMapas];
        int i = 0;

        java.util.Iterator<String> it = mapasDisponiveis.iterator();

        while (it.hasNext()) {
            String caminho = it.next();
            String nomeFicheiro = new File(caminho).getName();
            String nomeMapa = nomeFicheiro.replace(".json", "");

            System.out.println("  " + (i + 1) + ") " + nomeMapa);
            caminhos[i] = caminho;
            i++;
        }

        int maxOpcao = numMapas + 1;
        System.out.println("  " + maxOpcao + ") Voltar");
        System.out.print("\n  Escolha: ");

        int opcao = lerInteiro(1, maxOpcao);

        if (opcao == maxOpcao) {
            return null;
        }

        return caminhos[opcao - 1];
    }


    private static void verMapa() {
        System.out.println("\n--- MAPAS DISPONIVEIS ---\n");

        ArrayUnorderedList<String> mapas = getMapFiles();
        if (mapas.isEmpty()) {
            System.out.println("Nenhum mapa encontrado na pasta 'mapas'.");
            return;
        }

        java.util.Iterator<String> it = mapas.iterator();

        while (it.hasNext()) {
            String mapa = it.next();
            try {
                Labirinto lab = leitorJSON.lerLabirinto(mapa);
                System.out.println(lab);
                System.out.println();
            } catch (Exception e) {
                System.out.println("Erro ao ler " + mapa + ": " + e.getMessage());
            }
        }
    }


    private static void gestorDeMapas() {
        System.out.println("\n=== GESTOR DE MAPAS ===");

        while (true) {
            Labirinto lab = gestorMapas.getLabirintoAtual();

            if (lab != null) {
                System.out.println("\n [MAPA ATIVO: " + lab.getNome() + "]");
            } else {
                System.out.println("\nNenhum labirinto em edição. Escolha a opção 1 ou 2.");
            }

            System.out.println("\n--- OPÇÕES DE EDIÇÃO ---");

            int maxOpcao = 3;

            if (lab != null) {
                System.out.println("  1) Adicionar Divisão");
                System.out.println("  2) Adicionar Corredor (Ligação)");
                System.out.println("  3) Configurar Alavanca/Passagem");
                System.out.println("  4) Eliminar Divisão");
                System.out.println("  5) Eliminar Corredor");
                System.out.println("  6) Salvar Mapa");
                System.out.println("  7) Fechar Edição e Voltar ao Menu Principal");
                maxOpcao = 7;
            } else {
                System.out.println("  1) Criar Novo Mapa");
                System.out.println("  2) Carregar Mapa para Edição");
                System.out.println("  3) Voltar ao Menu Principal");
                maxOpcao = 3;
            }

            System.out.print("\n  Escolha: ");

            int opcao = lerInteiro(1, maxOpcao);

            if (lab != null) {
                switch (opcao) {
                    case 1: menuAdicionarDivisao(); break;
                    case 2: menuAdicionarCorredor(); break;
                    case 3: menuConfigurarAlavanca(); break;
                    case 4: menuEliminarDivisao(); break;
                    case 5: menuEliminarCorredor(); break;
                    case 6: menuSalvarMapa(); break;
                    case 7:
                        gestorMapas.setLabirintoAtual(null);
                        return;
                }
            } else {
                switch (opcao) {
                    case 1: criarNovoMapa(); break;
                    case 2: menuCarregarMapa(); break;
                    case 3: return;
                }
            }
        }
    }

    private static void menuCarregarMapa() {
        System.out.println("\n=== CARREGAR MAPA PARA EDIÇÃO ===");

        String caminhoMapa = escolherMapaParaEdicao();

        if (caminhoMapa == null) return;

        try {
            Labirinto lab = leitorJSON.lerLabirinto(caminhoMapa);
            gestorMapas.setLabirintoAtual(lab);

            System.out.println("Mapa '" + lab.getNome() + "' carregado para edição.");

        } catch (Exception e) {
            System.err.println("Erro ao carregar mapa: " + e.getMessage());
        }
    }

    private static String escolherMapaParaEdicao() {
        ArrayUnorderedList<String> mapasDisponiveis = getMapFiles();
        int numMapas = mapasDisponiveis.size();

        System.out.println("\n--- MAPAS DISPONÍVEIS ---");

        if (numMapas == 0) {
            System.out.println("  Nenhum mapa disponível na pasta 'mapas'.");
            System.out.println("  1) Voltar");
            System.out.print("\n  Escolha: ");
            lerInteiro(1, 1);
            return null;
        }

        String[] caminhos = new String[numMapas];
        int i = 0;

        java.util.Iterator<String> it = mapasDisponiveis.iterator();

        while (it.hasNext()) {
            String caminho = it.next();
            String nomeFicheiro = new File(caminho).getName();
            String nomeMapa = nomeFicheiro.replace(".json", "");

            System.out.println("  " + (i + 1) + ") " + nomeMapa);
            caminhos[i] = caminho;
            i++;
        }

        int maxOpcao = numMapas + 1;
        System.out.println("  " + maxOpcao + ") Voltar");
        System.out.print("\n  Escolha: ");

        int opcao = lerInteiro(1, maxOpcao);

        if (opcao == maxOpcao) {
            return null;
        }

        return caminhos[opcao - 1];
    }


    private static void criarNovoMapa() {
        System.out.print("  Nome do novo Labirinto: ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.err.println("Nome inválido.");
            return;
        }
        gestorMapas.criarNovoLabirinto(nome);
    }

    private static void menuAdicionarDivisao() {
        System.out.println("\n--- ADICIONAR DIVISÃO ---");
        System.out.print("  Nome da Divisão: ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.err.println("Nome inválido.");
            return;
        }

        System.out.println("  Tipo de Divisão:");
        int i = 1;
        for (TipoDivisao tipo : TipoDivisao.values()) {
            System.out.println("    " + (i++) + ") " + tipo);
        }
        System.out.print("  Escolha o tipo: ");
        int tipoIdx = lerInteiro(1, TipoDivisao.values().length);

        TipoDivisao tipo = TipoDivisao.values()[tipoIdx - 1];

        gestorMapas.adicionarDivisao(nome, tipo);
    }

    private static void menuAdicionarCorredor() {
        System.out.println("\n--- ADICIONAR CORREDOR ---");
        System.out.print("  Nome da Divisão DE: ");
        String nomeDe = scanner.nextLine().trim();
        System.out.print("  Nome da Divisão PARA: ");
        String nomePara = scanner.nextLine().trim();

        if (nomeDe.isEmpty() || nomePara.isEmpty()) {
            System.err.println("Nomes inválidos.");
            return;
        }

        gestorMapas.adicionarCorredor(nomeDe, nomePara);
    }

    private static void menuConfigurarAlavanca() {
        System.out.println("\n--- CONFIGURAR ALAVANCA ---");
        System.out.print("  Nome da Divisão ALAVANCA: ");
        String nomeAlavanca = scanner.nextLine().trim();
        System.out.print("  Nome da Divisão a DESBLOQUEAR: ");
        String nomePassagem = scanner.nextLine().trim();

        if (nomeAlavanca.isEmpty() || nomePassagem.isEmpty()) {
            System.err.println("Nomes inválidos.");
            return;
        }

        gestorMapas.configurarAlavanca(nomeAlavanca, nomePassagem);
    }

    private static void menuSalvarMapa() {
        System.out.print("  Nome do ficheiro (ex: meu_mapa.json): ");
        String nomeFicheiro = scanner.nextLine().trim();

        if (!nomeFicheiro.toLowerCase().endsWith(".json")) {
            nomeFicheiro += ".json";
        }

        String pasta = "app/src/main/resources/mapas";

        gestorMapas.salvarLabirinto(nomeFicheiro, pasta);
    }

    private static void menuEliminarDivisao() {
        System.out.println("\n--- ELIMINAR DIVISÃO ---");
        System.out.print("  Nome da Divisão a Eliminar: ");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()) {
            System.err.println("Nome inválido.");
            return;
        }

        gestorMapas.eliminarDivisao(nome);
    }

    private static void menuEliminarCorredor() {
        System.out.println("\n--- ELIMINAR CORREDOR ---");
        System.out.print("  Nome da Divisão 1: ");
        String nome1 = scanner.nextLine().trim();
        System.out.print("  Nome da Divisão 2: ");
        String nome2 = scanner.nextLine().trim();

        if (nome1.isEmpty() || nome2.isEmpty()) {
            System.err.println("Nomes inválidos.");
            return;
        }

        gestorMapas.eliminarCorredor(nome1, nome2);
    }

    private static int lerInteiro(int min, int max) {
        while (true) {
            try {
                String linha = scanner.nextLine().trim();
                int valor = Integer.parseInt(linha);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.print("  Valor invalido (" + min + "-" + max + "): ");
            } catch (NumberFormatException e) {
                System.out.print("  Numero invalido: ");
            } catch (java.util.NoSuchElementException e) {
                System.out.println("\n  Programa terminado.");
                System.exit(0);
                return -1;
            }
        }
    }
}