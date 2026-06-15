package AcervoBiblioteca.modelo;

public final class Revista extends ItemAcervo{
    private int edicao;

    public Revista(String titulo, int codigo, int edicao) {
        super(titulo, codigo);
        this.edicao = edicao;
    }

    @Override
    public String tipo(){
        return "Revista";
    }



    @Override
    public boolean emprestar() {
        if (situacao.equals("disponível")) {
            situacao = "indisponível";
            System.out.println("Revista emprestada por 2 dias.");
            return true;
        }
        return false;
    }

}
