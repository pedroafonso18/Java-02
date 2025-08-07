public class Professor extends Pessoa{
    public Professor() {
        this.email = "";
        this.nome = "";
    }

    public Professor(String email, String nome) {
        this.email = email;
        this.nome = nome;
    }

    @Override
    public void Login() {
        System.out.println("Professor " + this.nome + " logado!");
    }
}