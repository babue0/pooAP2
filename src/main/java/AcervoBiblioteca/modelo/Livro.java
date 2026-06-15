package AcervoBiblioteca.modelo;

public class Livro extends ItemAcervo {
    private String autor;

    public Livro(String titulo, int codigo, String autor) {
        super(titulo, codigo);
        this.autor = autor;
    }

    @Override
    public String tipo(){
        return "Livro";
    }

}
