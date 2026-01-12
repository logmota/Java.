package exercicio7;

//Faça um programa que leia N números reais e armazene-os em um vetor. Em seguida, 
//mostrar na tela o maior número do vetor (supor não haver empates). Mostrar também 
//a posição do maior elemento, considerando a primeira posição como 0 (zero).

import java.util.Scanner;
public class E7{
    public static void main(String[] args){
        try (Scanner scanner = new Scanner (System.in)) {
			System.out.println("Digite a quantidade de números: ");
			int numT = scanner.nextInt();
			int [] num = new int[numT];
			int maiorN = 0;
			int posicao = 0;
			for(int i = 0; i < numT; i++){
			    System.out.println("Digite o numero " + (i+1) + ":");
			    num[i] = scanner.nextInt();
			    if(num[i] > maiorN){
			        maiorN = num[i];
			        posicao = i+1;
			    }
			}
			System.out.println("Maior valor: " + maiorN);
			    System.out.println("posição: " + posicao);
		}
    }
}

