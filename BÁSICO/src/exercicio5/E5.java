//Faça um programa que leia N números reais e armazene-os em um vetor. Em seguida:
//-Imprimir todos os elementos do vetor;
//–Mostrar na tela a soma e a média dos elementos do vetor.
package exercicio5;

import java.util.Scanner;
public class E5{
    public static void main(String[]args){
        try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Digite a quantidade de números: ");
			int totalNum = scanner.nextInt();
			double convertTotalNum = totalNum;
			double[] num = new double[totalNum];
			
			for(int i = 0 ; i < totalNum; i++){
			    System.out.println("Digite o numero " + (i+1) + ": ");
			    num[i] = scanner.nextDouble();
			}
			double media = 0;
			System.out.println("Números: ");
			for(int i = 0; i < totalNum; i ++){
			    System.out.println(num[i]);
			    media = media +num[i];
			}
			media = media/convertTotalNum;
			System.out.println("A média desses números é: " + media);
		}
    }
    
}
