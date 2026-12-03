package lista15.questao01;

public class FuncionarioJaExisteException extends IllegalArgumentException {

    public FuncionarioJaExisteException() {
    }

    public FuncionarioJaExisteException(String message) {
        super(message);
    }
}
