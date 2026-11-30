import Exceptions.LivroIndisponivelException;
import Exceptions.LivroNaoCadastrado;
import Exceptions.LivroNaoExisteException;
import Exceptions.UsuarioNaoCadastrado;

import java.util.*;

public class Main {

    private static final Biblioteca biblioteca = new Biblioteca();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        biblioteca.carregarUsuarios();
        biblioteca.carregarLivros();

        boolean executando = true;

        Map<Integer, Runnable> menu = acoesMenu();
        while (executando) {
            try{
            exibirTextoMenu();
            int opcao = sc.nextInt();
            sc.nextLine();

            Runnable acao = menu.get(opcao);
            if (acao != null) {
                acao.run();
            } else {
                System.out.println("opção invalida tente novamente");
            }

            }catch (InputMismatchException e) {
                    System.out.println("Digite apenas numeros inteiros para escolher uma opção");
                    sc.nextLine();
                } catch (LivroIndisponivelException | LivroNaoCadastrado | LivroNaoExisteException | UsuarioNaoCadastrado e) {
                    System.out.println("Aviso do sistema: " + e.getMessage());
                }
            finally {
                System.out.println("------------------------------");
            }
        }
    }

    private static Map<Integer, Runnable> acoesMenu() {
        Map<Integer, Runnable> map = new HashMap<>();
        map.put(1, () -> biblioteca.cadastroDeLivro(sc));
        map.put(2, () -> biblioteca.cadastroUsuario(sc));
        map.put(3, biblioteca::listarLivros);
        map.put(4, biblioteca::listarUsuarios);
        map.put(5, () -> biblioteca.buscarLivrosPeloAutor(sc));
        map.put(6, biblioteca::ordenarLivrosPorAno);
        map.put(7, () -> biblioteca.emprestimoLivro(sc));
        map.put(8, () -> biblioteca.devolucaoLivro(sc));
        map.put(0, () -> {
            System.out.println("Saindo do sistema... Até logo!");
            System.exit(0);
        });

        return map;
    }

    public static void exibirTextoMenu() {
        System.out.print("""
                
                BIBLIOTECA DIGITAL
                digite uma opção...
                ------------------------------
                1 - Cadastrar Livro
                2 - Cadastrar Usuario
                3 - Listar Livros
                4 - Listar Usuarios
                5 - Buscar Livro Pelo Autor
                6 - Ordenar Livro Por Ano (Decrescente)
                7 - Emprestar Livro
                8 - Devolver Livro
                0 - Sair do Sistema
                Opção >\s""");
    }
}