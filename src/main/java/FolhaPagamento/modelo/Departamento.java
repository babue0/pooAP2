package FolhaPagamento.modelo;

import java.util.ArrayList;

public class Departamento {
    private String nome;
    private ArrayList<Funcionario> funcionarios;

    public Departamento(String nome) {
        this.nome = nome;
        this.funcionarios = new ArrayList<>();
    }


    public void contratar(Funcionario funcionario){
        funcionarios.add(funcionario);
    }

    public double folhaTotal(){
        double total = 0;
        for(Funcionario funcionario : funcionarios){
            total += funcionario.calcularSalario();
        }
        return total;
    }

    public void listarFuncionarios(){
        for(Funcionario funcionario : funcionarios){
            System.out.println("Nome: " + funcionario.nome + ". Salario: " + funcionario.calcularSalario());
        }
    }

}
