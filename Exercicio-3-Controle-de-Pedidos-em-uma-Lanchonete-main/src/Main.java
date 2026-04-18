import java.util.ArrayList;

public class Main {

  public static void main(String[] args) {

    ArrayList<Pedido> pedidos = new ArrayList<>();

    Produto p1 = null;
    Produto p2 = null;

    if (!"X-Burger".isEmpty() && 18 >= 0) {
      p1 = new Produto("X-Burger", "Hamburguer artesanal", 18);
    }

    if (!"Refrigerante".isEmpty() && 6 >= 0) {
      p2 = new Produto("Refrigerante", "Lata 350ml", 6);
    }

    Pedido pedido1 = new Pedido("18/04/2026");

    pedido1.adicionarProduto(p1);
    pedido1.adicionarProduto(p2);

    if (pedido1.produtos.size() > 0) {
      pedido1.finalizado = true;
      pedidos.add(pedido1);
    }

    double faturamento = 0;

    for (Pedido p : pedidos) {
      if (p.data.equals("18/04/2026")) {
        System.out.println("Pedido Total: R$ " + p.valorTotal);
        faturamento += p.valorTotal;
      }
    }

    System.out.println("Faturamento do dia: R$ " + faturamento);
  }
}