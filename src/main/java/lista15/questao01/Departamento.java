package lista15.questao01;

import java.util.ArrayList;
import java.util.List;

public class Departamento {

    private String codigo;
    private String nome;
    private String sigla;
    private List<Funcionario> funcionarios;

    public Departamento(String codigo, String nome, String sigla, List<Funcionario> funcionarios) {
        this.codigo = codigo;
        this.nome = nome;
        this.sigla = sigla;
        this.funcionarios = funcionarios;
    }

    public Departamento(String codigo, String nome, String sigla) {
        this.codigo = codigo;
        this.nome = nome;
        this.sigla = sigla;
        this.funcionarios = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public double calcFolhaPagamento() {
        double valorTotalFolha = 0;
        for (Funcionario f : funcionarios) {
            valorTotalFolha += f.getSalarioBase();
        }

        return valorTotalFolha;
    }

    public void aplicarAumentos() {
        for (Funcionario f : funcionarios) {
            f.aplicarAumento();
        }
    }

    public void addFuncionario(Funcionario funcionario) {
        for (Funcionario f : funcionarios) {
            if (funcionario.getMatricula().equals(f.getMatricula())) {
                throw new FuncionarioJaExisteException("O funcionario já foi cadastrado!");
            }
        }

        this.funcionarios.add(funcionario);
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }
}
