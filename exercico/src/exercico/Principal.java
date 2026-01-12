package exercico;
import java.util.Scanner;
public class Principal{
    
    public static void main(String[] args){ 
        Scanner scanner = new Scanner(System.in);
        int op = 0; 
        Crud classCrud = new Crud(scanner); 

        do{
            System.out.println("Bem-vindo, o que você deseja fazer?"); 
            System.out.println("1.Cadastrar novos produtos:");
            System.out.println("2.Listar todos os produtos cadastrados.");
            System.out.println("3.Atualizar dados específicos.");
            System.out.println("4.Remover um produto do estoque");
            System.out.println("5.Buscar um produto na lista");
            System.out.println("6.Calcular o valor total do estoque");
            System.out.println("7.Sair");
            
          
            op = scanner.nextInt(); 
            scanner.nextLine(); 

            
            switch(op){
                case 1:{
                    classCrud.Create(); 
                    break;
                }
                case 2:{
                    classCrud.Read();
                    break;
                }
                case 3:{
                    classCrud.Update();
                    break;
                }
                case 4:{
                    classCrud.Delete();
                    break;
                }
                case 5:{
                    classCrud.Procurar();
                    break;
                }
                case 6:{
                    classCrud.Total();
                    break;
                }
                case 7:{
                    System.out.println("Até outra hora!"); 
                    break;
                }
                default: {
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
                }
            }
       
        } while(op != 7); 
        
 
        scanner.close();
    }
}