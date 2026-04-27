public class BinarySearchTree {
    private Node root;
    private Node destacado;

    public BinarySearchTree() {
        this.root = null;
        this.destacado = null;
    }

    public void insert(Player j) {
        destacado = null;
        root = insert(root, j);
    }

    private Node insert(Node atual, Player j) {
        if (atual == null) {
            return new Node(j);
        }
        if (j.getRanking() < atual.player.getRanking()) {
            atual.left = insert(atual.left, j);
        } else {
            atual.right = insert(atual.right, j);
        }
        return atual;
    }

    public boolean search(String name) {
        Node achado = search(root, name);
        destacado = achado;
        return achado != null;
    }

    private Node search(Node atual, String name) {
        if (atual == null) {
            return null;
        }
        if (atual.player.getNickname().equals(name)) {
            return atual;
        }
        Node achadoEsquerda = search(atual.left, name);
        if (achadoEsquerda != null) {
            return achadoEsquerda;
        }
        return search(atual.right, name);
    }

    public Player remove(String name) {
        Node encontrado = search(root, name);
        if (encontrado == null) {
            return null;
        }
        Player removido = encontrado.player;
        destacado = null;
        root = remove(root, name);
        return removido;
    }

    private Node remove(Node atual, String name) {
        if (atual == null) {
            return null;
        }
        if (atual.player.getNickname().equals(name)) {
            if (atual.left == null) {
                return atual.right;
            }
            if (atual.right == null) {
                return atual.left;
            }
            Node sucessor = encontrarMinimo(atual.right);
            atual.player = sucessor.player;
            atual.right = remove(atual.right, sucessor.player.getNickname());
            return atual;
        }
        atual.left = remove(atual.left, name);
        atual.right = remove(atual.right, name);
        return atual;
    }

    private Node encontrarMinimo(Node atual) {
        if (atual.left == null) {
            return atual;
        }
        return encontrarMinimo(atual.left);
    }

    public void inOrder() {
        inOrder(root);
    }

    private void inOrder(Node atual) {
        if (atual == null) {
            return;
        }
        inOrder(atual.left);
        System.out.println(atual.player.getNickname() + " (" + atual.player.getRanking() + ")");
        inOrder(atual.right);
    }

    public Node getRoot() {
        return root;
    }

    public Node getDestacado() {
        return destacado;
    }
}
