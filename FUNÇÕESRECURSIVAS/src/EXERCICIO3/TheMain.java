//Sequência de Fibonacci
package EXERCICIO3;
import java.util.Scanner;
public class TheMain{
   public static void main(String[] args){
       Scanner sc = new Scanner (System.in);
      
   
       Dados.pegarDados(sc);
       sc.close();
      
     
       int resultado = Calculo.sequenciaFibonacci(Dados.nFibonacci);
      
       System.out.println("O resultado é: " + resultado);
   }
}
