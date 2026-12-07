package Escola;

import Escola.Contador.ContadorDisciplina;
import Escola.Factory.ContadorDisciplinaFactory;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Aluno> turma = List.of(
                new Aluno("Mirian",true,true,true),
                new Aluno("Emerson",true, true, true),
                new Aluno("Valter", true, false,true),
                new Aluno("Carla", false,true,false),
                new Aluno("Lula", false, false, false),
                new Aluno("Bolsonaro", true, true, true)
        );

        for (String materia : List.of("Matemática", "Português", "Biologia")) {
            ContadorDisciplina contador = ContadorDisciplinaFactory.criar(materia);
            contador.contar(turma);
        }

    }
}
