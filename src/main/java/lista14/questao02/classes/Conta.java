package lista14.questao02.classes;

import lista14.questao02.exceptions.SaldoInsuficienteException;
import lista14.questao02.exceptions.ValorInvalidoException;

public abstract class Conta {

    private Cliente cliente;
    private int numero;
    private double taxa;
    private double saldo;

    public Conta(Cliente cliente, int numero, double taxa, double saldo) {
        this.cliente = cliente;
        this.numero = numero;
        this.taxa = taxa;
        this.saldo = saldo;
    }

    public void creditar(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor informado deve ser maior que zero.");
        }

        this.saldo = this.saldo + valor;
    }

    public void debitar(double valor) throws ValorInvalidoException, SaldoInsuficienteException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor informado deve ser maior que zero.");
        }

        if (valor > this.saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Saldo disponível: R$ " + String.format("%.2f", this.saldo));
        }

        this.saldo = this.saldo - valor;
    }

    public abstract void atualizar() throws ValorInvalidoException, SaldoInsuficienteException;

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }

    public double getSaldo() {
        return saldo;
    }
}
