import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        BinarySearchTree arvore = new BinarySearchTree();
        LeitorCsv leitor = new LeitorCsv();

        int total = leitor.carregarParaArvore("src/players.csv", arvore);

        if (total < 0) {
            System.out.println("Nao foi possivel carregar o arquivo players.csv. Encerrando.");
            return;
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
