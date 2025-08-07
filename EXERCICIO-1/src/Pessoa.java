public class Pessoa {
    public String nome;
    public String email;

    public Pessoa() {
        this.nome = "";
        this.email = "";
    }

    public Pessoa(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public void Login() {
        System.out.println(this.nome + " Logado com sucesso!");
    }
}
