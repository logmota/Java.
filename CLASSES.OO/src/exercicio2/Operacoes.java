// C L A S S E 3/ Conta
package exercicio2;
public class Operacoes{
static double salarioA;
static double  aumentoS;
public static double salarioLiquido(){
salarioA = Dados.horaTrabalhada*Dados.ganhoPorHora - Dados.descontoS;
return salarioA;
}
public static double aumentarSalario(){
aumentoS = salarioA + Dados.descontoS;
return aumentoS;
}
}
