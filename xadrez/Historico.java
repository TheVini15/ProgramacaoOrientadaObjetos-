import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Historico {
    private final List<Jogada> jogadas = new ArrayList<>();

    public Jogada registrar(Peca peca, String origem, String destino, Peca capturada,
                            int oriLinha, int oriColuna, int destLinha, int destColuna) {
        Jogada jogada = new Jogada(jogadas.size() + 1, peca, origem, destino, capturada,
                oriLinha, oriColuna, destLinha, destColuna);
        jogadas.add(jogada);
        return jogada;
    }

    public Jogada removerUltima() {
        if (jogadas.isEmpty()) {
            return null;
        }
        return jogadas.remove(jogadas.size() - 1);
    }

    public List<Jogada> getJogadas() {
        return Collections.unmodifiableList(jogadas);
    }

    public void exibir() {
        System.out.println(" --- Historico de jogadas ---");
        for (Jogada jogada : jogadas) {
            System.out.println(" " + jogada);
        }
    }

    public void salvarEmArquivo(String nomeArquivo, String placarTexto) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            writer.write("--- Historico de jogadas ---");
            writer.newLine();
            for (Jogada jogada : jogadas) {
                writer.write(jogada.toString());
                writer.newLine();
            }
            writer.write(placarTexto);
            writer.newLine();
        }
    }
}