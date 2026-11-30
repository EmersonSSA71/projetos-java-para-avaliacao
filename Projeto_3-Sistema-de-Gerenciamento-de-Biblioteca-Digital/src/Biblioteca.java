import Exceptions.LivroIndisponivelException;
import Exceptions.LivroNaoCadastrado;
import Exceptions.LivroNaoExisteException;
import Exceptions.UsuarioNaoCadastrado;
import java.io.BufferedReader;
import java.util.stream.Collectors;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Biblioteca {

    List<Livro> listaLivros = new ArrayList<>();
    private static final String caminhoArquivoDatLivros = "C:\\Users\\Eng_Emerson\\IdeaProjects\\projetos-java-para-avaliacao\\Projeto_3-Sistema-de-Gerenciamento-de-Biblioteca-Digital\\src\\ArquivosUL\\ArquivoLivros.dat";
    List<Usuario> listaUsuario = new ArrayList<>();
    private static final String caminhoArquivoDatUsuarios = "C:\\Users\\Eng_Emerson\\IdeaProjects\\projetos-java-para-avaliacao\\Projeto_3-Sistema-de-Gerenciamento-de-Biblioteca-Digital\\src\\ArquivosUL\\ArquivoUsuario.dat";

    public void cadastroDeLivro (Scanner sc) {
        System.out.println("Executando cadastro de livro...\n");

        //PREENCHIMENTO DA FICHA DE CADASTRO DO LIVRO
        String tituloLivro = lerEntradaString(sc,"Digite o titulo do Livro: ");
        String autorLivro = lerEntradaString(sc,"Digite o autor do Livro: ");
        int anoPublicacao = lerEntradaInt(sc,"Digite o ano de publicação do Livro: ");
        boolean emprestado = false;

        //LIVRO EXISTE?
        boolean verificarExistenciaLivro = listaLivros.stream()
            .anyMatch(l -> l.getTitulo().equalsIgnoreCase(tituloLivro) &&
                    l.getAutor().equalsIgnoreCase(autorLivro) &&
                    l.getAnoPublicacao() == anoPublicacao);
        //SIM
        if (verificarExistenciaLivro) {
        System.out.println("Livro ja cadastrado! Tente novamente...");
        return;
        }
        //NÃO
        salvarLivro(tituloLivro, autorLivro, anoPublicacao, emprestado);
    }

    public void cadastroUsuario (Scanner sc){
        System.out.println("Executando cadastro de usuário...\n");

        //PREENCHIMENTO DA FICHA DE CADASTRO DO USUÁRIO

        String nomeUsuario = lerEntradaString(sc,"Digite o nome do usuário: ");
        String emailUsuario = lerEntradaString(sc,"Digite o e-mail do usuário: ");

        //USUÁRIO EXISTE?
        boolean verificarExistenciaUsuario = listaUsuario.stream()
                .anyMatch(u -> u.getNome().equalsIgnoreCase(nomeUsuario) &&
                        u.getEmail().equalsIgnoreCase(emailUsuario));
        //SIM
        if (verificarExistenciaUsuario) {
            System.out.println("Usuário ja cadastrado! Tente novamente...");
            return;
        }
        //NÃO
        salvarUsuario(nomeUsuario, emailUsuario);
    }

    public void listarLivros(){
        System.out.println("Executando listagem de livros...\n");

        //EXISTE LIVRO?
        //NÃO
        if(listaLivros.isEmpty()){
            throw new LivroNaoCadastrado("Nenhum livro cadastrado ainda!");
        }
        //SIM
        for (Livro listaLivro : listaLivros) {
            System.out.println(listaLivro);
        }
    }

    public void ordenarLivrosPorAno(){
        System.out.println("Executando ordenação de livros por ano (Decrescente)...\n");

        //EXISTE LIVRO?
        //NÃO
        if(listaLivros.isEmpty()){
            System.out.println("Nenhum livro cadastrado para ordenar!");
            return;
        }
        //SIM
        listaLivros = listaLivros.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("Livros ordenados com sucesso!");
    }

    public void buscarLivrosPeloAutor(Scanner sc) {
        System.out.println("Executando busca de livros pelo autor...\n");

        //CAPTAÇÃO DO NOME DA PROCURA
        String nomeDoAutorProcurado = lerEntradaString(sc, "Digite o nome do autor para buscar o livro: ");

        //VERIFICAÇÃO DA BUSCA NEGATIVA (NÃO ENCONTRADO)
        boolean encontrado = false;

        //ENCONTROU?
        System.out.println("--- Livros encontrados do autor(a): " + nomeDoAutorProcurado + " ---");
        //SIM
        for (Livro livro : listaLivros) {
            if (livro.getAutor()
                    .equalsIgnoreCase(nomeDoAutorProcurado)) {
                System.out.println(livro);
                //VERIFICAÇÃO DA BUSCA POSITIVA (ENCONTRADO)
                encontrado = true;
            }
        }
        //NÃO
        if (!encontrado) {
            System.out.println("Nenhum livro encontrado!");
        }
    }

    public void listarUsuarios (){
        System.out.println("Executando listagem de usuários...\n");

        //EXISTE LIVRO?
        //NÃO
        if(listaUsuario.isEmpty()){
            throw new UsuarioNaoCadastrado("Nenhum usuário cadastrado ainda!");
        }
        //SIM
        for (Usuario listaUsuario : listaUsuario) {
            System.out.println(listaUsuario);
        }
    }
    public void emprestimoLivro (Scanner sc){
        System.out.println("Executando empréstimo de livro...\n");

        String emailUsuario = lerEntradaString(sc, "Digite o e-mail do usuário: ");
        boolean usuarioExiste = listaUsuario.stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(emailUsuario));

        if (!usuarioExiste) {
            throw new UsuarioNaoCadastrado("Usuário com e-mail '" + emailUsuario + "' não cadastrado!");
        }

        String tituloLivro = lerEntradaString(sc, "Digite o título do livro: ");
        Livro livroEncontrado = listaLivros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(tituloLivro))
                .findFirst()
                .orElseThrow(() -> new LivroNaoExisteException("Livro '" + tituloLivro + "' não encontrado!"));

        if (livroEncontrado.isEmprestado()) {
            throw new LivroIndisponivelException("O livro '" + livroEncontrado.getTitulo() + "' já está emprestado!");
        }

        livroEncontrado.setEmprestado(true);
        atualizarArquivoLivros();
        System.out.println("\nEmpréstimo realizado com sucesso para " + emailUsuario + "!");

    }
    public void devolucaoLivro (Scanner sc){
        System.out.println("Executando devolução de livro...\n");

        String tituloLivro = lerEntradaString(sc, "Digite o título do livro para devolução: ");
        Livro livroEncontrado = listaLivros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(tituloLivro))
                .findFirst()
                .orElseThrow(() -> new LivroNaoExisteException("Livro '" + tituloLivro + "' não encontrado!"));

        if (!livroEncontrado.isEmprestado()) {
            System.out.println("O livro '" + livroEncontrado.getTitulo() + "' já está disponível na biblioteca.");
            return;
        }

        livroEncontrado.setEmprestado(false);
        atualizarArquivoLivros();
        System.out.println("\nLivro devolvido com sucesso!");
    }

    public void salvarUsuario (String nome, String email){
        Usuario usuarioCadastrado = new Usuario(nome, email);
        listaUsuario.add(usuarioCadastrado);

        //SALVAR EM ARQUIVO .DAT

        try (FileWriter usuario = new FileWriter(caminhoArquivoDatUsuarios, true)) {
            usuario.write(usuarioCadastrado.toArquivoDat() + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Erro ao salvar o usuário em arquivo" + e.getMessage());
            return;
        }
        System.out.println("\nUsuário cadastrado com sucesso!");
    }
    public void salvarLivro (String tituloLivro, String autorLivro, int anoPublicacao, boolean emprestado){
        Livro livroCadastrado = new Livro(tituloLivro, autorLivro, anoPublicacao, emprestado);
        listaLivros.add(livroCadastrado);

        //SALVAR EM ARQUIVO .DAT

        try (FileWriter livros = new FileWriter(caminhoArquivoDatLivros, true)) {
            livros.write(livroCadastrado.toArquivoDat() + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Erro ao salvar o livros em arquivo" + e.getMessage());
            return;
        }

        System.out.println("\nLivro cadastrado com sucesso!");

    }
    public void carregarUsuarios (){

        Path path = Paths.get(caminhoArquivoDatUsuarios);

        if (!Files.exists(path)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String linha;
            while ((linha = reader.readLine()) != null){
                if (linha.isBlank()){
                    continue;
                }
                String[] dados = linha.split(";");
                if (dados.length == 2) {
                    Usuario usuario = new Usuario(dados[0].trim(), dados[1].trim());
                    listaUsuario.add(usuario);
                }
            }
        } catch (IOException e){
            System.out.println("Erro ao carregar usuário: " + e.getMessage());
        }
    }

    public void carregarLivros (){

        Path path = Paths.get(caminhoArquivoDatLivros);

        if (!Files.exists(path)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String linha;
            while ((linha = reader.readLine()) != null){
                if (linha.isBlank()){
                    continue;
                }
                String[] dados = linha.split(";");
                if (dados.length == 4) {
                    String titulo = dados[0].trim();
                    String autor = dados[1].trim();
                    int ano = Integer.parseInt(dados[2].trim());
                    boolean emprestado = Boolean.parseBoolean(dados[3].trim());

                    Livro livros = new Livro(titulo, autor, ano, emprestado);
                    listaLivros.add(livros);
                }
            }
        } catch (IOException | NumberFormatException e){
            System.out.println("Erro ao carregar livros: " + e.getMessage());
        }
    }


























    private String lerEntradaString(Scanner sc, String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine();
    }
    private int lerEntradaInt(Scanner sc, String mensagem) {
        System.out.print(mensagem);
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
    private void atualizarArquivoLivros() {
        try (FileWriter writer = new FileWriter(caminhoArquivoDatLivros, false)) {
            for (Livro livro : listaLivros) {
                writer.write(livro.toArquivoDat() + System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Erro ao atualizar arquivo de livros: " + e.getMessage());
        }
    }
}
