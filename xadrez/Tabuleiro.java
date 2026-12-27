import java.util.ArrayList;
import java.util.List;

public class Tabuleiro {
    private Peca[][] grid = new Peca[8][8];
    private List<Peca> capturadasBrancas = new ArrayList<>();
    private List<Peca> capturadasPretas = new ArrayList<>();

    public void inicializar() {
        grid[0][0] = new Torre(Cor.PRETA, 0, 0);
        grid[0][1] = new Cavalo(Cor.PRETA, 0, 1);
        grid[0][2] = new Bispo(Cor.PRETA, 0, 2);
        grid[0][3] = new Rainha(Cor.PRETA, 0, 3);
        grid[0][4] = new Rei(Cor.PRETA, 0, 4);
        grid[0][5] = new Bispo(Cor.PRETA, 0, 5);
        grid[0][6] = new Cavalo(Cor.PRETA, 0, 6);
        grid[0][7] = new Torre(Cor.PRETA, 0, 7);
        for (int c = 0; c < 8; c++) {
            grid[1][c] = new Peao(Cor.PRETA, 1, c);
        }
        grid[7][0] = new Torre(Cor.BRANCA, 7, 0);
        grid[7][1] = new Cavalo(Cor.BRANCA, 7, 1);
        grid[7][2] = new Bispo(Cor.BRANCA, 7, 2);
        grid[7][3] = new Rainha(Cor.BRANCA, 7, 3);
        grid[7][4] = new Rei(Cor.BRANCA, 7, 4);
        grid[7][5] = new Bispo(Cor.BRANCA, 7, 5);
        grid[7][6] = new Cavalo(Cor.BRANCA, 7, 6);
        grid[7][7] = new Torre(Cor.BRANCA, 7, 7);
        for (int c = 0; c < 8; c++) {
            grid[6][c] = new Peao(Cor.BRANCA, 6, c);
        }
    }

    public void exibir() {
        System.out.println();
        System.out.println(" a b c d e f g h");
        System.out.println(" +---+---+---+---+---+---+---+---+");
        for (int l = 0; l < 8; l++) {
            System.out.print((8 - l) + " |");
            for (int c = 0; c < 8; c++) {
                if (grid[l][c] != null) {
                    System.out.print(" " + grid[l][c] + " |");
                } else {
                    if ((l + c) % 2 == 0) {
                        System.out.print("   |");
                    } else {
                        System.out.print(" . |");
                    }
                }
            }
            System.out.println(" " + (8 - l));
            System.out.println(" +---+---+---+---+---+---+---+---+");
        }
        //desafio 2
        System.out.println(" a b c d e f g h");
        System.out.print(" Capturadas pelas Brancas: ");
        for (Peca p : capturadasBrancas) {
            System.out.print(p + " ");
        }
        System.out.println();
        System.out.print(" Capturadas pelas Pretas: ");
        for (Peca p : capturadasPretas) {
            System.out.print(p + " ");
        }
        System.out.println();
        System.out.println();
    }

        public Peca moverPeca(int oriLinha, int oriColuna, int destLinha, int destColuna)
            throws MovimentoInvalidoException {

        String origem = paraCoordenada(oriLinha, oriColuna);
        String destino = paraCoordenada(destLinha, destColuna);

        Peca peca = grid[oriLinha][oriColuna];
        if (peca == null) {
            throw new CasaVaziaException("Nao ha peca em " + origem);
        }

        Peca destinoPeca = grid[destLinha][destColuna];
        if (destinoPeca != null && destinoPeca.getCor() == peca.getCor()) {
            throw new CapturaPropriaException(
                "Voce nao pode capturar a propria peca em " + destino);
        }

        if (!peca.movimentoValido(destLinha, destColuna, grid)) {
            throw new MovimentoIlegalException(
                "Movimento ilegal para " + peca.getNome() + ": " + origem + " -> " + destino);
        }

        if (destinoPeca != null) {
            if (peca.getCor() == Cor.BRANCA) {
                capturadasBrancas.add(destinoPeca);
            } else {
                capturadasPretas.add(destinoPeca);
            }
        }
        if (peca instanceof Peao) {
            ((Peao) peca).jaMoveu();
        }
        grid[destLinha][destColuna] = peca;
        grid[oriLinha][oriColuna] = null;
        peca.setPosicao(destLinha, destColuna);
        return destinoPeca;
    }

    private String paraCoordenada(int linha, int coluna) {
        char letra = (char) ('a' + coluna);
        int numero = 8 - linha;
        return "" + letra + numero;
    }
    public boolean estaEmXeque(Cor cor) {
        int reiLinha = -1;
        int reiColuna = -1;
        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < 8; c++) {
                Peca p = grid[l][c];
                if (p != null && p instanceof Rei && p.getCor() == cor) {
                    reiLinha = l;
                    reiColuna = c;
                }
            }
        }
        if (reiLinha == -1) {
            return false;
        }
        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < 8; c++) {
                Peca p = grid[l][c];
                if (p != null && p.getCor() != cor) {
                    if (p.movimentoValido(reiLinha, reiColuna, grid)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public void promoverPeao(int linha, int coluna, String escolha) {
        Peca peao = grid[linha][coluna];
        if (peao == null || !(peao instanceof Peao)) {
            return;
        }
        Cor cor = peao.getCor();
        Peca nova = null;
        if (escolha.equals("d")) {
            nova = new Rainha(cor, linha, coluna);
        } else if (escolha.equals("t")) {
            nova = new Torre(cor, linha, coluna);
        } else if (escolha.equals("b")) {
            nova = new Bispo(cor, linha, coluna);
        } else if (escolha.equals("c")) {
            nova = new Cavalo(cor, linha, coluna);
        } else {
            nova = new Rainha(cor, linha, coluna);
        }
        grid[linha][coluna] = nova;
    }

    public Peca getPeca(int linha, int coluna) {
        return grid[linha][coluna];
    }

    public Peca[][] getGrid() {
        return grid;
    }
    
    public void desfazerMovimento(Jogada jogada) {
        Peca peca = jogada.getPeca();
        Peca capturada = jogada.getCapturada();

        grid[jogada.getOriLinha()][jogada.getOriColuna()] = peca;
        peca.setPosicao(jogada.getOriLinha(), jogada.getOriColuna());

        grid[jogada.getDestLinha()][jogada.getDestColuna()] = capturada;
        if (capturada != null) {
            capturada.setPosicao(jogada.getDestLinha(), jogada.getDestColuna());
            if (peca.getCor() == Cor.BRANCA) {
                capturadasBrancas.remove(capturada);
            } else {
                capturadasPretas.remove(capturada);
            }
        }

        if (peca instanceof Peao) {
            int linhaInicial = (peca.getCor() == Cor.BRANCA) ? 6 : 1;
            if (jogada.getOriLinha() == linhaInicial) {
                ((Peao) peca).resetarMovimento();
            }
        }
    }
}