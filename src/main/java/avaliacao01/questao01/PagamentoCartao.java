package avaliacao01.questao01;

public class PagamentoCartao extends Pagamento {

    private int numParcela;

    public PagamentoCartao(String codigo, String nomeCliente, double valorCompra, String dataPagamento, int numParcela) {
        super(codigo, nomeCliente, valorCompra, dataPagamento);
        this.numParcela = numParcela;
    }

    public int getNumParcela() {
        return numParcela;
    }

    public void setNumParcela(int numParcela) {
        this.numParcela = numParcela;
    }

    @Override
    public double calcValorFinal() {
        if (this.numParcela == 1) {
            return super.getValorCompra();
        }

        if (numParcela >= 2 && numParcela <= 6) {
            // Exemplo 01
            // return super.getValorCompra() + (super.getValorCompra() * 0.05);

            // Exemplo 02
            return super.getValorCompra() * 1.05;
        }


        if (numParcela >= 7 && numParcela <= 12) {
            return super.getValorCompra() * 1.10;
        }

        return 0;
    }
}
