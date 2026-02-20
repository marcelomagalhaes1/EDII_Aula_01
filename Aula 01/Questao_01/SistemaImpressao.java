import java.util.Scanner;

public class SistemaImpressao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FilaImpressao fila = new FilaImpressao();
        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE GERENCIAMENTO DE IMPRESSÃO =====");
            System.out.println("1. Adicionar trabalho à fila");
            System.out.println("2. Imprimir próximo trabalho");
            System.out.println("3. Exibir fila de impressão");
            System.out.println("4. Verificar se a fila está vazia");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("ID do aluno: ");
                    int idAluno = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Nome do arquivo: ");
                    String nomeArquivo = scanner.nextLine();
                    
                    System.out.print("Número de páginas: ");
                    int numeroPaginas = scanner.nextInt();
                    
                    TrabalhoImpressao trabalho = new TrabalhoImpressao(idAluno, nomeArquivo, numeroPaginas);
                    fila.adicionarTrabalho(trabalho);
                    break;

                case 2:
                    TrabalhoImpressao trabalhoImpresso = fila.imprimirProximo();
                    if (trabalhoImpresso != null) {
                        System.out.println("\nImprimindo trabalho:");
                        System.out.println(trabalhoImpresso);
                        System.out.println("Trabalho impresso com sucesso!");
                    }
                    break;

                case 3:
                    fila.exibirFila();
                    break;

                case 4:
                    if (fila.filaVazia()) {
                        System.out.println("A fila está vazia.");
                    } else {
                        System.out.println("A fila NÃO está vazia.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
