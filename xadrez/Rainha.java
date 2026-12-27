public class Rainha extends Peca {
    public Rainha(Cor cor, int linha, int coluna) {
        super("Rainha", 'D', cor, linha, coluna);
    }

    @Override
    public boolean movimentoValido(int destLinha, int destColuna, Peca[][] tabuleiro) {
        int origemLinha = getLinha();
        int origemColuna = getColuna();

        if (destLinha == origemLinha && destColuna == origemColuna) {
            return false;
        }

        boolean reto = (destLinha == origemLinha || destColuna == origemColuna);
        int diffLinha = Math.abs(destLinha - origemLinha);
        int diffColuna = Math.abs(destColuna - origemColuna);
        boolean diagonal = (diffLinha == diffColuna);

        if (!reto && !diagonal) {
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
        return 9;
    }
}