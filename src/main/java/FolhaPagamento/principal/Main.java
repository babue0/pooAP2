package FolhaPagamento.principal;

import FolhaPagamento.modelo.Departamento;
import FolhaPagamento.modelo.Estagiario;
import FolhaPagamento.modelo.Gerente;

public class Main {
    public static void main(String[] args) {

        Departamento departamento = new Departamento("TI");

        Gerente gerente = new Gerente("Carlos", 5000.0, 4);
        Estagiario estagiario = new Estagiario("Mariana", 1200.0, 20);

        departamento.contratar(gerente);
        departamento.contratar(estagiario);

        departamento.listarFuncionarios();

        System.out.println("Folha total: " + departamento.folhaTotal());
    }
}