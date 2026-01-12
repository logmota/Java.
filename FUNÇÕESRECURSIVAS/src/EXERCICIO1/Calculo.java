//CLASSE 3: CÁLCULOS
package EXERCICIO1;
public class Calculo{
  
   public static int fatorialRecursivo(int n){
     
       if (n == 0 || n == 1) {
           return 1;
       }
    
       return n * fatorialRecursivo(n - 1);
   }
}
