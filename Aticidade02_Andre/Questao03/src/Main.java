public class Main {
    public static void main(String[] args) {
        
        ContaBancaria conta = new ContaBancaria(12345, 500.0);

        conta.depositar(200.0);  
        conta.sacar(100.0);      
        conta.sacar(700.0);     

      
        System.out.println("Saldo final: R$ " + conta.getSaldo());
    }
}