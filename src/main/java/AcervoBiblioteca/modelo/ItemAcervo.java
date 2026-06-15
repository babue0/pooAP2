package AcervoBiblioteca.modelo;

public abstract class ItemAcervo implements Emprestavel {
    protected String titulo;
    protected int codigo;
    protected String situacao;

    public ItemAcervo(String titulo, int codigo) {
        this.titulo = titulo;
        this.codigo = codigo;
        this.situacao = "disponível";
    }

    public abstract String tipo();

    @Override
    public boolean emprestar() {
        if (situacao.equals("disponível")) {
            situacao = "indisponível";
            System.out.println("Item emprestado por 5 dias.");
            return true;
        }
        return false;
    }

    @Override
    public boolean emprestar(int dias) {
        if (situacao.equals("disponível")) {
            situacao = "indisponível";
            System.out.println("Item emprestado por " + dias + " dias.");
            return true;
        }
        return false;
    }

}
