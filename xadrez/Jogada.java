public class Jogada {
    private final int numero;
    private final Peca peca;
    private final String origem;
    private final String destino;
    private final Peca capturada;
    private final int oriLinha;
    private final int oriColuna;
    private final int destLinha;
    private final int destColuna;

    public Jogada(int numero, Peca peca, String origem, String destino, Peca capturada,
                  int oriLinha, int oriColuna, int destLinha, int destColuna) {
        this.numero = numero;
        this.peca = peca;
        this.origem = origem;
        this.destino = destino;
        this.capturada = capturada;
        this.oriLinha = oriLinha;
        this.oriColuna = oriColuna;
        this.destLinha = destLinha;
        this.destColuna = destColuna;
    }

    public int getNumero() { return numero; }
    public Peca getPeca() { return peca; }
    public Peca getCapturada() { return capturada; }
    public int getOriLinha() { return oriLinha; }
    public int getOriColuna() { return oriColuna; }
    public int getDestLinha() { return destLinha; }
    public int getDestColuna() { return destColuna; }

    public int getPontos() {
        return (capturada == null) ? 0 : capturada.getValor();
    }

    @Override
    public String toString() {
        if (capturada == null) {
            return numero + ". " + peca.getNome() + " " + origem + "-" + destino;
        }
        return numero + ". " + peca.getNome() + " " + origem + "x" + destino
                + " (captura " + capturada.getNome() + ", +" + getPontos() + ")";
    }
}