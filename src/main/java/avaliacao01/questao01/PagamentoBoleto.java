package avaliacao01.questao01;

public class PagamentoBoleto extends Pagamento {

    private int qtnDias;

    public PagamentoBoleto(String codigo, String nomeCliente, double valorCompra, String dataPagamento, int qtnDias) {
        super(codigo, nomeCliente, valorCompra, dataPagamento);
        this.qtnDias = qtnDias;
    }

    public int getQtnDias() {
        return qtnDias;
    }

    public void setQtnDias(int qtnDias) {
        this.qtnDias = qtnDias;
    }

    @Override
    public double calcValorFinal() {
        if (qtnDias <= 5) {
            return super.getValorCompra() - (super.getValorCompra() * 0.02);
        } else if (qtnDias <= 10) {
            return super.getValorCompra();
        } else {
            return super.getValorCompra() * 1.02;
        }
    }
}
