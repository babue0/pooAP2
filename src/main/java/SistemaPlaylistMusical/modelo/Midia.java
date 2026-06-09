package SistemaPlaylistMusical.modelo;

public abstract class Midia implements Reproduzivel{
    protected String titulo;
    protected int duracao;

    public Midia(String titulo, int duracao) {
        this.titulo = titulo;
        this.duracao = duracao;
    }

    public abstract String descricao();

    @Override
    public int reproduzir() {
        System.out.println("Reproduzindo: " + titulo);
        return duracao;
    }

    @Override
    public int reproduzir(int segundos) {
        if (segundos >= duracao){
            return 0;
        }
        return duracao - segundos;
    }




}
