import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private Cliente cliente;
    private List<Produto> produtos = new ArrayList<>();
    private double total;

    private static List<Pedido> pedidosFinalizados = new ArrayList<>();
    private static int nextId = 1;

    public Pedido(Cliente cliente) {
        this.id = nextId++;
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public double getTotal() {
        return total;
    }

    public void adicionarProduto(Produto produto) {
        
        if (produto.getQuantidade() > 0) {
            produto.setQuantidade(produto.getQuantidade() - 1);
            produtos.add(produto);
        } else {
            throw new IllegalStateException("Produto sem estoque");
        }
    }

    public double calcularTotal() {
        total = 0.0;
        for (Produto p : produtos) {
            total += p.getPreco();
        }
        return total;
    }

    public void exibirResumo() {
        System.out.println("\n--- Resumo do Pedido ---");
        System.out.println("ID Pedido: " + id);
        System.out.println("Cliente: " + (cliente != null ? cliente.getNome() : "-"));
        System.out.println("Itens:");
        if (produtos.isEmpty()) {
            System.out.println("  (nenhum item)");
        } else {
            for (Produto p : produtos) {
                System.out.println("  - " + p.getNome() + " (R$ " + p.getPreco() + ")");
            }
        }
        System.out.printf("Valor total: R$ %.2f\n", calcularTotal());
    }

    
    public static void adicionarPedidoFinalizado(Pedido pedido) {
        pedidosFinalizados.add(pedido);
    }

    public static List<Pedido> listarPedidos() {
        return pedidosFinalizados;
    }
}
