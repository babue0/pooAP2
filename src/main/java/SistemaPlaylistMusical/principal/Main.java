package SistemaPlaylistMusical.principal;

import SistemaPlaylistMusical.modelo.Musica;
import SistemaPlaylistMusical.modelo.Playlist;
import SistemaPlaylistMusical.modelo.Podcast;

public class Main {
    public static void main(String[] args) {

        Playlist playlist = new Playlist("Minha Playlist");

        Musica musica = new Musica("Bohemian Rhapsody", 354, "Queen");
        Podcast podcast = new Podcast("Café da Manhã", 1800, 42);

        playlist.adicionar(musica);
        playlist.adicionar(podcast);

        playlist.reproduzirTudo();

        System.out.println("Duração total: " + playlist.duracaoTotal() + " segundos");
    }
}
