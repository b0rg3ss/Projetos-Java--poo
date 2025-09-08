public class Main {
    public static void main(String[] args) {
        Biblioteca bib = new Biblioteca(5);

        Livro l1 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry");
        Livro l2 = new Livro("1984", "George Orwell");
        Livro l3 = new Livro("Dom Quixote", "Miguel de Cervantes");

        bib.adicionarLivro(l1);
        bib.adicionarLivro(l2);
        bib.adicionarLivro(l3);

        bib.mostrarLivros();

        // Empréstimo
        bib.emprestarLivro("1984");
        bib.mostrarLivros();

        // Devolução
        bib.devolverLivro("1984");
        bib.mostrarLivros();
    }
}