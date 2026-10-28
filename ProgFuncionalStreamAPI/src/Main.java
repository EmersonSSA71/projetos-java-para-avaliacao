import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        System.out.println("Primeiro método: ");
        Funcionarios funcionario1 = new Funcionarios(LocalDate.of(1975, 4, 14), 1300.90, "CLT", 51);
        Funcionarios funcionario2 = new Funcionarios(LocalDate.of(1977, 5, 14), 1999.90, "PJ", 49);
        Funcionarios funcionario3 = new Funcionarios(LocalDate.of(1980, 6, 14), 2509.90, "CLT", 46);
        Funcionarios funcionario4 = new Funcionarios(LocalDate.of(1985, 7, 14), 3000.90, "PJ", 41);
        Funcionarios funcionario5 = new Funcionarios(LocalDate.of(2005, 1, 10), 2200.00, "PJ", 21);
        Funcionarios funcionario6 = new Funcionarios(LocalDate.of(2003, 5, 20), 3500.00, "CLT", 23);
        Funcionarios funcionario7 = new Funcionarios(LocalDate.of(1986, 8, 15), 1800.00, "CLT", 20);
        List<Funcionarios> funcionariosList = new ArrayList<>();
        funcionariosList.add(funcionario1);
        funcionariosList.add(funcionario2);
        funcionariosList.add(funcionario3);
        funcionariosList.add(funcionario4);
        funcionariosList.add(funcionario5);
        funcionariosList.add(funcionario6);
        funcionariosList.add(funcionario7);
        funcionariosList.stream().filter(f -> f.getDataNascimento().getYear() >= 1975 && f.getDataNascimento().getYear() <= 1985 &&
                        f.getSalario() <= 3000.00)
                .forEach(System.out::println);
        System.out.println("\nSegundo método: ");
        List<Integer> nInteiros = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        int somarPares = nInteiros.stream().filter(n -> n % 2 == 0).mapToInt(n -> n).sum();
        System.out.println("Soma dos pares: " + somarPares);

        System.out.println("\nTerceiro método: ");
        funcionariosList.stream().filter(f -> f.getTipoDeContrato().equals("CLT") && f.getIdade() < 25 )
                .sorted(Comparator.comparingDouble(Funcionarios::getSalario).reversed()).limit(30)
                .forEach(System.out::println);
    }
}