package exercicio;

// 1: VER SE É POSITIVO E NEGATIVO
import java.util.Scanner;
public class Tp {
    public static void main (String[] args){
        try (Scanner leia = new Scanner(System.in)) {
			do{
			    System.out.println("Bem-vindo ao verificador de sinal!");
			System.out.println("Digite um número:");
			int numero = leia.nextInt();
			leia.nextLine();
			
			if(numero > 0){System.out.println("É positivo!");}
			else if(numero <0){System.out.println("É negativo!");}
			else if(numero == 0){System.out.println("É zero!");}
			    else{System.out.println("Algo deu errado, tente novamente!");}
			
			System.out.println("Deseja continuar testando números?");
			System.out.println("1.Sim 2.Não");
			int option = leia.nextInt();
			    leia.nextLine();
			switch(option){
			    case 1: System.out.println("Certo! Vamos continuar!");
			    break;
			    case 2: System.out.println("Está bem! Tchau!");
			    System.exit(0);}
			} while(true);
		}
    }
}
