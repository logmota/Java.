package exercicio7;

//7 FAZER UM VERIFICADOR DE QUADRANTES 

import java.util.Scanner;

public class Tp{
    public static void main (String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
			String option;
			
			
			do{
			    do{ System.out.println("Bem-vindo ao verificador de quadrantes do plano cartesiano!" + "\n" + "." + "\n" + "Você deseja continuar?" + "\n" + "1.Sim    2.Não");
			option = scanner.nextLine();
			
			if(option.equalsIgnoreCase("1")){System.out.println("Certo! Vamos continuar!");
			break;}
			else if(option.equalsIgnoreCase("2")){System.out.println("Ok! Tchau!");
			System.exit(0);}
			else{System.out.println("Opa!Eu não entendi, poderia digitar novamente?");} }while(true);
			
			
			System.out.println("Por favor, digite : " + "\n" + "ex: 1 -3 (x primeiro e y depois).");
			        double x = scanner.nextDouble();
			        double y = scanner.nextDouble();
			scanner.nextLine();
			
			        if(x > 0 && y > 0){System.out.println("Q1");} 
			        else if(x < 0 && y > 0){System.out.println("Q2");} 
			        else if(x < 0 && y < 0){System.out.println("Q3");}
			        else if(x > 0 && y < 0){System.out.println("Q4");}
			        else if(x == 0 && y == 0){System.out.println("Origem");}
			        else if(x == 0){System.out.println("Eixo Y");}
			        else if(y == 0){System.out.println("Eixo X");}
			        else{System.out.println("Algo deu errado");}
			        
			 do{System.out.println("Você deseja continuar a ver qual quadrante pertence a coordenadas (x,y)?" + "\n" +"1.Sim   2.Não");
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
