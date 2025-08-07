import java.util.ArrayList;

public class Turma {
    public int id;
    public String nome;
    Professor professor;
    ArrayList<Aluno> alunosMatriculados;

    public Turma() {
        this.id = 0;
        this.nome = "";
        this.professor = new Professor();
        this.alunosMatriculados = new ArrayList<>();
    }

    public void inserirAluno(Aluno aluno) {
        alunosMatriculados.add(aluno);
    }

    public void listarAlunos() {
        for (var aluno : alunosMatriculados) {
            System.out.println("Aluno - NOME: " + aluno.nome);
            System.out.println("Aluno - EMAIL: " + aluno.email);

        }
    }
}
