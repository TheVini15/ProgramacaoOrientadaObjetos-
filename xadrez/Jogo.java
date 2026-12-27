import java.io.IOException;
import java.util.Scanner;

public class Jogo {
    private Tabuleiro tabuleiro;
    private Historico historico;
    private Placar placar;
    private Cor turno;
    private boolean jogando;
    private Scanner scanner;

    public Jogo() {
        tabuleiro = new Tabuleiro();
        historico = new Historico();
        placar = new Placar();
        turno = Cor.BRANCA;
        jogando = true;
        scanner = new Scanner(System.in);
    }

    public void iniciar() {
        tabuleiro.inicializar();
        System.out.println("========================================");
        System.out.println(" XADREZ JAVA - POO Edition");
        System.out.println("========================================");
        System.out.println(" Maiusculas = Brancas | Minusculas = Pretas");
        System.out.println(" Digite jogadas no formato: e2 e4");
        System.out.println(" Comandos: historico, placar, desfazer, salvar, sair");
        System.out.println("========================================");
        while (jogando) {
            tabuleiro.exibir();
            if (tabuleiro.estaEmXeque(turno)) {
                System.out.println(" XEQUE! Proteja seu Rei!");
            }
            String corNome = (turno == Cor.BRANCA) ? "BRANCAS" : "PRETAS";
            System.out.print(" [" + corNome + "] Sua jogada: ");
            String entrada = scanner.nextLine().trim().toLowerCase();
            if (entrada.equals("sair")) {
                jogando = false;
                historico.exibir();
                System.out.println(" " + placar);
                System.out.println(" Jogo encerrado!");
                salvarSilencioso();
                break;
            }
            if (entrada.equals("historico")) {
                historico.exibir();
                continue;
            }
            if (entrada.equals("placar")) {
                System.out.println(" " + placar);
                continue;
            }
            if (entrada.equals("desfazer")) {
                desfazer();
                continue;
            }
            if (entrada.equals("salvar")) {
                salvarComAviso();
                continue;
            }
            processarJogada(entrada);
        }
        scanner.close();
    }

    private void desfazer() {
        Jogada jogada = historico.removerUltima();
        if (jogada == null) {
            System.out.println(" Nada para desfazer.");
            return;
        }
        tabuleiro.desfazerMovimento(jogada);
        if (jogada.getCapturada() != null) {
            placar.subtrair(jogada.getPeca().getCor(), jogada.getPontos());
        }
        turno = jogada.getPeca().getCor();
        System.out.println(" Jogada desfeita: " + jogada);
    }

    private void salvarComAviso() {
        try {
            historico.salvarEmArquivo("historico.txt", placar.toString());
            System.out.println(" Historico salvo em historico.txt");
        } catch (IOException e) {
            System.out.println(" Nao foi possivel salvar: " + e.getMessage());
        }
    }

    private void salvarSilencioso() {
        try {
            historico.salvarEmArquivo("historico.txt", placar.toString());
        } catch (IOException e) {
            System.out.println(" Nao foi possivel salvar o historico: " + e.getMessage());
        }
    }

    private void processarJogada(String entrada) {
        try {
            String[] partes = entrada.split("\\s+");
            if (partes.length != 2) {
                throw new FormatoInvalidoException(
                    "Formato invalido: \"" + entrada + "\". Use: e2 e4");
            }
            int[] origem = converterPosicao(partes[0]);
            int[] destino = converterPosicao(partes[1]);

            Peca peca = tabuleiro.getPeca(origem[0], origem[1]);
            if (peca == null) {
                throw new CasaVaziaException("Nao ha peca em " + partes[0]);
            }
            if (peca.getCor() != turno) {
                String vez = (turno == Cor.BRANCA) ? "BRANCAS" : "PRETAS";
                throw new PecaAdversariaException(
                    "A peca em " + partes[0] + " nao e sua: agora jogam as " + vez);
            }

            Peca capturada = tabuleiro.moverPeca(origem[0], origem[1], destino[0], destino[1]);

            Jogada jogada = historico.registrar(peca, partes[0], partes[1], capturada,
                    origem[0], origem[1], destino[0], destino[1]);
            System.out.println(" Jogada " + jogada);

            if (capturada != null) {
                placar.somar(turno, capturada.getValor());
                System.out.println(" " + placar);
            }

            if (capturada instanceof Rei) {
                String vencedor = (turno == Cor.BRANCA) ? "BRANCAS" : "PRETAS";
                System.out.println(" Rei capturado! Vencedor: " + vencedor);
                historico.exibir();
                System.out.println(" " + placar);
                System.out.println(" Jogo encerrado!");
                salvarSilencioso();
                jogando = false;
                return;
            }

            Peca movida = tabuleiro.getPeca(destino[0], destino[1]);
            if (movida instanceof Peao) {
                if ((movida.getCor() == Cor.BRANCA && destino[0] == 0)
                        || (movida.getCor() == Cor.PRETA && destino[0] == 7)) {
                    System.out.print(" Promocao! Escolha: D=Rainha T=Torre B=Bispo C=Cavalo: ");
                    String escolha = scanner.nextLine().trim().toLowerCase();
                    tabuleiro.promoverPeao(destino[0], destino[1], escolha);
                }
            }
            alternarTurno();
        } catch (MovimentoInvalidoException e) {
            System.out.println(" Jogada recusada: " + e.getMessage());
        }
    }

    private int[] converterPosicao(String pos) throws PosicaoInvalidaException {
        if (pos.length() != 2
                || pos.charAt(0) < 'a' || pos.charAt(0) > 'h'
                || pos.charAt(1) < '1' || pos.charAt(1) > '8') {
            throw new PosicaoInvalidaException(
                "Posicao invalida: \"" + pos + "\". Use letras a-h e numeros 1-8");
        }
        int coluna = pos.charAt(0) - 'a';
        int linha = 8 - (pos.charAt(1) - '0');
        return new int[]{linha, coluna};
    }

    private void alternarTurno() {
        if (turno == Cor.BRANCA) {
            turno = Cor.PRETA;
        } else {
            turno = Cor.BRANCA;
        }
    }

    public static void main(String[] args) {
        Jogo jogo = new Jogo();
        jogo.iniciar();
    }
}