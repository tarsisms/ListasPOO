package avaliacao01.questao01;

public abstract class Pagamento {

    private String codigo;
    private String nomeCliente;
    private double valorCompra;
    private String dataPagamento;

    public Pagamento(String codigo, String nomeCliente, double valorCompra, String dataPagamento) {
        this.codigo = codigo;
        this.nomeCliente = nomeCliente;
        this.valorCompra = valorCompra;
        this.dataPagamento = dataPagamento;
    }

    // public double calcValorFinal(){
    //     return this.valorCompra;
    // }

    public abstract double calcValorFinal();

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public String getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(String dataPagamento) {
        this.dataPagamento = dataPagamento;
    }
}
