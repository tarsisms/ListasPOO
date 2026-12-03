package lista15.questao01;

public class Gerente extends Funcionario {

    public Gerente(String matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    @Override
    public void aplicarAumento() {
        double novoSalario = super.getSalarioBase() * 1.20;
        super.setSalarioBase(novoSalario);
    }
}
