package trabalhoCurso;

public class Aluno {

    private String nome;
    private int idade;

    public Aluno(String nome,
                  int idade) {

        this.nome = nome;
        this.idade = idade;
    }

    public void exibirAluno() {

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);

        System.out.println("-------------------");
    }
}