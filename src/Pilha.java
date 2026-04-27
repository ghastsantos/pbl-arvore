class NoPilha<T> {
    T dado;
    NoPilha<T> abaixo;

    public NoPilha(T dado) {
        this.dado = dado;
        this.abaixo = null;
    }
}

public class Pilha<T> {
    private static final int limite_maximo = 100;

    private NoPilha<T> topo;
    private int tamanho;

    public Pilha() {
        this.topo = null;
        this.tamanho = 0;
    }

    public void empilhar(T dado) {
        if (tamanho >= limite_maximo) {
            System.out.println("Aviso: limite de 100 elementos na pilha excedido.");
            throw new RuntimeException("Limite da pilha excedido.");
        }
        NoPilha<T> novoNo = new NoPilha<>(dado);
        novoNo.abaixo = topo;
        topo = novoNo;
        tamanho++;
    }

    public T desempilhar() {
        if (estaVazia()) {
            return null;
        }
        T dadoRemovido = topo.dado;
        topo = topo.abaixo;
        tamanho--;
        return dadoRemovido;
    }

    public boolean estaVazia() {
        return topo == null;
    }
}
