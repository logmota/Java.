package EXERCICIO5;
import java.util.Scanner;
public class Dados{
  
  public static String textoDigitado;
  
  public static void pegarDados(Scanner sc){
      
       System.out.println("Digite algo para ser invertido:");
       textoDigitado = sc.nextLine();
  }
}


