import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EditorTexto editor = new EditorTexto();

        System.out.println("=== Simulador de Editor de Texto ===");
        System.out.println("Comandos disponíveis:");
        System.out.println("  INSERIR <texto>");
        System.out.println("  REMOVER <n>");
        System.out.println("  DESFAZER");
        System.out.println("  REFAZER");
        System.out.println("  IMPRIMIR");
        System.out.println("  SAIR");
        System.out.println("=====================================\n");

        while (true) {
            System.out.print("Digite um comando: ");
            String linha = scanner.nextLine().trim();

            if (linha.isEmpty()) {
                continue;
            }

            String[] partes = linha.split(" ", 2);
            String comando = partes[0].toUpperCase();

            switch (comando) {
                case "INSERIR":
                    if (partes.length > 1) {
                        editor.inserir(partes[1]);
                    } else {
                        System.out.println("Erro: Especifique o texto a inserir.");
                    }
                    break;

                case "REMOVER":
                    if (partes.length > 1) {
                        try {
                            int n = Integer.parseInt(partes[1]);
                            editor.remover(n);
                        } catch (NumberFormatException e) {
                            System.out.println("Erro: Quantidade inválida.");
                        }
                    } else {
                        System.out.println("Erro: Especifique a quantidade a remover.");
                    }
                    break;

                case "DESFAZER":
                    editor.desfazer();
                    break;

                case "REFAZER":
                    editor.refazer();
                    break;

                case "IMPRIMIR":
                    editor.imprimir();
                    break;

                case "SAIR":
                    System.out.println("Encerrando o programa...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Comando não reconhecido.");
            }
        }
    }
}
