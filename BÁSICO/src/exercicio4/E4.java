//Faça um programa que leia um número N (máximo = 10) e depois N números inteiros e armazene-os em um vetor. 
//Em seguida, mostrar na tela todos os números negativos lidos.
package exercicio4;

import java.util.Scanner;
public class E4{
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite quantos números você quer digitar: ");
        int quantidadeNum = scanner.nextInt();
        int [] numVerificador = new int[quantidadeNum];
        for(int i = 0; i < quantidadeNum; i++){
            System.out.println("Digite um número: ");
            numVerificador[i] = scanner.nextInt();
        }
        System.out.println("Os números negativos são:");
        for(int i = 0; i < quantidadeNum; i++){
            if(numVerificador[i] < 0){System.out.println(numVerificador[i]);}
            else{continue;}
        }
        scanner.close();     
    }
}
