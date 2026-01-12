//Exercício 2: Soma de Números Naturais
//Implemente uma função recursiva para calcular a soma dos primeiros N números naturais.
//CLASSE 1: MAIN
package EXERCICIO2;
import java.util.Scanner;
public class TheMain{
   public static void main(String[] args){
       Scanner sc = new Scanner (System.in);
      
    
       Dados.pegaDados(sc);
       sc.close();
      
    
       int resultado = Calculo.somaNaturais(Dados.n, Dados.m);
       System.out.println("A soma é: " + resultado);
   }
}

