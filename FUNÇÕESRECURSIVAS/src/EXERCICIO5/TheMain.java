//Exercício 5: Inversão de uma string
//Implemente uma função recursiva para inverter uma string. A função deverá retirar espaços, números e símbolos.
//CLASSE 1: MAIN
package EXERCICIO5;
import java.util.Scanner;
public class TheMain{
   public static void main(String[] args){
       Scanner sc = new Scanner (System.in);
      
       Dados.pegarDados(sc);
       sc.close();
      
     
       String textoDigitado = null;
		String resultadoInvertido = Calculo.inversao(textoDigitado);
      
       System.out.println("Texto Invertido: " + resultadoInvertido);
   }
}

