import java.util.ArrayList;

public class Livraria {
    private ArrayList<Livro> livros;

    public Livraria() {
        this.livros = new ArrayList<Livro>();
    }

    public void inserirLivro(Livro livro) {
        livros.add(livro);
    }

    public void listarLivros() {
        for (var livro : livros) {
            livro.exibirDetalhes();
        }
    }

    public void listarDisponiveis() {
        for (var livro: livros) {
            if (livro.isDisponivel()) {
                livro.exibirDetalhes();
            }
        }
    }

}
