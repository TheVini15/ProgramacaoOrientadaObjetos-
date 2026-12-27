public class Placar {
    private int pontosBrancas;
    private int pontosPretas;

    public void somar(Cor quemCapturou, int pontos) {
        if (quemCapturou == Cor.BRANCA) {
            pontosBrancas += pontos;
        } else {
            pontosPretas += pontos;
        }
    }

    public void subtrair(Cor quemCapturou, int pontos) {
        somar(quemCapturou, -pontos);
    }

    @Override
    public String toString() {
        return "Placar: Brancas " + pontosBrancas + " x " + pontosPretas + " Pretas";
    }
}