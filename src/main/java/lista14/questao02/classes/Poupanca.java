package lista14.questao02.classes;

import lista14.questao02.exceptions.ValorInvalidoException;

public class Poupanca extends Conta {

    public Poupanca(Cliente cliente, int numero, double taxa, double saldo) {
        super(cliente, numero, taxa, saldo);
    }

    @Override
    public void atualizar() throws ValorInvalidoException {
        super.creditar(super.getSaldo() * super.getTaxa() / 100);
    }
}
