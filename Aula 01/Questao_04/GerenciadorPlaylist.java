import java.util.Scanner;

public class GerenciadorPlaylist {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Playlist playlist = new Playlist();
        int opcao;
        
        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer
            
            switch (opcao) {
                case 1:
                    adicionarMusica(scanner, playlist);
                    break;
                case 2:
                    removerMusica(scanner, playlist);
                    break;
                case 3:
                    buscarMusica(scanner, playlist);
                    break;
                case 4:
                    playlist.listarMusicas();
                    break;
                case 5:
                    System.out.println("Encerrando o gerenciador de playlist. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            
        } while (opcao != 5);
        
        scanner.close();
    }
    
    private static void exibirMenu() {
        System.out.println("\n===== GERENCIADOR DE PLAYLIST =====");
        System.out.println("1. Adicionar música");
        System.out.println("2. Remover música");
        System.out.println("3. Buscar música");
        System.out.println("4. Listar todas as músicas");
        System.out.println("5. Sair");
        System.out.println("===================================");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void adicionarMusica(Scanner scanner, Playlist playlist) {
        System.out.print("Digite o título da música: ");
        String titulo = scanner.nextLine();
        System.out.print("Digite o artista da música: ");
        String artista = scanner.nextLine();
        playlist.adicionarMusica(titulo, artista);
    }
    
    private static void removerMusica(Scanner scanner, Playlist playlist) {
        System.out.print("Digite o título da música a ser removida: ");
        String titulo = scanner.nextLine();
        playlist.removerMusica(titulo);
    }

    private static void buscarMusica(Scanner scanner, Playlist playlist) {
        System.out.print("Digite o título da música a ser buscada: ");
        String titulo = scanner.nextLine();
        playlist.buscarMusica(titulo);
    }
}
