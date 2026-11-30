package Exceptions;

public class LivroNaoCadastrado extends RuntimeException {
    public LivroNaoCadastrado(String message) {
        super(message);
    }
}
