import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeitorCsv {

    public int carregarParaArvore(String caminho, BinarySearchTree arvore) {
        try {
            BufferedReader leitor = new BufferedReader(new FileReader(caminho));
            String linha = leitor.readLine();
            int total = 0;
            linha = leitor.readLine();
            while (linha != null) {
                if (!linha.isEmpty()) {
                    arvore.insert(parsear(linha));
                    total++;
                }
                linha = leitor.readLine();
            }
            leitor.close();
            return total;
        } catch (IOException e) {
            System.out.println("Erro de leitura: " + e.getMessage());
            return -1;
        }
    }

    public Player parsear(String linha) {
        String[] partes = linha.split(",");
        String nickname = partes[0].trim();
        int ranking = Integer.parseInt(partes[1].trim());
        return new Player(nickname, ranking);
    }
}
