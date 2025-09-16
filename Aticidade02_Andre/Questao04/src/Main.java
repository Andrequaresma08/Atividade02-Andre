public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        p1.setNome("Notebook");
        p1.setPreco(3500.0);

        Produto p2 = new Produto();
        p2.setNome("Smartphone");
        p2.setPreco(-1500.0); 

    
        System.out.println("Produto 1: " + p1.getNome() + ", R$ " + p1.getPreco());
        System.out.println("Produto 2: " + p2.getNome() + ", R$ " + p2.getPreco());
    }
}
