//C L A S S E 2/ Dados
package exercicio2;
import java.util.Scanner;
public class Dados {
   public static String nome;
   public static double horaTrabalhada;
   public static double ganhoPorHora;
   public static double descontoS;
        public static void pegarDados (Scanner scn){
System.out.println("Nome do empregado:");
 nome = scn.nextLine();
scn.nextLine();
System.out.println("Digite quantidade de horas trabalhadas por mês:");
 horaTrabalhada = scn.nextDouble();
System.out.println("Digite o valor hora: ");
ganhoPorHora = scn.nextDouble();
System.out.println("Escreva o desconto");
 descontoS = scn.nextDouble();
}
}


