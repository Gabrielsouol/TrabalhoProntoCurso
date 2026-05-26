package trabalhoCurso;

import java.util.ArrayList;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Biblioteca {

    private ArrayList<Livro> livros;
    private ArrayList<Aluno> alunos;

    public Biblioteca() {

        livros = new ArrayList<>();
        alunos = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {

        try {

            Connection conn = Conexao.conectar();

            String sql =
            "INSERT INTO livros (titulo, autor, nome, emprestado) VALUES (?, ?, ?, ?)";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getNome());
            stmt.setBoolean(4, false);

            stmt.executeUpdate();

            livros.add(livro);

            System.out.println("Livro cadastrado no MySQL!");

            stmt.close();
            conn.close();

        } catch (Exception e) {

            System.out.println("Erro ao cadastrar livro.");

            e.printStackTrace();
        }
    }

    public void listarLivros() {

        if (livros.isEmpty()) {

            System.out.println("Nenhum livro cadastrado.");

            return;
        }

        for (Livro livro : livros) {

            livro.exibirInfo();
        }
    }

    public void pesquisarLivro(String titulo) {

        for (Livro livro : livros) {

            if (livro.getTitulo().equalsIgnoreCase(titulo)) {

                System.out.println("Livro encontrado:");

                livro.exibirInfo();

                return;
            }
        }

        System.out.println("Livro não encontrado.");
    }

    public void emprestarLivro(String titulo) {

        for (Livro livro : livros) {

            if (livro.getTitulo().equalsIgnoreCase(titulo)) {

                if (!livro.isEmprestado()) {

                    livro.emprestar();

                    System.out.println("Livro emprestado!");

                } else {

                    System.out.println("Livro já está emprestado.");
                }

                return;
            }
        }

        System.out.println("Livro não encontrado.");
    }

    public void devolverLivro(String titulo) {

        for (Livro livro : livros) {

            if (livro.getTitulo().equalsIgnoreCase(titulo)) {

                if (livro.isEmprestado()) {

                    livro.devolver();

                    System.out.println("Livro devolvido!");

                } else {

                    System.out.println("Livro não estava emprestado.");
                }

                return;
            }
        }

        System.out.println("Livro não encontrado.");
    }

    public void cadastrarAluno(Aluno aluno) {

        alunos.add(aluno);

        System.out.println("Aluno cadastrado com sucesso!");
    }

    public void listarAlunos() {

        if (alunos.isEmpty()) {

            System.out.println("Nenhum aluno cadastrado.");

            return;
        }

        for (Aluno aluno : alunos) {

            aluno.exibirAluno();
        }
    }
}