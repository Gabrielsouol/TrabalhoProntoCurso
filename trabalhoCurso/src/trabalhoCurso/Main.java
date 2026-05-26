package trabalhoCurso;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Conexao.conectar();

        Scanner sc = new Scanner(System.in);

        Usuario usuario =
                new Usuario("gabriel", "1234");

        System.out.println("===== LOGIN =====");

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        if (!usuario.fazerLogin(login, senha)) {

            System.out.println("Login inválido.");

            sc.close();

            return;
        }

        Biblioteca biblioteca = new Biblioteca();

        int opcao;

        do {

            System.out.println("\n=== SISTEMA DE BIBLIOTECA ===");

            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("5 - Pesquisar livro");
            System.out.println("6 - Cadastrar aluno");
            System.out.println("7 - Listar alunos");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Título do livro: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor do livro: ");
                    String autor = sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    Livro livro = new Livro(
                            titulo,
                            autor,
                            nome
                    );

                    biblioteca.adicionarLivro(livro);

                    break;

                case 2:

                    biblioteca.listarLivros();

                    break;

                case 3:

                    System.out.print("Digite o título: ");

                    String tituloEmprestimo =
                            sc.nextLine();

                    biblioteca.emprestarLivro(
                            tituloEmprestimo
                    );

                    break;

                case 4:

                    System.out.print("Digite o título: ");

                    String tituloDevolucao =
                            sc.nextLine();

                    biblioteca.devolverLivro(
                            tituloDevolucao
                    );

                    break;

                case 5:

                    System.out.print("Digite o título: ");

                    String tituloPesquisa =
                            sc.nextLine();

                    biblioteca.pesquisarLivro(
                            tituloPesquisa
                    );

                    break;

                case 6:

                    System.out.print("Nome do aluno: ");

                    String nomeAluno =
                            sc.nextLine();

                    System.out.print("Idade: ");

                    int idadeAluno =
                            sc.nextInt();

                    sc.nextLine();

                    Aluno aluno =
                            new Aluno(
                                    nomeAluno,
                                    idadeAluno
                            );

                    biblioteca.cadastrarAluno(aluno);

                    break;

                case 7:

                    biblioteca.listarAlunos();

                    break;

                case 0:

                    System.out.println("Sistema encerrado.");

                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}