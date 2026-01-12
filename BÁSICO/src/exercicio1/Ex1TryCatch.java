//Exercício 1: Divisão de dois numeros

//Escreva um programa que solicita ao usuário dois números e realiza a divisão do primeiro pelo segundo. Certifique-se de tratar a exceção de dividir por zero.
package exercicio1;

import java.util.Scanner;
public class Ex1TryCatch {
    public static void main (String[] args){
    Scanner scanner = new Scanner(System.in);
     System.out.println("Digite dois número: (número 1)");
double n1 = scanner.nextDouble();
System.out.println("Digite dois número: (número 2)");
double n2 = scanner.nextDouble();
if(n2 == 0){extracted();}

try{ double resultado = n1/n2;
     System.out.println("Resultado:" + resultado);
}
catch(ArithmeticException e){System.out.println("Erro na divisão:" + e.getMessage());}
scanner.close();

}

	private static void extracted() {
		throw new ArithmeticException("(divisão ppr zero não pode ser efetuada)");
	}
}
