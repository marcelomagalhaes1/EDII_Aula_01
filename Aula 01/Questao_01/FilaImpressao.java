public class FilaImpressao {
    private class No {
        TrabalhoImpressao trabalho;
        No proximo;

        No(TrabalhoImpressao trabalho) {
            this.trabalho = trabalho;
            this.proximo = null;
        }
    }

    private No inicio;
    private No fim;

    public FilaImpressao() {
        this.inicio = null;
        this.fim = null;
    }

    // Adicionar trabalho (enqueue)
    public void adicionarTrabalho(TrabalhoImpressao trabalho) {
        No novoNo = new No(trabalho);
        
        if (filaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        
        System.out.println("Trabalho adicionado à fila!");
    }

    // Imprimir próximo trabalho (dequeue)
    public TrabalhoImpressao imprimirProximo() {
        if (filaVazia()) {
            System.out.println("Fila vazia! Nenhum trabalho para imprimir.");
            return null;
        }

        TrabalhoImpressao trabalho = inicio.trabalho;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }

        return trabalho;
    }

    // Verificar fila vazia
    public boolean filaVazia() {
        return inicio == null;
    }

    // Exibir fila
    public void exibirFila() {
        if (filaVazia()) {
            System.out.println("Fila vazia!");
            return;
        }

        System.out.println("\n===== FILA DE IMPRESSÃO =====");
        No atual = inicio;
        int posicao = 1;

        while (atual != null) {
            System.out.println(posicao + ". " + atual.trabalho);
            atual = atual.proximo;
            posicao++;
        }
        System.out.println("=============================\n");
    }
}
