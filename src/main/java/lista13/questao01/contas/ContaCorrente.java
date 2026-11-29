package lista13.questao01.contas;

import lista13.questao01.exceptions.SaldoInsuficienteException;
import lista13.questao01.exceptions.ValorInvalidoException;
import lista13.questao01.interfaces.CobraTarifa;
import lista13.questao01.interfaces.PossuiLimite;
import lista13.questao01.interfaces.Tributavel;

public class ContaCorrente extends Conta implements Tributavel, PossuiLimite, CobraTarifa {

    public ContaCorrente(int numero, String agencia, String nomeCliente, double saldo) {
        super(numero, agencia, nomeCliente, saldo);
    }

    @Override
    public double calcularImposto() {
        return super.getSaldo() * 0.01;
    }

    @Override
    public double saldoDisponivel() {
        return super.getSaldo() + (super.getSaldo() * 0.20);
    }

    @Override
    public double calcularTarifa(double valor) {
        return valor * 0.01;
    }

    @Override
    public void debitar(double valor) throws ValorInvalidoException, SaldoInsuficienteException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor informado deve ser maior que zero.");
        }

        double valorTotal = valor + this.calcularTarifa(valor);

        if (valorTotal > this.saldoDisponivel()) {
            throw new SaldoInsuficienteException("Saldo insuficiente.");
        }

        super.debitar(valorTotal);
    }

    @Override
    public void atualizar() throws ValorInvalidoException, SaldoInsuficienteException {
        super.debitar(this.calcularImposto());
    }
}
