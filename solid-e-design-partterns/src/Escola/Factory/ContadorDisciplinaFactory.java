package Escola.Factory;

import Escola.Contador.ContadorBiologia;
import Escola.Contador.ContadorDisciplina;
import Escola.Contador.ContadorMatematica;
import Escola.Contador.ContadorPortugues;

public class ContadorDisciplinaFactory {

    public static ContadorDisciplina criar(String disciplina){

        if (disciplina == null){
            throw new IllegalArgumentException("Preencha disciplina. Não pode ser nula!");
        }
        return switch (disciplina.trim().toLowerCase()){

    case "matematica", "matemática" -> new ContadorMatematica();
    case "portugues", "português" -> new ContadorPortugues();
    case "biologia" -> new ContadorBiologia();
    default -> throw new IllegalArgumentException("Disciplina não suportada: " + disciplina);

        };
    }
}
