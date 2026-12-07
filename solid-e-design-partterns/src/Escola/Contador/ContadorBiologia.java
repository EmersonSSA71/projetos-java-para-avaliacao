package Escola.Contador;
import Escola.Aluno;

import java.util.List;

public class ContadorBiologia implements ContadorDisciplina{
    @Override
    public String getDisciplina() {
        return "Biologia";
    }

    @Override
    public void contar(List<Aluno> alunos) {

        long sabem = alunos.stream().filter(Aluno::isSabeBiologia).count();
        long naoSabem = alunos.size() - sabem;
        System.out.printf("[%s] Sabem: %d | Não sabem: %d%n", getDisciplina(), sabem, naoSabem);

    }
}
