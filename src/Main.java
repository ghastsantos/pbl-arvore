public class Main {
    public static void main(String[] args) {
        BinarySearchTree arvore = new BinarySearchTree();
        arvore.insert(new Player("KDA_Kitsune", 50));
        arvore.insert(new Player("JettMainBR", 25));
        arvore.insert(new Player("SageOfDawn", 12));
        System.out.println("Arvore inicial montada. Listagem em ordem:");
        arvore.inOrder();
    }
}
