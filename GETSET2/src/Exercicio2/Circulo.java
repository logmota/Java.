package Exercicio2;
public class Circulo {
    private double raio = 3; 
    
    public double getRaio() {
        return raio;
    }
    public void setRaio(double raio) {
        this.raio = raio;
    }
    public double calcularArea() {
        return Math.PI * Math.pow(raio, 2);
    }
}
