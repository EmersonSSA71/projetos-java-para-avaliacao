package Escola.Contador;

import Escola.Aluno;

import java.util.List;

public class ContadorMatematica implements ContadorDisciplina{
    @Override
    public String getDisciplina() {
        return "Matemática";
    }

    @Override
    public void contar(List<Aluno> alunos) {
        long sabem = alunos.stream().filter(Aluno::isSabeMatematica).count();
        long naoSabem = alunos.size() - sabem;
        System.out.printf("[%s] Sabem: %d | Não sabem: %d%n", getDisciplina(), sabem, naoSabem);

    }
}
