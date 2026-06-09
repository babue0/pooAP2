package SistemaPlaylistMusical.modelo;

public class Musica extends Midia{
    private String artista;

    public Musica(String titulo, int duracao, String artista) {
        super(titulo, duracao);
        this.artista = artista;
    }

    @Override
    public String descricao() {
        return "Musica: " + titulo + " - " + artista;
    }

}
