public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean disponibilidade;

    public Livro() {
        this.titulo = "";
        this.autor = "";
        this.disponibilidade = false;
        this.numeroPaginas = 0;
    }

    public Livro(String titulo, String autor, int numeroPaginas, boolean disponibilidade) {
        this.numeroPaginas = numeroPaginas;
        this.disponibilidade = disponibilidade;
        this.autor = autor;
        this.titulo = titulo;
    }

    public void exibirDetalhes() {
        System.out.println("Autor - " + autor);
        System.out.println("Título - " + titulo);
        System.out.println("Disponibilidade - " + disponibilidade);
        System.out.println("Número de páginas - " +numeroPaginas);
    }

    public void reservar() {
        if (this.disponibilidade) {
            this.disponibilidade = false;
            System.out.println("Livro reservado!");
        } else {
            System.out.println("Livro indisponível.");
        }
    }

    public void devolver() {
        if (this.disponibilidade) {
            System.out.println("O livro não está em sua posse.");
        } else {
            this.disponibilidade = true;
            System.out.println("Obrigado por devolver o livro!");
        }
    }

    public boolean isDisponivel()
    {
        return disponibilidade;
    }
}
