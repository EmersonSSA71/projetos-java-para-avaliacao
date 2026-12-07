package Escola;

public class Aluno {
    private final String nome;
    private final boolean sabeMatematica;
    private final boolean sabeBiologia;
    private final boolean sabePortugues;

    public Aluno(String nome, boolean sabeMatematica, boolean sabeBiologia, boolean sabePortugues) {
        this.nome = nome;
        this.sabeMatematica = sabeMatematica;
        this.sabeBiologia = sabeBiologia;
        this.sabePortugues = sabePortugues;
    }

    public boolean isSabeBiologia() {
        return sabeBiologia;
    }

    public boolean isSabeMatematica() {
        return sabeMatematica;
    }

    public boolean isSabePortugues() {
        return sabePortugues;
    }
}


