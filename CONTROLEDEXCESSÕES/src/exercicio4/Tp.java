//4: PROGRAMA QUE CALCULA QUANTO TEMPO FOI JOGADO (COM AS 24 HORAS: EX: 16 2)
package exercicio4;

import java.util.Scanner;

public class Tp{
    public static void main (String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
			String option;
			double hInicial;
			double hFinal;
			double horasTotal;
			int horas;
			int minutos;
			
			do{
			    do{ System.out.println("Bem-vindo ao contagem de horas jogadas!" + "\n" + "." + "\n" + "Você deseja continuar?" + "\n" + "1.Sim    2.Não");
			option = scanner.nextLine();
			
			if(option.equalsIgnoreCase("1")){System.out.println("Certo! Vamos continuar!");
			break;}
			else if(option.equalsIgnoreCase("2")){System.out.println("Ok! Tchau!");
			System.exit(0);}
			else{System.out.println("Opa!Eu não entendi, poderia digitar novamente?");} }while(true);
			
			
			System.out.println("Por favor, digite a hora inicial e a hora final do seu jogo: " + "\n" + "ex: 22 3");
			hInicial = scanner.nextDouble();
			hFinal = scanner.nextDouble();
			scanner.nextLine();
			    
			    if (hFinal > hInicial){horasTotal = hFinal - hInicial;} 
			    else {horasTotal = (24 - hInicial) + hFinal;}
			    horas = (int) horasTotal;
			    minutos = (int) ((horasTotal - horas) * 60);
			    
      /*double subtracao;
			double soma = hInicial + hFinal;
			if(soma>24){subtracao = -1*(24 - (soma));}
			else{subtracao = 24-soma;}
			    
			    double pegandoResto = subtracao - horas;
			double conversaoMin = pegandoResto*60;
			 int minutos = (int) conversaoMin;*/  
      
			
			do{System.out.println("Segundo meus cálculos, você jogou " + horas + "hora(s) e " + minutos + " minuto(s)." + "\n" + "." + "\n" + "Você deseja continuar a fazer contagem de horas jogadas?" + "\n" +"1.Sim   2.Não");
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
