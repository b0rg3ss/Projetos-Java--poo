public class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        if(disponivel){
            disponivel = false;
            System.out.println(titulo + " emprestado com sucesso!");
        } else {
            System.out.println(titulo + " não está disponível para empréstimo.");
        }
    }

    public void devolver() {
        disponivel = true;
        System.out.println(titulo + " devolvido com sucesso!");
    }
}
