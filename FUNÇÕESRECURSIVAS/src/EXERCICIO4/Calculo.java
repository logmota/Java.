package EXERCICIO4;
//CLASSE 3: CÁLCULOS
public class Calculo{
  
   public static int potencia(int base, int expoente){
        if (expoente == 0) {
           return 1;
       }
      
        if (expoente == 1) {
           return base;
       }
      
  
       return base * potencia(base, expoente - 1);
   }
}
