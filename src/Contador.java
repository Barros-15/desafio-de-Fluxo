import java.util.Scanner; 
public class Contador{
    public static void main(String[] args) {
       Scanner terminal = new Scanner(System.in);

       System.out.println("Digite o primeiro parametro: ");
        int parametroUm = terminal.nextInt();
       System.out.println("Digite o segundo parametro: "); 
        int parametroDois = terminal.nextInt();

        try {
            contar(parametroUm, parametroDois);
        } catch (ParametrosInvalidosExceptio e) {
            System.out.println(e.getMessage());
        }
        terminal.close();
    }
    static void contar(int parametroUm, int parametroDois) throws ParametrosInvalidosExceptio{
        if(parametroUm >= parametroDois){
            throw new ParametrosInvalidosExceptio("Parametros Um maior ou igual que parametro Dois");
        }
        int contagem = parametroDois - parametroUm;
        for (int x = 0; x < contagem; x++ ){  
        System.out.println((x+1));
       }
    }
    
}