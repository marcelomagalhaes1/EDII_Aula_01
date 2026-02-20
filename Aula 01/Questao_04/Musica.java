public class Musica {
    private String titulo;
    private String artista;
    private Musica proxima; // Ponteiro para a próxima música na lista
    
    public Musica(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
        this.proxima = null;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getArtista() {
        return artista;
    }
    
    public Musica getProxima() {
        return proxima;
    }
    
    public void setProxima(Musica proxima) {
        this.proxima = proxima;
    }
}
