import java.util.*;
import java.util.stream.*;

public class ExemploStreamOrdenacaoOptional {
    public static void main(String[] args) {
        List<Produto> produtos = Arrays.asList(
                new Produto("Notebook", 3500.0),
                new Produto("Mouse", 80.0),
                new Produto("Teclado", 120.0),
                new Produto("Monitor", 900.0),
                new Produto("Mouse", 80.0) // Produto duplicado
        );

        List<Produto> produtoOrdenado = produtos.stream()
                .filter(p -> p.getPreco() > 100.0)
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());

        produtoOrdenado.forEach(System.out::println);
        System.out.println();

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o produto a ser buscado: ");
        String nomeBuscado = sc.nextLine();

        Optional<Produto> buscarProduto = produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nomeBuscado))
                .findFirst();

        buscarProduto.ifPresentOrElse(p -> System.out.println("Produto encontrado!\n"+ "Produto: " + p.getNome() + " | Preço: R$ " + p.getPreco())
        , () -> System.out.println("Produto não encontrado!"));

        sc.close();
    }
}
//        Eliminar duplicidades e ordenar por preço decrescente
//        List<Produto> listaOrdenada = produtos.stream()
//                .distinct()
//                .sorted(Comparator.comparingDouble(Produto::getPreco).reversed())
//                .collect(Collectors.toList());
//
//        listaOrdenada.forEach(p -> System.out.println(p.getNome() + " - " + p.getPreco()));
//
//        // Buscar produto pelo nome usando Optional
//        Optional<Produto> produtoBuscado = produtos.stream()
//                .filter(p -> p.getNome().equals("Mouse"))
//                .findFirst();
//
//        produtoBuscado.ifPresent(p -> System.out.println("Produto encontrado: " + p.getNome()));
//
//        Produto produtoOuPadrao = produtoBuscado.orElse(new Produto("Produto Padrão", 0.0));
//        System.out.println("Produto retornado: " + produtoOuPadrao.getNome());