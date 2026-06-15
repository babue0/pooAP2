package AcervoBiblioteca.modelo;

import java.util.ArrayList;

public class Biblioteca {
    private String nome;
    private ArrayList<ItemAcervo> itemAcervos;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.itemAcervos = new ArrayList<>();
    }

    public void adicionarItem(ItemAcervo item){
        itemAcervos.add(item);
    }

    public int totalItens(){
        return itemAcervos.size();
    }

    public void listarAcervos(){
        for(ItemAcervo itemAcervo : itemAcervos){
            System.out.println(itemAcervo.titulo);
        }
    }
}
