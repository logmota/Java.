package exercico;
import java.util.Scanner;
import java.util.ArrayList;
public class Crud {
    
    ArrayList<String> lista = new ArrayList<>();
    ArrayList<Double> preco = new ArrayList<>();
    ArrayList<Integer> codigo = new ArrayList<>();
    
    ArrayList<Integer> estoque = new ArrayList<>(); 
    
  
    private Scanner scanner; 

   
    public Crud(Scanner scanner) { 
        this.scanner = scanner;
    }
    
   
    public void Create (){ 
        System.out.println("Digite o nome do produto:");
        String dado = scanner.nextLine();
        lista.add(dado);

        System.out.println("Digite o preço:");
        
        double dado2 = scanner.nextDouble(); 
        preco.add(dado2);
        
        scanner.nextLine(); 

        System.out.println("Digite o código do produto:");
        
        int dado3 = scanner.nextInt();
        codigo.add(dado3);

        System.out.println("Agora digite quantidade em estoque:");
       
        int dado4 = scanner.nextInt(); 
        estoque.add(dado4);
      
        scanner.nextLine(); 
        
        System.out.println("Produto cadastrado com sucesso!");
    }
    
 
    public void Read(){ 
        System.out.println("Aqui está a lista de produtos cadastrados:");
        
        for(int i = 0; i < lista.size(); i++){
            System.out.println("Posição: " + i + " Nome: " + lista.get(i) + " Preço: " + preco.get(i) + " Código: " + codigo.get(i) + "  Estoque: " + estoque.get(i));
        }
    }
    
   
    public void Delete(){
        System.out.println("Insira a posição do item que você quer excluir (começando em 0):"); 
       
        int excluir = scanner.nextInt();
        scanner.nextLine(); 
        
        
        if (excluir >= 0 && excluir < lista.size()) {
            String excluido = lista.get(excluir); 
            lista.remove(excluir);
            preco.remove(excluir);
            codigo.remove(excluir);
            estoque.remove(excluir);
            
            System.out.println(excluido + " da posição " + excluir + " foi excluído com sucesso."); 
        } else {
            System.out.println("Posição inválida.");
        }
    }

    

    
    public void Update(){ 
        System.out.println("Insira a posição do produto que você quer atualizar:");
        int posicao = scanner.nextInt();
        scanner.nextLine(); 

        if (posicao >= 0 && posicao < lista.size()) {
            System.out.println("Qual campo você quer atualizar? (1: Nome, 2: Preço, 3: Código, 4: Estoque)");
            int campo = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (campo) {
                case 1:
                    System.out.println("Insira o novo nome:");
                    String novoNome = scanner.nextLine();
                    lista.set(posicao, novoNome); 
                    System.out.println("Nome atualizado para: " + novoNome);
                    break;
                case 2:
                    System.out.println("Insira o novo preço:");
                    double novoPreco = scanner.nextDouble();
                    preco.set(posicao, novoPreco);
                    scanner.nextLine(); 
                    System.out.println("Preço atualizado para: " + novoPreco);
                    break;
                case 3:
                    System.out.println("Insira o novo código:");
                    int novoCodigo = scanner.nextInt();
                    codigo.set(posicao, novoCodigo);
                    scanner.nextLine(); 
                    System.out.println("Código atualizado para: " + novoCodigo);
                    break;
                case 4:
                    System.out.println("Insira o novo estoque:");
                    int novoEstoque = scanner.nextInt();
                    estoque.set(posicao, novoEstoque);
                    scanner.nextLine(); 
                    System.out.println("Estoque atualizado para: " + novoEstoque);
                    break;
                default:
                    System.out.println("Campo inválido.");
            }
           
            Read();
        } else {
            System.out.println("Posição inválida.");
        }
    }

    
    public void Procurar(){
        System.out.println("Insira o código do produto:"); 
        int avaliarCodigo = scanner.nextInt();
        scanner.nextLine(); 
        
        int valid = 0;
        
        for(int i = 0; i < lista.size(); i++){ 
            
            if(codigo.get(i).equals(avaliarCodigo)){ 
                System.out.println("Produto encontrado:");
                System.out.println("Nome: " + lista.get(i) + " | Preço: " + preco.get(i) + " | Código: " + codigo.get(i) + " | Estoque: " + estoque.get(i));
                valid = 1;
                break; 
            }
        }
        
        if(valid == 0){ 
            System.out.println("Produto não encontrado");
        }
    }
    
    
    public void Total(){ 
        double valorTotal = 0;
       
        for(int i = 0; i < lista.size(); i ++){
         
            int conversaoI = estoque.get(i); 
           
            double conversaoD = (double)conversaoI; 
          
            valorTotal = valorTotal + (conversaoD * preco.get(i)); 
        }
     
        System.out.println("O valor total do estoque é: " + valorTotal); 
    }
}