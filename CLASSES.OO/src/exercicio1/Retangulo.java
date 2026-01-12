//TP Exercício 1
// Classe Retângulo
//Atributos altura e largura Double
//Métodos area(), perimetro() e diagonal() todos double
// C L A S S E 1 / D O C U M E N T O    1
package exercicio1;
import java.util.Scanner;
public class Retangulo{
   public static void main(String[] args){
Scanner sc = new Scanner(System.in);
Dimensoes.dados( sc);
sc.close();
System.out.println("Area: " + Calculos.area());
System.out.println("Perimetro: " + Calculos.perimetro());
System.out.println("Diagonal: " + Calculos.diagonal());
}
}
