//CLASSE 3: CÁLCULOS
package EXERCICIO5;
public class Calculo{
  
   public static String limparString(String texto) {
      
       return texto.replaceAll(" ", "");
   }
    public static String inversao(String textoLimpo){
      
       if (textoLimpo.isEmpty() || textoLimpo.length() == 1) {
           return textoLimpo;
       }
      
       String primeiraLetra = String.valueOf(textoLimpo.charAt(0));
       String subString = textoLimpo.substring(1);
      
       return inversao(subString) + primeiraLetra;
   }
}
