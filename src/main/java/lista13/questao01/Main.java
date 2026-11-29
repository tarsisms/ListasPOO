package lista13.questao01;

import lista13.questao01.contas.*;
import lista13.questao01.exceptions.ContaJaExistenteException;
import lista13.questao01.exceptions.ContaNaoEncontradaException;
import lista13.questao01.exceptions.SaldoInsuficienteException;
import lista13.questao01.exceptions.ValorInvalidoException;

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
            System.out.println("1 - Abrir conta");
            System.out.println("2 - Creditar");
            System.out.println("3 - Debitar");
            System.out.println("4 - Exibir informações da conta");
            System.out.println("5 - Atualizar todas as contas");
            System.out.println("0 - Sair");
            System.out.println("--------------------------------------");
            System.out.print("Digite a opc: ");
            opc = scanner.nextInt();

            if (opc == 1) {
                System.out.println("1 - Corrente | 2 - Poupança | 3 - Investimento | 4 - Empresarial | 5 - Renda Fixa");
                System.out.print("Tipo da conta: ");
                int tipoConta = scanner.nextInt();

                System.out.print("Num da Conta: ");
                int numero = scanner.nextInt();

                System.out.print("Agencia: ");
                String agencia = scanner.next();

                System.out.print("Nome Cliente: ");
                String nomeCliente = scanner.next();

                System.out.print("Saldo inicial: ");
                double saldo = scanner.nextDouble();

                try {

                    for (Conta conta : listaContas) {
                        if (conta.getNumero() == numero) {
                            throw new ContaJaExistenteException("Conta " + numero + " já existente.");
                        }
                    }

                    if (tipoConta == 1) {
                        listaContas.add(new ContaCorrente(numero, agencia, nomeCliente, saldo));
                    } else if (tipoConta == 2) {
                        listaContas.add(new ContaPoupanca(numero, agencia, nomeCliente, saldo));
                    } else if (tipoConta == 3) {
                        listaContas.add(new ContaInvestimento(numero, agencia, nomeCliente, saldo));
                    } else if (tipoConta == 4) {
                        listaContas.add(new ContaEmpresarial(numero, agencia, nomeCliente, saldo));
                    } else {
                        listaContas.add(new ContaRendaFixa(numero, agencia, nomeCliente, saldo));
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
                            conta.creditar(valor);
                            System.out.println("Crédito realizado! Novo saldo: " + String.format("%.2f", conta.getSaldo()));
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
                            conta.debitar(valor);
                            System.out.println("Saque realizado com sucesso. Novo saldo: " + String.format("%.2f", conta.getSaldo()));
                            break;
                        }
                    }

                    if (!encontrou) {
                        throw new ContaNaoEncontradaException("Conta " + numero + " não encontrada.");
                    }
                } catch (ContaNaoEncontradaException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                } catch (ValorInvalidoException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                } catch (SaldoInsuficienteException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 4) {
                System.out.print("Numero da conta: ");
                int numero = scanner.nextInt();

                try {
                    boolean encontrou = false;
                    for (Conta conta : listaContas) {
                        if (conta.getNumero() == numero) {
                            encontrou = true;
                            System.out.println("Tipo: " + conta.getClass().getSimpleName()
                                    + " | Numero: " + conta.getNumero()
                                    + " | Agencia: " + conta.getAgencia()
                                    + " | Cliente: " + conta.getNomeCliente()
                                    + " | Saldo: " + String.format("%.2f", conta.getSaldo()));
                            break;
                        }
                    }

                    if (!encontrou) {
                        throw new ContaNaoEncontradaException("Conta " + numero + " não encontrada.");
                    }

                } catch (ContaNaoEncontradaException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 5) {
                for (Conta conta : listaContas) {
                    try {
                        conta.atualizar();
                        System.out.println("Conta " + conta.getNumero() + " atualizada com sucesso.");
                    } catch (ValorInvalidoException | SaldoInsuficienteException e) {
                        System.out.println("A conta " + conta.getNumero() + " não pode ser atualizada. | Motivo: " + e.getMessage());
                    }
                }
            }

        } while (opc != 0);
    }
}
