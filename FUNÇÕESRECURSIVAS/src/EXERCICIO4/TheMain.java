//Exercício 4: Potência de um número
//Implemente uma função recursiva para calcular a potência de um número inteiro.
//CLASSE 1: MAIN
package EXERCICIO4;
import java.util.Scanner;
public class TheMain{
   public static void main(String[] args){
       Scanner sc = new Scanner (System.in);
      
      
       Dados.pegarDados(sc);
       sc.close();
      
   
       int resultado = Calculo.potencia(Dados.base, Dados.expoente);
      
 
       System.out.println("O resultado da potência é: " + resultado);
   }
}


