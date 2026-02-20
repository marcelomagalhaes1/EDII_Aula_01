public class Playlist {
    private Musica primeira; // Ponteiro para a primeira música da lista
    
    public Playlist() {
        this.primeira = null;
    }
    
    //Adiciona uma música ao final da playlist
    public void adicionarMusica(String titulo, String artista) {
        Musica novaMusica = new Musica(titulo, artista);
        
        // Se a lista está vazia, a nova música é a primeira
        if (primeira == null) {
            primeira = novaMusica;
            System.out.println("Música '" + titulo + "' adicionada com sucesso!");
            return;
        }
        
        // Percorre até o final da lista
        Musica atual = primeira;
        while (atual.getProxima() != null) {
            atual = atual.getProxima();
        }
        
        // Adiciona a nova música no final
        atual.setProxima(novaMusica);
        System.out.println("Música '" + titulo + "' adicionada com sucesso!");
    }
    
    //Remove uma música da playlist pelo título
    public void removerMusica(String titulo) {
        // Verifica se a lista está vazia
        if (primeira == null) {
            System.out.println("A playlist está vazia!");
            return;
        }
        
        // Se a música a ser removida é a primeira
        if (primeira.getTitulo().equalsIgnoreCase(titulo)) {
            primeira = primeira.getProxima();
            System.out.println("Música '" + titulo + "' removida com sucesso!");
            return;
        }
        
        // Procura a música na lista
        Musica atual = primeira;
        while (atual.getProxima() != null) {
            if (atual.getProxima().getTitulo().equalsIgnoreCase(titulo)) {
                atual.setProxima(atual.getProxima().getProxima());
                System.out.println("Música '" + titulo + "' removida com sucesso!");
                return;
            }
            atual = atual.getProxima();
        }
        
        System.out.println("Música '" + titulo + "' não encontrada na playlist!");
    }
    
    //Busca uma música na playlist pelo título
    public void buscarMusica(String titulo) {
        // Verifica se a lista está vazia
        if (primeira == null) {
            System.out.println("A playlist está vazia!");
            return;
        }
        
        // Percorre a lista procurando a música
        Musica atual = primeira;
        while (atual != null) {
            if (atual.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Música encontrada!");
                System.out.println("Título: " + atual.getTitulo());
                System.out.println("Artista: " + atual.getArtista());
                return;
            }
            atual = atual.getProxima();
        }
        
        System.out.println("Música '" + titulo + "' não encontrada na playlist!");
    }
    
    //Lista todas as músicas da playlist
    public void listarMusicas() {
        // Verifica se a lista está vazia
        if (primeira == null) {
            System.out.println("A playlist está vazia!");
            return;
        }
        
        System.out.println("\n===== PLAYLIST COMPLETA =====");
        Musica atual = primeira;
        int contador = 1;
        
        while (atual != null) {
            System.out.println(contador + ". Título: " + atual.getTitulo() + " | Artista: " + atual.getArtista());
            atual = atual.getProxima();
            contador++;
        }
        System.out.println("=============================\n");
    }
}
