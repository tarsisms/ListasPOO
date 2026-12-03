package lista15.questao01;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        List<Departamento> listaDepartamentos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        int opc;

        do {
            System.out.println("\n\n--------------------------------------");
            System.out.println("Seleciona a opção desejada ");
            System.out.println("--------------------------------------");
            System.out.println("1 - Cadastrar Departamento");
            System.out.println("2 - Cadastrar Funcionario");
            System.out.println("3 - Aplicar Aumentos p/ Departamento");
            System.out.println("4 - Listar Funcionarios p/ Departamento");
            System.out.println("5 - Listar Departamentos");
            System.out.println("6 - Exibir Folha Pagamento");
            System.out.println("0 - Sair do Sistema");
            System.out.println("--------------------------------------");
            System.out.print("Digite a opc: ");
            opc = scanner.nextInt();

            if (opc == 1) {
                System.out.print("Codigo: ");
                String codigo = scanner.nextLine();

                System.out.print("nome: ");
                String nome = scanner.nextLine();

                System.out.print("sigla: ");
                String sigla = scanner.nextLine();

                Departamento dept = new Departamento(codigo, nome, sigla);
                listaDepartamentos.add(dept);
            }
            if (opc == 2) {
                System.out.print("sigla: ");
                String sigla = scanner.nextLine();

                try {
                    for (Departamento dept : listaDepartamentos) {
                        if (sigla.equals(dept.getSigla())) {
                            System.out.print("Tipo Funcionario: " + "\n1- Gerente" + "\n2- Ass. Adm." + "\n3- Estagiario");

                            int tipoFunc = scanner.nextInt();

                            System.out.print("nome: ");
                            String nome = scanner.nextLine();

                            System.out.print("matricula: ");
                            String matricula = scanner.nextLine();

                            System.out.print("salario: ");
                            double salario = scanner.nextDouble();

                            Funcionario func;
                            if (tipoFunc == 1) {
                                func = new Gerente(matricula, nome, salario);
                            } else if (tipoFunc == 2) {
                                func = new AssAdministrativo(matricula, nome, salario);
                            } else {
                                func = new Estagiario(matricula, nome, salario);
                            }

                            // Opcao 1 - Criar metodo p/ add funcionario em Departamento
                            dept.addFuncionario(func);

                            // Opcao 2
                            // dept.getFuncionarios().add(gerente);
                        }
                    }

                } catch (FuncionarioJaExisteException e) {
                    System.out.println("Voce tentou adicionar um funcionario que ja existe!");
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro inesperado!");
                }
            }

            // Opc 3 - c/ Exception
            if (opc == 10) {
                System.out.print("sigla: ");
                String sigla = scanner.nextLine();

                try {
                    Departamento dept = procurarDepartamento(listaDepartamentos, sigla);
                    dept.aplicarAumentos();
                } catch (DepartamentoNaoEncontradoException e) {
                    System.out.println("Departamento não existe!");
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro!");
                }

                // Opcao s/ Exception
                // for (Departamento dept : listaDepartamentos) {
                //     if (sigla.equals(dept.getSigla())) {
                //         // Opcao 1 - Aplicar aumento a todos os funcionarios do Dept
                //         // for (Funcionario func : dept.getFuncionarios()) {
                //         //     func.aplicarAumento();
                //         // }
                //         // Opcao 2 - Aplicar aumento c/ metodo em Dept
                //         dept.aplicarAumentos();
                //     }
                // }
            }

            if (opc == 3) {
                System.out.print("sigla: ");
                String sigla = scanner.nextLine();

                // Procurar o Departamento
                for (Departamento dept : listaDepartamentos) {
                    if (sigla.equals(dept.getSigla())) {

                        // Opcao 1 - Aplicar aumento a todos os funcionarios do Dept
                        // for (Funcionario func : dept.getFuncionarios()) {
                        //     func.aplicarAumento();
                        // }

                        // Opcao 2 - Aplicar aumento c/ metodo em Dept
                        dept.aplicarAumentos();
                    }
                }
            }

            if (opc == 4) {
                System.out.print("sigla: ");
                String sigla = scanner.nextLine();

                // Procurar o Departamento
                for (Departamento dept : listaDepartamentos) {
                    if (sigla.equals(dept.getSigla())) {

                        // Buscar Funcionarios do Departamento
                        for (Funcionario func : dept.getFuncionarios()) {
                            System.out.println("Nome: " + func.getNome() + " | Salario:" + func.getSalarioBase());
                        }
                    }
                }
            }

            if (opc == 5) {
                System.out.print("sigla: ");
                String sigla = scanner.nextLine();

                // Opc 2 - Buscar Funcionarios do Departamento
                double folhaPgto = 0;
                int totalFuncionarios = 0;

                // Procurar o Departamento
                for (Departamento dept : listaDepartamentos) {
                    if (sigla.equals(dept.getSigla())) {
                        // Opc 1 - Metodo dentro da classe Departamento
                        System.out.println("Departamento: " + sigla);
                        System.out.println("Num de Funcioarios: " + dept.getFuncionarios().size());
                        System.out.println("Total da Folha de Pagamento: " + dept.calcFolhaPagamento());

                        // Opc 2 - Buscar Funcionarios do Departamento
                        // totalFuncionarios = dept.getFuncionarios().size();
                        // folhaPgto = dept.calcFolhaPagamento();
                        // for (Funcionario func : dept.getFuncionarios()) {
                        //     folhaPgto += func.getSalarioBase();
                        // }
                    }
                }
                // Opc 2 - Buscar Funcionarios do Departamento
                // System.out.println("Departamento: " + sigla);
                // System.out.println("Num de Funcioarios: " + totalFuncionarios);
                // System.out.println("Total da Folha de Pagamento: " + folhaPgto);
            }

            if (opc == 6) {
                double valorTotalFolha = 0;

                // Procurar o Departamento
                for (Departamento dept : listaDepartamentos) {
                    System.out.println("Departamento: " + dept.getNome() + " | Sigla: " + dept.getSigla() + "\n");
                    for (Funcionario func : dept.getFuncionarios()) {
                        System.out.println("Nome: " + func.getNome() + " | Salario:" + func.getSalarioBase());
                        valorTotalFolha += func.getSalarioBase();
                    }
                }

                System.out.println("Valor total da folha de pagamento: " + valorTotalFolha);
            }

        } while (opc != 0);

    }

    public static Departamento procurarDepartamento(List<Departamento> lista, String sigla) {
        for (Departamento dept : lista) {
            if (dept.getSigla().equals(sigla)) {
                return dept;
            }
        }

        throw new DepartamentoNaoEncontradoException("Deparatamento nao existe!");
    }

}
