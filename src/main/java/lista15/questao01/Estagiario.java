package lista15.questao01;

public class Estagiario extends Funcionario {
    public Estagiario(String matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    @Override
    public void aplicarAumento() {
        double novoSalario = super.getSalarioBase() * 1.005;
        super.setSalarioBase(novoSalario);
    }

    @Override
    public double getSalarioBase() {
        return super.getSalarioBase() * 0.60;
    }
}
