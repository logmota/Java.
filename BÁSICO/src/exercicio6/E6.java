//Faça um programa que leia N números inteiros e armazene-os em um vetor.
//Em seguida, mostre na tela todos os números pares, e também a quantidade de números pares.
package exercicio6;

import java.util.Scanner;
public class E6{
    public static void main(String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Digite a quantidade de números inteiros:");
			int numT = scanner.nextInt();
			int[] num = new int[numT];
			int cPar = 0;
			
			for(int i = 0; i < numT; i++){
			 System.out.println("Digite o numero" + (i+1) + ":");
			 num [i] = scanner.nextInt();
			 if(num [i]%2 == 0){cPar = cPar + 1;}
			}

			int [] par = new int[cPar];
			int p = 0;
			for(int i = 0; i < numT; i++){
			    if(num[i]%2 == 0){par[p] = num[i];
			        p++;
			    }
			}
			System.out.println("Os números pares são " + cPar);
			for(int i = 0; i < cPar; i ++){
			    System.out.println(par[i]);
			}
		}
    }
}
