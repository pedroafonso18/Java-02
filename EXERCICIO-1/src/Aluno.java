public class Aluno extends Pessoa{
    public Aluno() {
        this.email = "";
        this.nome = "";
    }

    public Aluno(String email, String nome) {
        this.email = email;
        this.nome = nome;
    }

    @Override
    public void Login() {
        System.out.println("Aluno " + this.nome + " logado!");
    }
}