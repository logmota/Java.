package exercicio2;

//2: VER SE É IMPAR OU PAR
import java.util.Scanner;
public class Tp{
    public static void main (String[] args){
        try (Scanner le = new Scanner(System.in)) {
			do{System.out.println("Bem-vindo ao verificador de impar ou par!");
			System.out.println("Digite um número:");
			double numero = le.nextDouble();
			le.nextLine();
			if(numero % 2 == 0){System.out.println("É par");}
			else if(numero % 2!= 0){System.out.println("É impar!");}
			else{System.out.println("Opa!Algo deu errado!");}
			
			System.out.println("Você deseja continuar a testar?");
			System.out.println("1 Sim   2.Não");
			int option = le.nextInt();
			le.nextLine();
			switch(option){
			    case 1: System.out.println("Certo! Vamos continuar:");
			    break;
			    case 2: System.out.println("Ok! Tchau!");
			    System.exit(0);
			  }
			}while(true);
		}
        } 
}
