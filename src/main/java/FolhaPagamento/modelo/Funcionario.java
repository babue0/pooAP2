package FolhaPagamento.modelo;

public abstract class Funcionario implements  Bonificavel{
    protected String nome;
    protected double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    @Override
    public double calcularBonus(){
        return salarioBase * 10.0/100;
    }

    @Override
    public double calcularBonus(double percentual){
        return salarioBase * percentual/100;
    }
}
