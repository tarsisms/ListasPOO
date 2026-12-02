package lista14.questao01;

import lista14.questao01.exceptions.AutorNaoEncontradoException;
import lista14.questao01.exceptions.EditoraNaoEncontradaException;
import lista14.questao01.exceptions.ISBNDuplicadoException;
import lista14.questao01.exceptions.LivroNaoEncontradoException;
import lista14.questao01.classes.Autor;
import lista14.questao01.classes.Editora;
import lista14.questao01.classes.Livro;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Livro> listaLivros = new ArrayList<>();
        int opc;

        do {
            System.out.println("\n\n--------------------------------------");
            System.out.println("Seleciona a opção desejada ");
            System.out.println("--------------------------------------");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Buscar Livro por ISBN");
            System.out.println("3 - Buscar Livros por Editora");
            System.out.println("4 - Buscar Livros por Autor");
            System.out.println("0 - Sair do Sistema");
            System.out.println("--------------------------------------");
            System.out.print("Digite a opc: ");
            opc = scanner.nextInt();

            if (opc == 1) {
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();

                try {
                    for (Livro livro : listaLivros) {
                        if (livro.getIsbn().equals(isbn)) {
                            throw new ISBNDuplicadoException("ISBN " + isbn + " já cadastrado.");
                        }
                    }

                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Ano de edição: ");
                    int anoEdicao = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("--- Dados do Autor ---");
                    System.out.print("Nome: ");
                    String nomeAutor = scanner.nextLine();

                    System.out.print("Nacionalidade: ");
                    String nacionalidade = scanner.nextLine();

                    System.out.print("Data de nascimento (dd/mm/aaaa): ");
                    String dataNascimento = scanner.nextLine();

                    System.out.println("--- Dados da Editora ---");
                    System.out.print("Código: ");
                    int codigo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nomeEditora = scanner.nextLine();

                    System.out.print("País de origem: ");
                    String paisOrigem = scanner.nextLine();

                    System.out.print("Ano de fundação: ");
                    int anoFundacao = scanner.nextInt();
                    scanner.nextLine();

                    Autor autor = new Autor(nomeAutor, nacionalidade, dataNascimento);
                    Editora editora = new Editora(codigo, nomeEditora, paisOrigem, anoFundacao);
                    listaLivros.add(new Livro(isbn, titulo, anoEdicao, autor, editora));

                    System.out.println("Livro cadastrado com sucesso!");
                } catch (ISBNDuplicadoException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 2) {
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();

                try {
                    boolean encontrou = false;
                    for (Livro livro : listaLivros) {
                        if (livro.getIsbn().equals(isbn)) {
                            encontrou = true;
                            System.out.println("Título: " + livro.getTitulo()
                                    + " | Autor: " + livro.getAutor().getNome()
                                    + " | Editora: " + livro.getEditora().getNome());
                            break;
                        }
                    }

                    if (!encontrou) {
                        throw new LivroNaoEncontradoException("Livro com ISBN " + isbn + " não encontrado.");
                    }
                } catch (LivroNaoEncontradoException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 3) {
                System.out.print("Nome da editora: ");
                String nomeEditora = scanner.nextLine();

                try {
                    boolean encontrou = false;
                    for (Livro livro : listaLivros) {
                        if (livro.getEditora().getNome().equalsIgnoreCase(nomeEditora)) {
                            encontrou = true;
                            System.out.println("Título: " + livro.getTitulo()
                                    + " | Autor: " + livro.getAutor().getNome()
                                    + " | Editora: " + livro.getEditora().getNome());
                        }
                    }

                    if (!encontrou) {
                        throw new EditoraNaoEncontradaException("Editora " + nomeEditora + " não registrada na biblioteca.");
                    }
                } catch (EditoraNaoEncontradaException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

            if (opc == 4) {
                System.out.print("Nome do autor: ");
                String nomeAutor = scanner.nextLine();

                try {
                    boolean encontrou = false;
                    for (Livro livro : listaLivros) {
                        if (livro.getAutor().getNome().equalsIgnoreCase(nomeAutor)) {
                            encontrou = true;
                            System.out.println("Título: " + livro.getTitulo()
                                    + " | Autor: " + livro.getAutor().getNome()
                                    + " | Editora: " + livro.getEditora().getNome());
                        }
                    }

                    if (!encontrou) {
                        throw new AutorNaoEncontradoException("Autor " + nomeAutor + " não registrado na biblioteca.");
                    }
                } catch (AutorNaoEncontradoException e) {
                    System.out.println("A operação não pode ser realizada: " + e.getMessage());
                }
            }

        } while (opc != 0);
    }
}
