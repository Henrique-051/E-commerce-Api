import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class App {
    private static List<Cliente> clientes = new ArrayList<>();
    private static int proximoId = 1;

    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 6) {
            exibirMenu();
            opcao = lerOpcao(scanner);

            switch (opcao) {
                case 1:
                    cadastrarCliente(scanner);
                    break;
                case 2:
                    cadastrarProduto(scanner);
                    break;
                case 3:
                    exibirProdutos();
                    break;
                case 4:
                    exibirClientes();
                    break;
                case 5:
                    fazerPedido(scanner);
                    break;
                case 6:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("--- MENU ---");
        System.out.println("1. Cadastrar Cliente");
        System.out.println("2. Cadastrar Produto");
        System.out.println("3. Exibir Produtos");
        System.out.println("4. Exibir Clientes");
        System.out.println("5. Fazer Pedido");
        System.out.println("6. Sair");
        System.out.print("Escolha uma opção: ");
    }

    /**
     * Lê a entrada do usuário e trata exceções de formato.
     * 
     * @param scanner
     * @return
     */
    private static int lerOpcao(Scanner scanner) {
        try {
            int opcao = Integer.parseInt(scanner.nextLine());
            return opcao;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
    
     
     * @param scanner 
     */
    private static void cadastrarCliente(Scanner scanner) {
        System.out.println("\n--- Cadastrar Cliente ---");
        System.out.print("Digite o nome do cliente: ");
        String nome = scanner.nextLine();
        
        System.out.print("Digite o email do cliente: ");
        String email = scanner.nextLine();
        
        Cliente cliente = new Cliente(nome, email);
        cliente.setId(proximoId++);
        clientes.add(cliente);
        
        System.out.println("Cliente cadastrado com sucesso! ID: " + cliente.getId());
    }

    /**
     * Exibe todos os clientes cadastrados no sistema.
     */
    private static void exibirClientes() {
        System.out.println("\n--- Lista de Clientes ---");
        
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Cliente cliente : clientes) {
                System.out.println("ID: " + cliente.getId() + " | Nome: " + cliente.getNome() + " | Email: " + cliente.getEmail());
            }
        }
    }

    /**
     * Cadastra um novo produto no sistema.
     */
    private static void cadastrarProduto(Scanner scanner) {
        System.out.println("\n--- Cadastrar Produto ---");
        System.out.print("Nome do produto: ");
        String nome = scanner.nextLine();

        double preco = 0.0;
        while (true) {
            try {
                System.out.print("Preço (por exemplo 19.90): ");
                preco = Double.parseDouble(scanner.nextLine().replace(',', '.'));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Preço inválido. Tente novamente.");
            }
        }

        int quantidade = 0;
        while (true) {
            try {
                System.out.print("Quantidade em estoque: ");
                quantidade = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Quantidade inválida. Tente novamente.");
            }
        }

        Produto p = new Produto(nome, preco, quantidade);
        Produto.adicionarProduto(p);
        System.out.println("Produto cadastrado com sucesso! ID: " + p.getId());
    }

    /**
     * Exibe todos os produtos cadastrados no sistema.
     */
    private static void exibirProdutos() {
        System.out.println("\n--- Lista de Produtos ---");
        List<Produto> lista = Produto.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for (Produto p : lista) {
                System.out.println("ID: " + p.getId() + " | " + p.getNome() + " | R$ " + p.getPreco() + " | Estoque: " + p.getQuantidade());
            }
        }
    }

    /**
     * Faz um pedido para um cliente existente.
     */
    private static void fazerPedido(Scanner scanner) {
        System.out.println("\n--- Fazer Pedido ---");
        System.out.print("Digite o ID do cliente: ");
        int idCliente;
        try {
            idCliente = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
            return;
        }

        Cliente cliente = buscarClientePorId(idCliente);
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        Pedido pedido = new Pedido(cliente);

        while (true) {
            System.out.println("\n1. Adicionar produto ao pedido");
            System.out.println("2. Finalizar pedido");
            System.out.print("Escolha: ");
            String opc = scanner.nextLine();
            if (opc.equals("1")) {
                System.out.print("Digite o ID do produto: ");
                int idProd;
                try {
                    idProd = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("ID inválido.");
                    continue;
                }
                Produto prod = Produto.buscarPorId(idProd);
                if (prod == null) {
                    System.out.println("Produto não encontrado.");
                    continue;
                }
                if (prod.getQuantidade() <= 0) {
                    System.out.println("Produto sem estoque.");
                    continue;
                }
                try {
                    pedido.adicionarProduto(prod);
                    System.out.println("Produto adicionado ao pedido: " + prod.getNome());
                } catch (IllegalStateException ex) {
                    System.out.println("Não foi possível adicionar o produto: " + ex.getMessage());
                }
            } else if (opc.equals("2")) {
                pedido.calcularTotal();
                Pedido.adicionarPedidoFinalizado(pedido);
                pedido.exibirResumo();
                break;
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }

    private static Cliente buscarClientePorId(int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) return c;
        }
        return null;
    }
}