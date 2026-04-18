import java.util.ArrayList;

public class Pedido {
    String data;
    ArrayList<Produto> produtos;
    double valorTotal;
    boolean finalizado;

    public Pedido(String data) {
        this.data = data;
        this.produtos = new ArrayList<>();
        this.valorTotal = 0;
        this.finalizado = false;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
        valorTotal += produto.preco;
    }
}