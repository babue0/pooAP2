package FolhaPagamento.modelo;

public final class Estagiario extends Funcionario{
    private int cargaHoraria;

    public Estagiario(String nome, double salarioBase, int cargaHoraria) {
        super(nome, salarioBase);
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public double calcularSalario() {
        return (salarioBase / 30.0) * cargaHoraria + calcularBonus();
    }

    @Override
    public double calcularBonus() {
        return salarioBase * 1.0/100;
    }
}
