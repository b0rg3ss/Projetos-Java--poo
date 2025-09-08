public class Biblioteca {
    private Livro[] livros;
    private int contador;

    public Biblioteca(int capacidade){
        livros = new Livro[capacidade];
        contador = 0;
    }

    public void adicionarLivro(Livro livro){
        if(contador < livros.length){
            livros[contador] = livro;
            contador++;
            System.out.println(livro.getTitulo() + " adicionado à biblioteca!");
        } else {
            System.out.println("Não há espaço para mais livros.");
        }
    }

    public void emprestarLivro(String titulo){
        for(int i = 0; i < contador; i++){
            if(livros[i].getTitulo().equals(titulo)){
                livros[i].emprestar();
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }

    public void devolverLivro(String titulo){
        for(int i = 0; i < contador; i++){
            if(livros[i].getTitulo().equals(titulo)){
                livros[i].devolver();
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }

    public void mostrarLivros(){
        System.out.println("=== Livros da Biblioteca ===");
        for(int i = 0; i < contador; i++){
            String status = livros[i].isDisponivel() ? "Disponível" : "Emprestado";
            System.out.println(livros[i].getTitulo() + " - " + status);
        }
        System.out.println("============================");
    }
}
