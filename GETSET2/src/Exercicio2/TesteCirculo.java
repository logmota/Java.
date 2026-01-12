//Exercicio 2: Verificador dos dados do círculo
package Exercicio2;

public class TesteCirculo {

    public static void main(String[] args) {
     
        Circulo meuCirculo = new Circulo();
        System.out.println("Raio Definido (Inicial): " + meuCirculo.getRaio());
        double area = meuCirculo.calcularArea();
        System.out.println("Área do Círculo: " + String.format("%.2f", area));
    }
}

