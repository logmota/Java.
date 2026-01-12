//C L A S S E 3 / D O C U M E N T O 3
package exercicio1;
import java.lang.Math;
public class Calculos {
      public static double area ( ){
       double areaRetangulo = Dimensoes.altura*Dimensoes.largura;
      return areaRetangulo;
}
      public static double perimetro (){
        double perimetroRetangulo = 2*(Dimensoes.altura + Dimensoes.largura);
       return perimetroRetangulo;
}
     public static double diagonal (){
         double diagonalRetangulo = Math.sqrt(Dimensoes.altura*Dimensoes.altura+ Dimensoes.largura*Dimensoes.largura);
        return diagonalRetangulo;
}
}
