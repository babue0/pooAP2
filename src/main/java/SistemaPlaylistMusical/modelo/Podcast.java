package SistemaPlaylistMusical.modelo;

public final class Podcast extends Midia{
    private int episodio;

    public Podcast(String titulo, int duracao, int episodio) {
        super(titulo, duracao);
        this.episodio = episodio;
    }

    @Override
    public String descricao(){
        return "Podcast: " + titulo + " - episódio " + episodio;
    }

    @Override
    public int reproduzir(){
        System.out.println("Reproduzindo podcast: " + titulo);
        return duracao;
    }
}
