public class EditorTexto {
    private StringBuilder textoAtual;
    private Pilha<Operacao> pilhaDesfazer;
    private Pilha<Operacao> pilhaRefazer;

    public EditorTexto() {
        this.textoAtual = new StringBuilder();
        this.pilhaDesfazer = new Pilha<>();
        this.pilhaRefazer = new Pilha<>();
    }

    // Insere texto no final
    public void inserir(String texto) {
        textoAtual.append(texto);
        pilhaDesfazer.push(new Operacao("INSERIR", texto));
        pilhaRefazer.limpar(); // Limpa a pilha de refazer ao fazer nova operação
    }

    // Remove os últimos n caracteres
    public void remover(int n) {
        if (n > textoAtual.length()) {
            n = textoAtual.length();
        }
        
        if (n > 0) {
            // Guarda o texto que será removido para poder refazer
            String textoRemovido = textoAtual.substring(textoAtual.length() - n);
            textoAtual.delete(textoAtual.length() - n, textoAtual.length());
            pilhaDesfazer.push(new Operacao("REMOVER", n, textoRemovido));
            pilhaRefazer.limpar();
        }
    }

    // Desfaz a última operação
    public void desfazer() {
        if (pilhaDesfazer.isEmpty()) {
            return;
        }

        Operacao operacao = pilhaDesfazer.pop();
        pilhaRefazer.push(operacao);

        if (operacao.getTipo().equals("INSERIR")) {
            // Desfaz inserção removendo o texto inserido
            int tamanho = operacao.getTexto().length();
            textoAtual.delete(textoAtual.length() - tamanho, textoAtual.length());
        } else if (operacao.getTipo().equals("REMOVER")) {
            // Desfaz remoção reinserindo o texto removido
            textoAtual.append(operacao.getTexto());
        }
    }

    // Refaz a última operação desfeita
    public void refazer() {
        if (pilhaRefazer.isEmpty()) {
            return;
        }

        Operacao operacao = pilhaRefazer.pop();
        pilhaDesfazer.push(operacao);

        if (operacao.getTipo().equals("INSERIR")) {
            // Refaz inserção
            textoAtual.append(operacao.getTexto());
        } else if (operacao.getTipo().equals("REMOVER")) {
            // Refaz remoção
            int tamanho = operacao.getTexto().length();
            textoAtual.delete(textoAtual.length() - tamanho, textoAtual.length());
        }
    }

    // Retorna o texto atual
    public String getTextoAtual() {
        return textoAtual.toString();
    }

    // Imprime o texto atual
    public void imprimir() {
        System.out.println(">> " + textoAtual.toString());
    }
}
