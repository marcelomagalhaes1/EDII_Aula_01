public class Pilha<T> {
    private No<T> topo;
    private int tamanho;

    // Classe interna para representar um nó da pilha
    private static class No<T> {
        T dado;
        No<T> proximo;

        No(T dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }

    public Pilha() {
        this.topo = null;
        this.tamanho = 0;
    }

    // Adiciona um elemento no topo da pilha
    public void push(T dado) {
        No<T> novoNo = new No<>(dado);
        novoNo.proximo = topo;
        topo = novoNo;
        tamanho++;
    }

    // Remove e retorna o elemento do topo da pilha
    public T pop() {
        if (isEmpty()) {
            return null;
        }
        T dado = topo.dado;
        topo = topo.proximo;
        tamanho--;
        return dado;
    }

    // Retorna o elemento do topo sem remover
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return topo.dado;
    }

    // Verifica se a pilha está vazia
    public boolean isEmpty() {
        return topo == null;
    }

    // Retorna o tamanho da pilha
    public int tamanho() {
        return tamanho;
    }

    // Limpa toda a pilha
    public void limpar() {
        topo = null;
        tamanho = 0;
    }
}
