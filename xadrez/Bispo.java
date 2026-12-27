public class Bispo extends Peca {
    public Bispo(Cor cor, int linha, int coluna) {
        super("Bispo", 'B', cor, linha, coluna);
    }

    @Override
    public boolean movimentoValido(int destLinha, int destColuna, Peca[][] tabuleiro) {
        int origemLinha = getLinha();
        int origemColuna = getColuna();

        if (destLinha == origemLinha && destColuna == origemColuna) {
            return false;
        }

        int diffLinha = Math.abs(destLinha - origemLinha);
        int diffColuna = Math.abs(destColuna - origemColuna);
        if (diffLinha != diffColuna) {
            return false;
        }

        int incLinha = Integer.compare(destLinha, origemLinha);
        int incColuna = Integer.compare(destColuna, origemColuna);
        int l = origemLinha + incLinha;
        int c = origemColuna + incColuna;
        while (l != destLinha || c != destColuna) {
            if (tabuleiro[l][c] != null) {
                return false;
            }
            l += incLinha;
            c += incColuna;
        }

        Peca destino = tabuleiro[destLinha][destColuna];
        if (destino != null && destino.getCor() == getCor()) {
            return false;
        }

        return true;
    }
    @Override
    public int getValor() {
        return 3;
    }
}