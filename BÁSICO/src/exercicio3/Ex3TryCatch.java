//Exercício 3: índice fora dos limites do array 
//Crie um programa que declare um array de inteiros com tamanho fixo e tente acessar um índice fora dos limites do array. Trate a exceção de índice fora dos limites 
package exercicio3;

public class Ex3TryCatch{
     public static void main (String [] args){
 int[] array = new int[3];
 try{ System.out.println(array[4]);}
catch(ArrayIndexOutOfBoundsException e){System.out.println("Esse índice não existe");}
}
}
