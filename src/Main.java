public class Main {
    public static void main(String[] args) {
        Loja loja = new Loja();
        System.out.println("=== Loja VS Geek ===");
        for (Produto p : loja.listarProdutos()) {
            System.out.println(p);
        }
    }
}
