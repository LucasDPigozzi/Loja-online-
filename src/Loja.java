import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<Produto> produtos;

    public Loja() {
        produtos = new ArrayList<>();
        cadastrarProdutos();
    }

    private void cadastrarProdutos() {
        produtos.add(new Produto("Caneca Geek", "Caneca temática de anime", 39.90, 1));
        produtos.add(new Produto("Action Figure Naruto", "Figura colecionável do Naruto Uzumaki", 199.90, 3));
        produtos.add(new Produto("Estátua Goku", "Estátua em resina do Goku Super Saiyajin", 499.90, 5));
        produtos.add(new Produto("Camiseta One Piece", "Camiseta com estampa do Luffy", 79.90, 2));
        produtos.add(new Produto("Fandom Box", "Caixa surpresa com itens geek", 149.90, 4));
    }

    public List<Produto> listarProdutos() {
        return produtos;
    }
}

