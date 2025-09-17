public class Produto {
    private String nome;
    private String descricao;
    private double preco;
    private int nivelCompra;

    public Produto(String nome, String descricao, double preco, int nivelCompra) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.nivelCompra = nivelCompra;
        }
        public String getNome() { return nome; }
        public String getDescricao() { return descricao; }
        public double getPreco() { return preco; }
        public int getNivelCompra() { return nivelCompra; }

        @Override
        public String toString() {
            return "Produto: " + nome +
                    "\nDescrição: " + descricao +
                    "\nPreço: R$ " + preco +
                    "\nNível de Compra: " + nivelCompra +
                    "\n----------------------------";
        }
    }


