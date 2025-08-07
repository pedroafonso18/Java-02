public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("joao@gmail.com", "João");
        Professor professor = new Professor("professor@gmail.com", "Professor");
        Turma turma = new Turma();
        turma.id = 1;
        turma.professor = professor;
        turma.nome = "202";
        turma.inserirAluno(aluno);
        turma.listarAlunos();
        turma.inserirAluno(new Aluno("abc", "def"));
        turma.listarAlunos();
    }
}
