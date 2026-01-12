// Exercício 1:
// Informações livro (Projeto básico):


package GS; 
public class Livro { 
    public static void main(String[] args) {
    
        LivroDados meuLivro = new LivroDados();

        System.out.println("--- Informações do Livro ---");
        System.out.println("Título: " + meuLivro.getTitulo());
        System.out.println("Autor: " + meuLivro.getAutor());
        System.out.println("Ano de Publicação: " + meuLivro.getAnoPublicacao());
    }
}

