package GS;

//classe 2
public class LivroDados {
  private String titulo = "Chapeuzinho Vermelho";
  private String autor = "Charles Perrault";
  private int anoPublicacao = 1697;

  public String getTitulo() {
      return titulo;
  }
  public String getAutor() {
      return autor;
  }
  public int getAnoPublicacao() {
      return anoPublicacao;
  }
  public void setTitulo(String titulo) {
      this.titulo = titulo;
  }
  public void setAutor(String autor) {
      this.autor = autor;
  }
  public void setAnoPublicacao(int anoPublicacao) {
      this.anoPublicacao = anoPublicacao;
  }
}
