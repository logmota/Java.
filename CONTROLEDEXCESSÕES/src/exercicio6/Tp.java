package exercicio6;

//6: FAZER UM LEITOR DE INTERVALOS: (0,25) ; (25,50); (50,77); (75,100)
import java.util.Scanner;

public class Tp{
    public static void main (String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
			String option;
			
			
			do{
			    do{ System.out.println("Bem-vindo ao leitor de intervalos!" + "\n" + "." + "\n" + "Você deseja continuar?" + "\n" + "1.Sim    2.Não");
			option = scanner.nextLine();
			
			if(option.equalsIgnoreCase("1")){System.out.println("Certo! Vamos continuar!");
			break;}
			else if(option.equalsIgnoreCase("2")){System.out.println("Ok! Tchau!");
			System.exit(0);}
			else{System.out.println("Opa!Eu não entendi, poderia digitar novamente?");} }while(true);
			
			
			System.out.println("Por favor, digite um número: " + "\n" + "ex: ");
			int numero = scanner.nextInt();
			scanner.nextLine();

			if (numero < 25 && numero >= 0) {
			    System.out.println("O intervalo que " + numero + " está é (0, 25).");
			} else if (numero >= 25 && numero < 50) {
			    System.out.println("O intervalo que " + numero + " está é (25, 50).");
			} else if (numero >= 50 && numero < 75) {
			    System.out.println("O intervalo que " + numero + " está é (50, 75).");
			} else if (numero >= 75 && numero <= 100) {
			    System.out.println("O intervalo que " + numero + " está é (75, 100).");
			} else {
			    System.out.println("O número digitado não corresponde a nenhum intervalo digitado.");
			}
			        
			    
			 do{System.out.println( "Você deseja continuar?" + "\n" +"1.Sim   2.Não");
			 option = scanner.nextLine();
			
			if(option.equalsIgnoreCase("1")){System.out.println("Certo! Vamos continuar!");
			break;}
			else if(option.equalsIgnoreCase("2")){System.out.println("Ok! Tchau!");
			System.exit(0);}
			else{System.out.println("Opa!Eu não entendi, poderia digitar novamente?");}
			}while(true);
			  
			}while(true);
		}
     
        
        
    }
}  
