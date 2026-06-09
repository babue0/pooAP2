package FolhaPagamento.modelo;

public class Gerente extends Funcionario{
    private int equipe;

    public Gerente(String nome, double salarioBase, int equipe) {
        super(nome, salarioBase);
        this.equipe = equipe;
    }

    @Override
    public double calcularSalario(){
        return salarioBase + calcularBonus() + (100.0 * equipe);
    }
}
