package EXERCICIO3;
public class Calculo{
  
 
   public static int sequenciaFibonacci(int nFibonacci){
      
     
       if (nFibonacci <= 1) {
           return nFibonacci;
       }
      
     
       return sequenciaFibonacci(nFibonacci - 1) + sequenciaFibonacci(nFibonacci - 2);
   }
}
