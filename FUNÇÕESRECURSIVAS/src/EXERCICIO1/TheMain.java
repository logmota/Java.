//TP
//Exercício 1: Cálculo do Fatorial
//Implemente uma função recursiva para calcular o fatorial de um número inteiro.
//CORRIGIR
//CLASSE 1: MAIN
package EXERCICIO1;
import java.util.Scanner;
public class TheMain{
   public static void main(String[] args){
       Scanner sc = new Scanner (System.in);
      
       Dados.pegaDados(sc);
       sc.close();
       int resultado = Calculo.fatorialRecursivo(Dados.nFatorial);
       System.out.println("Fatorial: " + resultado);
   }
}
