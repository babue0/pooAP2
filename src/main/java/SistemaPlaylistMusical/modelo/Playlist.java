package SistemaPlaylistMusical.modelo;

import java.util.ArrayList;

public class Playlist {
     private String nome;
     private ArrayList<Midia> midias;

    public Playlist(String nome) {
        this.nome = nome;
        this.midias = new ArrayList<>();
    }

    public void adicionar(Midia midia){
        midias.add(midia);
    }

    public int duracaoTotal(){
        int total = 0;
        for (Midia midia : midias){
            total += midia.duracao;
        }
        return total;
    }

    public void reproduzirTudo(){
        System.out.println("--- Playlist: " + nome + " ---");
        for (Midia m : midias) {
            System.out.println(m.descricao());
            m.reproduzir();
        }
    }
}

