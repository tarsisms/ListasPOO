package lista13.questao01.contas;

import lista13.questao01.exceptions.SaldoInsuficienteException;
import lista13.questao01.exceptions.ValorInvalidoException;
import lista13.questao01.interfaces.Remuneravel;

public class ContaPoupanca extends Conta implements Remuneravel {

    public ContaPoupanca(int numero, String agencia, String nomeCliente, double saldo) {
        super(numero, agencia, nomeCliente, saldo);
    }

    @Override
    public double renderJuros() {
        return super.getSaldo() * 0.005;
    }

    @Override
    public void debitar(double valor) throws ValorInvalidoException, SaldoInsuficienteException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor informado deve ser maior que zero.");
        }

        if (valor > super.getSaldo()) {
            throw new SaldoInsuficienteException("Saldo insuficiente.");
        }

        super.debitar(valor);
    }

    @Override
    public void atualizar() throws ValorInvalidoException {
        super.creditar(this.renderJuros());
    }
}
