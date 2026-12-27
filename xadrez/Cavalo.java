public class Cavalo extends Peca {
    public Cavalo(Cor cor, int linha, int coluna) {
        super("Cavalo", 'C', cor, linha, coluna);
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
        boolean emL = (diffLinha == 2 && diffColuna == 1) || (diffLinha == 1 && diffColuna == 2);
        if (!emL) {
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
        return 3;
    }
}