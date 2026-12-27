public class Peao extends Peca {
    private boolean primeiroMovimento = true;

    public Peao(Cor cor, int linha, int coluna) {
        super("Peao", 'P', cor, linha, coluna);
    }

    public boolean isPrimeiroMovimento() {
        return primeiroMovimento;
    }

    public void jaMoveu() {
        primeiroMovimento = false;
    }

    @Override
    public boolean movimentoValido(int destLinha, int destColuna, Peca[][] tabuleiro) {
        int origemLinha = getLinha();
        int origemColuna = getColuna();

        if (destLinha == origemLinha && destColuna == origemColuna) {
            return false;
        }

        int direcao = (getCor() == Cor.BRANCA) ? -1 : 1;
        int diffLinha = destLinha - origemLinha;
        int diffColuna = Math.abs(destColuna - origemColuna);

        Peca destino = tabuleiro[destLinha][destColuna];

        if (diffColuna == 1 && diffLinha == direcao) {
            if (destino != null && destino.getCor() != getCor()) {
                return true;
            } else {
                return false;
            }
        }

        if (diffColuna != 0) {
            return false;
        }

        if (diffLinha == direcao) {
            return destino == null;
        }

        if (diffLinha == 2 * direcao && primeiroMovimento) {
            int meioLinha = origemLinha + direcao;
            if (tabuleiro[meioLinha][origemColuna] == null && destino == null) {
                return true;
            } else {
                return false;
            }
        }

        return false;
    }
    public void resetarMovimento() {
        this.primeiroMovimento = false;
    }
    @Override
    public int getValor() {
        return 1;
    }
}