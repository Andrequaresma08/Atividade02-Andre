public class Main {
    public static void main(String[] args) {
       
        Endereco e1 = new Endereco("Rua das Flores", 123);
        Endereco e2 = new Endereco("Av. Brasil", 456);

        
        Pessoa p1 = new Pessoa("Maria", 25, e1);
        Pessoa p2 = new Pessoa("João", 30, e2);

     
        p1.mostrarDados();
        p2.mostrarDados();
    }
}
