//Exercício 2: Conversão de String para Inteiro
//Escreva um programa que recebe uma String do usuário e tenta convertê-la em um número inteiro. Trate a exceção caso a conversão não seja possível.
package exercicio2;

import java.util.Scanner;
import java.lang.NumberFormatException;
public class Ex2TryCatch{
       public static void main (String[] args){
      try (Scanner scanner = new Scanner (System.in)) {
		System.out.println("Digite um número");
		   try{

} catch(NumberFormatException e){ System.out.println("Não foi possível fazer a conversão.");
}
	  }
} 
}

