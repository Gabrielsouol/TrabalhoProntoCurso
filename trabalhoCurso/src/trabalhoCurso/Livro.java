package trabalhoCurso;

public class Livro {

    private String titulo;
    private String autor;
    private String nome;

    private boolean emprestado;

    public Livro(String titulo,
                 String autor,
                 String nome) {

        this.titulo = titulo;
        this.autor = autor;
        this.nome = nome;

        this.emprestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getNome() {
        return nome;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public void emprestar() {
        emprestado = true;
    }

    public void devolver() {
        emprestado = false;
    }

    public void exibirInfo() {

        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Nome: " + nome);

        if (emprestado) {

            System.out.println("Status: Emprestado");

        } else {

            System.out.println("Status: Disponível");
        }

        System.out.println("-------------------");
    }
}