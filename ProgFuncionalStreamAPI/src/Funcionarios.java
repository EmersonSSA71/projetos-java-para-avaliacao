import java.time.LocalDate;

public class Funcionarios {
    private final LocalDate dataNascimento;
    private final double salario;
    private final String tipoDeContrato;
    private final int idade;

    public Funcionarios(LocalDate dataNascimento, double salario, String tipoDeContrato, int idade) {
        this.dataNascimento = dataNascimento;
        this.salario = salario;
        this.tipoDeContrato = tipoDeContrato;
        this.idade = idade;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public double getSalario() {
        return salario;
    }

    public String getTipoDeContrato() {
        return tipoDeContrato;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return "Tipo de contrato (" + getTipoDeContrato() + ")" + "| Idade (" + getIdade() + ")" + "| " +
                "Data de Nascimento (" + getDataNascimento() + ") | Salario (" + getSalario() + ")";
    }
}
