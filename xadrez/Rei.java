public class Rei extends Peca {
    public Rei(Cor cor, int linha, int coluna) {
        super("Rei", 'R', cor, linha, coluna);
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
        if (diffLinha > 1 || diffColuna > 1) {
            return false;
        }

        Peca destino = tabuleiro[destLinha][destColuna];
        if (destino != null && destino.getCor() == getCor()) {
            return false;
        }

        return true;
    }
    @Override
    public int getValor() {
        return 0;
    }
}