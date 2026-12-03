package lista15.questao01;

public class AssAdministrativo extends Funcionario {
    public AssAdministrativo(String matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    @Override
    public void aplicarAumento() {
        double novoSalario = super.getSalarioBase() * 1.05;
        super.setSalarioBase(novoSalario);
    }
}
