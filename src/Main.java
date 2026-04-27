import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        BinarySearchTree arvore = new BinarySearchTree();
        LeitorCsv leitor = new LeitorCsv();

        Pilha<String> linhas = leitor.carregar("src/players.csv");

        if (linhas == null) {
            System.out.println("Nao foi possivel carregar o arquivo players.csv. Encerrando.");
            return;
        }

        int total = 0;
        while (!linhas.estaVazia()) {
            String linha = linhas.desempilhar();
            Player jogador = leitor.parsear(linha);
            arvore.insert(jogador);
            total++;
        }

        System.out.println("Foram carregados " + total + " jogadores do CSV.");
        System.out.println("Abrindo a janela de visualizacao...");

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                VisualizadorArvore visual = new VisualizadorArvore(arvore);
                visual.setVisible(true);
            }
        });
    }
}