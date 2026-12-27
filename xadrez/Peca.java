public abstract class Peca {
    private String nome;
    private char simbolo;
    private Cor cor;
    private int linha;
    private int coluna;

    public Peca(String nome, char simbolo, Cor cor, int linha, int coluna) {
        this.nome = nome;
        this.simbolo = simbolo;
        this.cor = cor;
        this.linha = linha;
        this.coluna = coluna;
    }
    public String getNome() { return nome; }
    public char getSimbolo() { return simbolo; }
    public Cor getCor() { return cor; }
    public int getLinha() { return linha; }
    public int getColuna() { return coluna; }
    
    public void setPosicao(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
    }
    
    public abstract boolean movimentoValido(int destLinha, int destColuna, Peca[][] tabuleiro);
    public abstract int getValor();
    @Override
    public String toString() {
        if (cor == Cor.BRANCA) {
            return String.valueOf(Character.toUpperCase(simbolo));
        } else {
            return String.valueOf(Character.toLowerCase(simbolo));
        }
    }
}