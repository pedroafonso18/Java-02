public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("O Pequeno Príncipe", "Antoine de sant Exuperri", 80, true);
        Livro l2 = new Livro("Harry Potter", "J.K. Rowling", 200, false);

        Livraria livraria = new Livraria();

        livraria.inserirLivro(l1);
        livraria.inserirLivro(l2);

        livraria.listarDisponiveis();

        livraria.listarLivros();

        l1.devolver();

        l2.reservar();

    }
}
