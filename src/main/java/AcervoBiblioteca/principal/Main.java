package AcervoBiblioteca.principal;

import AcervoBiblioteca.modelo.Biblioteca;
import AcervoBiblioteca.modelo.Livro;
import AcervoBiblioteca.modelo.Revista;

public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        Livro livro = new Livro("Dom Casmurro", 101, "Machado de Assis");
        Revista revista = new Revista("Veja", 102, 2580);

        biblioteca.adicionarItem(livro);
        biblioteca.adicionarItem(revista);

        biblioteca.listarAcervos();

        System.out.println("Total de itens: " + biblioteca.totalItens());
    }
}
