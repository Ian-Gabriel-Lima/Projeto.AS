package Classes;

public class MenuCliente {
    public void inicio() {

        System.out.println("\n==========================================");
        System.out.println("          CADASTRO DE NOVO CLIENTE        ");
        System.out.println("==========================================");

        String nome = IO.readln("Nome: ");
        String telefone = IO.readln("Telefone: ");
        String endereco = IO.readln("Endereço: ");

        Cliente cliente = new Cliente(1, nome, telefone, endereco);

        System.out.println("\nFORMA DE RECEBIMENTO:");
        System.out.println(" 1 - ENTREGA (MOTOBOY)");
        System.out.println(" 2 - RETIRADA NO BALCÃO");

        int opcao = Integer.parseInt(IO.readln("Opção: "));
        String tipoEntrega = (opcao == 1) ? "Entrega" : "Retirada";

        Pedido pedido = new Pedido(101, cliente, "Aberto", 0.0, tipoEntrega);

        int option;

        do {
            System.out.println("\n===========================================");
            System.out.println(" CLIENTE: " + cliente.getNome());
            System.out.println(" MODO: " + tipoEntrega);

            if ("Entrega".equals(tipoEntrega)) {
                System.out.println(" ENDEREÇO: " + cliente.getEndereco());
            } else {
                System.out.println(" LOCAL: Retirada no balcão do estabelecimento");
            }

            System.out.println("===========================================");

            System.out.println(" 1 - ADICIONAR ITEM AO CARRINHO");
            System.out.println(" 2 - VER MEU CARRINHO");
            System.out.println(" 3 - REMOVER ITEM DO CARRINHO");
            System.out.println(" 4 - PAGAR E FINALIZAR");
            System.out.println(" 0 - VOLTAR");

            System.out.println("===========================================");

            option = Integer.parseInt(IO.readln("Escolha: "));

            switch (option) {

                case 1:
                    exibirCardapio(pedido);
                    break;
                case 2:
                    exibirCarrinho(pedido);
                    break;
                case 3:
                    removerItem(pedido);
                    break;
                case 4:
                    finalizar(pedido);
                    if (pedido.getStatus().contains("Pago")) {
                        return;
                    }
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (option != 0);
    }

    public void exibirCardapio(Pedido meuPedido) {

        System.out.println("\n == CARDÁPIO DISPONÍVEL ==");

        for (int i = 0; i < MenuPrincipal.cardapio.size(); i++) {
            Produto prod = MenuPrincipal.cardapio.get(i);
            System.out.printf(" [%d] %-20s R$ %.2f\n", (i + 1), prod.getNome(), prod.getPreco());
        }

        int escolha = Integer.parseInt(IO.readln("Número do produto: "));

        if (escolha >= 1 && escolha <= MenuPrincipal.cardapio.size()) {
            meuPedido.adicionarProduto(MenuPrincipal.cardapio.get(escolha - 1));
        }
    }

    public void exibirCarrinho(Pedido meuPedido) {

        System.out.println("\n--- SEU CARRINHO ATUAL ---");

        for (int i = 0; i < meuPedido.getItens().size(); i++) {
            System.out.println(" - " + meuPedido.getItens().get(i).getNome());
        }

        System.out.printf(" TOTAL: R$ %.2f\n", meuPedido.getValorTotal());
    }

    public void removerItem(Pedido meuPedido) {

        if (meuPedido.getItens().isEmpty()) {
            System.out.println("Carrinho vazio!");
            return;
        }

        System.out.println("\n--- REMOVER ITEM ---");

        for (int i = 0; i < meuPedido.getItens().size(); i++) {
            Produto prod = meuPedido.getItens().get(i);
            System.out.printf("[%d] %s - R$ %.2f\n",
                    i + 1, prod.getNome(), prod.getPreco());
        }

        int escolha = Integer.parseInt(IO.readln("Escolha o item para remover: "));

        if (escolha >= 1 && escolha <= meuPedido.getItens().size()) {

            Produto removido = meuPedido.getItens().get(escolha - 1);

            meuPedido.setValorTotal(meuPedido.getValorTotal() - removido.getPreco());

            meuPedido.getItens().remove(escolha - 1);

            System.out.println(removido.getNome() + " removido do carrinho!");

        } else {
            System.out.println("Opção inválida!");
        }
    }

    public void finalizar(Pedido meuPedido) {

        if (meuPedido.getValorTotal() == 0) {
            return;
        }

        System.out.println("\n--- PAGAMENTO ---");
        System.out.println("1 - Pix");
        System.out.println("2 - Cartão de Débito");
        System.out.println("3 - Cartão de Crédito");
        System.out.println("4 - Dinheiro");

        int forma = Integer.parseInt(IO.readln("Opção: "));

        meuPedido.processarPagamento(forma);

        if (meuPedido.getStatus().contains("Pago")) {

            MenuPrincipal.faturamentoTotal += meuPedido.getValorTotal();
            MenuPrincipal.historicoPedidos.add(meuPedido);

            System.out.println("Pedido Finalizado com Sucesso!");

            meuPedido.atualizarStatus();
        }
    }
}