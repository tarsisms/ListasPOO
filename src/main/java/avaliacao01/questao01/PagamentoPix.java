package avaliacao01.questao01;

public class PagamentoPix extends Pagamento {

    public PagamentoPix(String codigo, String nomeCliente, double valorCompra, String dataPagamento) {
        super(codigo, nomeCliente, valorCompra, dataPagamento);
    }

    @Override
    public double calcValorFinal() {
        double valorCompra = super.getValorCompra();
        if (valorCompra <= 500) {
            return super.getValorCompra() * 0.97;
        } else {
            return super.getValorCompra() * 0.95;
        }
    }
}
