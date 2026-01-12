//5:FAZER UMA MINI LANCHONETE COM ESTOQUE E MOSTRAR QUANTO QUE A PESSOA TEM QUE PAGAR
package exercicio5;

import java.util.Scanner;
import java.util.ArrayList;

public class Tp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
			String option;
			String[][] itens = {
			    {"Cachorro Quente", "1", "4.00", "50"},
			    {"X-salada", "2", "4.50", "50"},
			    {"X-Bacon", "3", "5.00", "50"},
			    {"Torrada Simples", "4", "2.00", "50"},
			    {"Refrigerante", "5", "1.50", "50"}
			};
			ArrayList<String> carrinho = new ArrayList<>();
			double soma = 0.0;

			do {
			    do {
			        System.out.println("Bem-vindo a Mini Lanchonete!" + "\n" + "." + "\n" + "Você deseja continuar?" + "\n" + "1.Sim    2.Não");
			        option = scanner.nextLine();

			        if (option.equalsIgnoreCase("1")) {
			            System.out.println("Certo! Vamos continuar!");
			            break;
			        } else if (option.equalsIgnoreCase("2")) {
			            System.out.println("Ok! Tchau!");
			            System.exit(0);
			        } else {
			            System.out.println("Opa!Eu não entendi, poderia digitar novamente?");
			        }
			    } while (true);

			    do {
			        System.out.println("Aqui está o cardápio:" + "\n");
			        System.out.println(itens[0][1] + " " + itens[0][0] + " R$" + itens[0][2] + " Unidades:" + itens[0][3]);
			        System.out.println(itens[1][1] + " " + itens[1][0] + " R$" + itens[1][2] + " Unidades:" + itens[1][3]);
			        System.out.println(itens[2][1] + " " + itens[2][0] + " R$" + itens[2][2] + " Unidades:" + itens[2][3]);
			        System.out.println(itens[3][1] + " " + itens[3][0] + " R$" + itens[3][2] + " Unidades:" + itens[3][3]);
			        System.out.println(itens[4][1] + " " + itens[4][0] + " R$" + itens[4][2] + " Unidades:" + itens[4][3]);

			        System.out.println("\nPor favor, digite o código do que você deseja pedir" + "\n" + "ex: 1 2 (Isso é dois cachorros quente)");
			        int codigo = scanner.nextInt();
			        int unidadeC = scanner.nextInt();
			        scanner.nextLine();

			        int unidadesI;
			        double preco;
			        String quantidadeEProduto;
			        switch (codigo) {
			            case 1:
			                // Cachorro Quente
			                unidadesI = Integer.parseInt(itens[0][3]);
			                if (unidadeC > 0 && unidadeC <= unidadesI) {
			                    quantidadeEProduto = unidadeC + " x " + itens[0][0];
			                    carrinho.add(quantidadeEProduto);
			                    preco = Double.parseDouble(itens[0][2]);
			                    soma = soma + (preco * unidadeC);
			                    System.out.println("." + "\n" + "Item " + itens[0][0] + " adicionado ao carrinho (" + unidadeC + ").");
			                    int somaU = unidadesI - unidadeC;
			                    itens[0][3] = String.valueOf(somaU);
			                } else if (unidadeC > unidadesI) {
			                    System.out.println("Opa! Não temos essa quantidade no estoque! Nosso estoque é de " + itens[0][3] + ". Tente um número menor!");
			                } else {
			                    System.out.println("Desculpe, o que você pediu acabou ou a quantidade é inválida, tente pedir outra coisa");
			                }
			                break;

			            case 2:
			                // X-salada
			                unidadesI = Integer.parseInt(itens[1][3]);
			                if (unidadeC > 0 && unidadeC <= unidadesI) {
			                    quantidadeEProduto = unidadeC + " x " + itens[1][0];
			                    carrinho.add(quantidadeEProduto);
			                    preco = Double.parseDouble(itens[1][2]);
			                    soma = soma + (preco * unidadeC);
			                    System.out.println("." + "\n" + "Item " + itens[1][0] + " adicionado ao carrinho (" + unidadeC + ").");
			                    int somaU = unidadesI - unidadeC;
			                    itens[1][3] = String.valueOf(somaU);
			                } else if (unidadeC > unidadesI) {
			                    System.out.println("Opa! Não temos essa quantidade no estoque! Nosso estoque é de " + itens[1][3] + ". Tente um número menor!");
			                } else {
			                    System.out.println("Desculpe, o que você pediu acabou ou a quantidade é inválida, tente pedir outra coisa");
			                }
			                break;
			            
			            case 3:
			                // X-Bacon
			                unidadesI = Integer.parseInt(itens[2][3]);
			                if (unidadeC > 0 && unidadeC <= unidadesI) {
			                    quantidadeEProduto = unidadeC + " x " + itens[2][0];
			                    carrinho.add(quantidadeEProduto);
			                    preco = Double.parseDouble(itens[2][2]);
			                    soma = soma + (preco * unidadeC);
			                    System.out.println("." + "\n" + "Item " + itens[2][0] + " adicionado ao carrinho (" + unidadeC + ").");
			                    int somaU = unidadesI - unidadeC;
			                    itens[2][3] = String.valueOf(somaU);
			                } else if (unidadeC > unidadesI) {
			                    System.out.println("Opa! Não temos essa quantidade no estoque! Nosso estoque é de " + itens[2][3] + ". Tente um número menor!");
			                } else {
			                    System.out.println("Desculpe, o que você pediu acabou ou a quantidade é inválida, tente pedir outra coisa");
			                }
			                break;

			            case 4:
			                // Torrada Simples
			                unidadesI = Integer.parseInt(itens[3][3]);
			                if (unidadeC > 0 && unidadeC <= unidadesI) {
			                    quantidadeEProduto = unidadeC + " x " + itens[3][0];
			                    carrinho.add(quantidadeEProduto);
			                    preco = Double.parseDouble(itens[3][2]);
			                    soma = soma + (preco * unidadeC);
			                    System.out.println("." + "\n" + "Item " + itens[3][0] + " adicionado ao carrinho (" + unidadeC + ").");
			                    int somaU = unidadesI - unidadeC;
			                    itens[3][3] = String.valueOf(somaU);
			                } else if (unidadeC > unidadesI) {
			                    System.out.println("Opa! Não temos essa quantidade no estoque! Nosso estoque é de " + itens[3][3] + ". Tente um número menor!");
			                } else {
			                    System.out.println("Desculpe, o que você pediu acabou ou a quantidade é inválida, tente pedir outra coisa");
			                }
			                break;

			            case 5:
			                // Refrigerante
			                unidadesI = Integer.parseInt(itens[4][3]);
			                if (unidadeC > 0 && unidadeC <= unidadesI) {
			                    quantidadeEProduto = unidadeC + " x " + itens[4][0];
			                    carrinho.add(quantidadeEProduto);
			                    preco = Double.parseDouble(itens[4][2]);
			                    soma = soma + (preco * unidadeC);
			                    System.out.println("." + "\n" + "Item " + itens[4][0] + " adicionado ao carrinho (" + unidadeC + ").");
			                    int somaU = unidadesI - unidadeC;
			                    itens[4][3] = String.valueOf(somaU);
			                } else if (unidadeC > unidadesI) {
			                    System.out.println("Opa! Não temos essa quantidade no estoque! Nosso estoque é de " + itens[4][3] + ". Tente um número menor!");
			                } else {
			                    System.out.println("Desculpe, o que você pediu acabou ou a quantidade é inválida, tente pedir outra coisa");
			                }
			                break;}

			        do {System.out.println("O total deu R$" + soma + ". Você deseja pedir mais alguma coisa?" + "\n" + "1.Sim   2.Não   3.Ver meu pedido  4.Quero tirar algo do meu pedido(opção invalida temporariamente)");
			            option = scanner.nextLine();

			            if (option.equalsIgnoreCase("1")) {System.out.println("Está bem!");
			                break;}
			                else if (option.equalsIgnoreCase("2")) {System.out.println("Ok! Vá até o caixa pagar o seu pedido!");
			                System.exit(0);}
			                else if (option.equalsIgnoreCase("3")) {System.out.println("Certo, vou mostrar o seu pedido:");
			                for (String item : carrinho) {System.out.println("- " + item);}} 
			            else {System.out.println("Opa! Eu não entendi, poderia digitar novamente?");}
			        }while (true);

			        do {
			            System.out.println("\n" + "." + "\n" + "Você deseja fazer outro pedido?" + "\n" + "1.Sim   2.Não");
			            option = scanner.nextLine();

			            if (option.equalsIgnoreCase("1")) {
			                System.out.println("Certo! Vamos continuar!");
			                break;
			            } else if (option.equalsIgnoreCase("2")) {
			                System.out.println("Ok! Tchau!");
			                System.exit(0);
			            } else {
			                System.out.println("Opa! Eu não entendi, poderia digitar novamente?");
			            }
			        } while (true);

			    } while (true);
			} while (true);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}

