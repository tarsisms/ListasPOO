package avaliacao01.questao01;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Pagamento> listaPagamentos = new ArrayList<>();
        int opc;

        do {
            System.out.print("Digite a opc: ");
            opc = scanner.nextInt();

            if (opc == 1) {
                System.out.print("Digite o tipo pgto: ");
                int tipoPgto = scanner.nextInt();

                System.out.print("Codigo: ");
                String codigo = scanner.next();

                System.out.print("Nome Cliente: ");
                String nomeCliente = scanner.next();

                System.out.print("Valor: ");
                double valorCompra = scanner.nextDouble();

                System.out.print("Data Compra: ");
                String dataPgto = scanner.next();

                if (tipoPgto == 1) {
                    System.out.print("Num Parcelas: ");
                    int numParcelas = scanner.nextInt();

                    PagamentoCartao pgtoCartao = new PagamentoCartao(codigo, nomeCliente, valorCompra, dataPgto, numParcelas);
                    listaPagamentos.add(pgtoCartao);
                } else if (tipoPgto == 2) {
                    System.out.print("Num Dias: ");
                    int numDias = scanner.nextInt();

                    PagamentoBoleto pgtoBoleto = new PagamentoBoleto(codigo, nomeCliente, valorCompra, dataPgto, numDias);
                    listaPagamentos.add(pgtoBoleto);
                } else {
                    PagamentoPix pgtoPix = new PagamentoPix(codigo, nomeCliente, valorCompra, dataPgto);
                    listaPagamentos.add(pgtoPix);
                }
            }

            if (opc == 2) {
                // Exemplo For Each
                // for (Pagamento pgto : listaPagamentos) { }

                // Exemplo For
                for (int i = 0; i < listaPagamentos.size(); i++) {
                    // Array
                    // Pagamento pgto = listaPagamentos[i];

                    // ArrayList
                    Pagamento pgto = listaPagamentos.get(i);
                    System.out.println("Codigo: " + pgto.getCodigo() + " | Nome: " + pgto.getNomeCliente() + " | Valor Final: " + pgto.calcValorFinal());
                }
            }

            if (opc == 3) {
                System.out.print("Nome Cliente: ");
                String nomeCliente = scanner.next();

                for (Pagamento pgto : listaPagamentos) {
                    if (pgto.getNomeCliente().equals(nomeCliente)) {
                        System.out.println("Codigo: " + pgto.getCodigo() + " | Nome: " + pgto.getNomeCliente() + " | Valor Final: " + pgto.calcValorFinal());
                    }
                }
            }

            if (opc == 4) {
                Pagamento maiorPgto = listaPagamentos.get(0);

                for (int i = 0; i < listaPagamentos.size(); i++) {
                    Pagamento pgto = listaPagamentos.get(i);

                    if (maiorPgto.calcValorFinal() < pgto.calcValorFinal()) {
                        maiorPgto = pgto;
                    }
                }

                System.out.println("Codigo: " + maiorPgto.getCodigo() + " | Nome: " + maiorPgto.getNomeCliente() + " | Valor Final: " + maiorPgto.calcValorFinal());
            }

            if (opc == 5) {
                String maiorNomeCliente = listaPagamentos.get(0).getNomeCliente();
                double maiorValor = listaPagamentos.get(0).calcValorFinal();

                for (int i = 0; i < listaPagamentos.size(); i++) {
                    Pagamento pgtoi = listaPagamentos.get(i);
                    double somaValor = 0;

                    for (int j = 0; j < listaPagamentos.size(); j++) {
                        Pagamento pgtoj = listaPagamentos.get(i);

                        if (pgtoi.getNomeCliente().equals(pgtoj.getNomeCliente())) {
                            somaValor += pgtoj.calcValorFinal();
                        }
                    }

                    if (maiorValor < somaValor) {
                        maiorNomeCliente = pgtoi.getNomeCliente();
                        maiorValor = somaValor;
                    }
                }

                System.out.println("Nome: " + maiorNomeCliente + " | Valor Final: " + maiorValor);
            }

        } while (opc != 0);


    }

}
