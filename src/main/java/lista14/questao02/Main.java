package lista14.questao02;

import lista14.questao02.classes.Cliente;
import lista14.questao02.classes.Conta;
import lista14.questao02.classes.ContaCorrente;
import lista14.questao02.classes.Poupanca;
import lista14.questao02.exceptions.ContaJaExistenteException;
import lista14.questao02.exceptions.ContaNaoEncontradaException;
import lista14.questao02.exceptions.SaldoInsuficienteException;
import lista14.questao02.exceptions.ValorInvalidoException;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Conta> listaContas = new ArrayList<>();
        int opc;

        do {
            System.out.println("\n\n--------------------------------------");
            System.out.println("Seleciona a opção desejada ");
            System.out.println("--------------------------------------");
            System.out.println("1 - Cadastrar nova conta");
            System.out.println("2 - Realizar Saque");
            System.out.println("3 - Realizar um Depósito");
            System.out.println("4 - Transferir valores entre duas contas");
            System.out.println("5 - Atualizar todas as contas");
            System.out.println("0 - Sair");
            System.out.println("--------------------------------------");
            System.out.print("Digite a opc: ");
            opc = scanner.nextInt();

            if (opc == 1) {
                try {
                    System.out.println("1 - Corrente | 2 - Poupança");
                    System.out.print("Tipo da conta: ");
                    int tipoConta = scanner.nextInt();

                    System.out.print("Num da Conta: ");
                    int numero = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("CPF do cliente: ");
                    String cpf = scanner.nextLine();

                    System.out.print("Nome do cliente: ");
                    String nome = scanner.nextLine();

                    System.out.print("E-mail do cliente: ");
                    String email = scanner.nextLine();

                    System.out.print("Saldo inicial: ");
                    double saldo = scanner.nextDouble();

                    for (Conta conta : listaContas) {
                        if (conta.getNumero() == numero) {
                            throw new ContaJaExistenteException("Conta " + numero + " já existente.");
                        }
                    }

                    Cliente cliente = new Cliente(cpf, nome, email);

                    if (tipoConta == 1) {
                        System.out.print("Taxa de manutenção (R$): ");
                        double taxa = scanner.nextDouble();
                        listaContas.add(new ContaCorrente(cliente, numero, taxa, saldo));
                    } else {
                        System.out.print("Taxa de rendimento (%): ");
                        double taxa = scanner.nextDouble();
                        listaContas.add(new Poupanca(cliente, numero, taxa, saldo));
                    }

                    System.out.println("Conta cadastrada com sucesso!");
                } catch (ContaJaExistenteException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 2) {
                System.out.print("Numero da conta: ");
                int numero = scanner.nextInt();

                System.out.print("Valor: ");
                double valor = scanner.nextDouble();

                try {
                    boolean encontrou = false;
                    for (Conta conta : listaContas) {
                        if (conta.getNumero() == numero) {
                            encontrou = true;
                            conta.debitar(valor);
                            System.out.println("Saque realizado com sucesso. Novo saldo: " + String.format("%.2f", conta.getSaldo()));
                            break;
                        }
                    }

                    if (!encontrou) {
                        throw new ContaNaoEncontradaException("Conta " + numero + " não encontrada.");
                    }
                } catch (ContaNaoEncontradaException | ValorInvalidoException | SaldoInsuficienteException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 3) {
                System.out.print("Numero da conta: ");
                int numero = scanner.nextInt();

                System.out.print("Valor: ");
                double valor = scanner.nextDouble();

                try {
                    boolean encontrou = false;
                    for (Conta conta : listaContas) {
                        if (conta.getNumero() == numero) {
                            encontrou = true;
                            conta.creditar(valor);
                            System.out.println("Depósito realizado! Novo saldo: " + String.format("%.2f", conta.getSaldo()));
                            break;
                        }
                    }

                    if (!encontrou) {
                        throw new ContaNaoEncontradaException("Conta " + numero + " não encontrada.");
                    }
                } catch (ContaNaoEncontradaException | ValorInvalidoException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 4) {
                System.out.print("Numero da conta de origem: ");
                int numeroOrigem = scanner.nextInt();

                System.out.print("Numero da conta de destino: ");
                int numeroDestino = scanner.nextInt();

                System.out.print("Valor: ");
                double valor = scanner.nextDouble();

                try {
                    Conta origem = null;
                    Conta destino = null;
                    for (Conta conta : listaContas) {
                        if (conta.getNumero() == numeroOrigem) {
                            origem = conta;
                        }
                        if (conta.getNumero() == numeroDestino) {
                            destino = conta;
                        }
                    }

                    if (origem == null) {
                        throw new ContaNaoEncontradaException("Conta de origem " + numeroOrigem + " não encontrada.");
                    }
                    if (destino == null) {
                        throw new ContaNaoEncontradaException("Conta de destino " + numeroDestino + " não encontrada.");
                    }

                    origem.debitar(valor);
                    destino.creditar(valor);

                    System.out.println("Transferência realizada com sucesso!");
                    System.out.println("Saldo origem: " + String.format("%.2f", origem.getSaldo())
                            + " | Saldo destino: " + String.format("%.2f", destino.getSaldo()));
                } catch (ContaNaoEncontradaException | ValorInvalidoException | SaldoInsuficienteException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 5) {
                for (Conta conta : listaContas) {
                    try {
                        conta.atualizar();
                        System.out.println("Conta " + conta.getNumero() + " atualizada com sucesso. Novo saldo: " + String.format("%.2f", conta.getSaldo()));
                    } catch (ValorInvalidoException | SaldoInsuficienteException e) {
                        System.out.println("A conta " + conta.getNumero() + " não pode ser atualizada. | Motivo: " + e.getMessage());
                    }
                }
            }

        } while (opc != 0);
    }
}
