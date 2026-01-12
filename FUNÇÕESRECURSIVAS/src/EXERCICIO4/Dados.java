//CLASSE 2: DADOS
package EXERCICIO4;
import java.util.Scanner;
public class Dados{
  
  public static int base;
  public static int expoente;
  
  public static void pegarDados(Scanner sc){
      
       System.out.println("Digite o número base:");
       base = sc.nextInt();
      
       System.out.println("Digite o número inteiro para ser a potência/expoente:");
       expoente = sc.nextInt();
  }
}



