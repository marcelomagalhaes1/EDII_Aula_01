public class Operacao {
    private String tipo; // "INSERIR" ou "REMOVER"
    private String texto; // Texto inserido ou removido
    private int quantidade; // Quantidade de caracteres removidos

    // Construtor para operação INSERIR
    public Operacao(String tipo, String texto) {
        this.tipo = tipo;
        this.texto = texto;
        this.quantidade = 0;
    }

    // Construtor para operação REMOVER
    public Operacao(String tipo, int quantidade, String textoRemovido) {
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.texto = textoRemovido;
    }

    public String getTipo() {
        return tipo;
    }

    public String getTexto() {
        return texto;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
