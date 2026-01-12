//TP 2
//Fazer classes Empregado, Dados e Conta
//Atributos: String nome, double salarioBruto, double Descontos
//Métodos double salário líquido() e double aumentarsalário()
// C L A S S E 1 / Empregado
package exercicio2;
import java.util.Scanner;
public class Empregado{
   public static void main (String[] args){
Scanner scn = new Scanner(System.in);
Dados.pegarDados(scn);
scn.close();
System.out.println("Nome do trabalhador: " + Dados.nome);
System.out.println("Salário Líquido: " + Operacoes.salarioLiquido());
System.out.println("Salário com aumento: " + Operacoes.aumentarSalario());
}
}


