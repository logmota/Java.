package exercicio3;

//3: VER SE É MÚLTIPLO OU NÃO (EM ORDEM CRESCENTE OU NÃO)
import java.util.Scanner;
public class Tp{
    public static void main(String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
			do{
			  System.out.println("Bem-Vindo ao verificador de números" + "\n" + "Por favor, digite o primeiro numero para começarmos:");
			int n1 = scanner.nextInt();
			scanner.nextLine();
			System.out.println("Agora, digite o segundo número para fazer a comparação:");
			int n2 = scanner.nextInt();
			scanner.nextLine();
			      if(n1 % n2 == 0 || n2 % n1 == 0  ){System.out.println(n1 + " e " + n2 + " são multiplos:");}
			else if(n1 % n2 != 0 || n2 % n1 != 0 ){System.out.println(n1 + " e " + n2 + " não são multiplos");}
			    else{System.out.println("Opa, algo deu errado! Tente novamente!");}
			    
			    System.out.println("Você deseja continuar a verificar?" + "\n" + "1.Sim    2.Não");
			int option = scanner.nextInt();
			switch(option){
			    case 1: System.out.println("Ok! Vamos lá!");
			    break;
			    case 2: System.out.println("Está bem! Tchau!");
			    System.exit(0);  
			}
			}while(true);
		}
    }
}

