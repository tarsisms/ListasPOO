package lista14.questao02.classes;

import lista14.questao02.exceptions.SaldoInsuficienteException;
import lista14.questao02.exceptions.ValorInvalidoException;

public class ContaCorrente extends Conta {

    public ContaCorrente(Cliente cliente, int numero, double taxa, double saldo) {
        super(cliente, numero, taxa, saldo);
    }

    @Override
    public void atualizar() throws ValorInvalidoException, SaldoInsuficienteException {
        super.debitar(super.getTaxa());
    }
}
