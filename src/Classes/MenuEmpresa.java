package Classes;

public class MenuEmpresa {
    public void inicio() {
        int opcao;

        do {
            System.out.println("\n==========================================");
            System.out.println("        PAINEL ADMINISTRATIVO");
            System.out.println("==========================================");
            System.out.println(" 1 - CADASTRAR NOVO PRODUTO");
            System.out.println(" 2 - RELATÓRIO DE VENDAS POR CLIENTE");
            System.out.println(" 0 - VOLTAR");
            System.out.println("==========================================");

            opcao = Integer.parseInt(IO.readln("Opção: "));

            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    relatorio();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (opcao != 0);
    }

    public void cadastrar() {
        System.out.println("\n     NOVO PRODUTO      ");
        String nome = IO.readln("Nome: ");
        double preco = Double.parseDouble(IO.readln("Preço: "));
        MenuPrincipal.cardapio.add(new Produto(MenuPrincipal.cardapio.size() + 1, nome, preco));
        System.out.println("Novo produto cadastrado!");
    }

    public void relatorio() {
        System.out.println("\n==========================================");
        System.out.println("      RELATÓRIO DETALHADO DE VENDAS       ");
        System.out.println("==========================================");
        System.out.printf(" FATURAMENTO TOTAL: R$ %.2f\n", MenuPrincipal.faturamentoTotal);
        System.out.println("=============================================");

        if (MenuPrincipal.historicoPedidos.isEmpty()) {
            System.out.println(" NENHUMA VENDA REGISTRADA.");
        } else {
            for (int i = 0; i < MenuPrincipal.historicoPedidos.size(); i++) {
                Pedido p = MenuPrincipal.historicoPedidos.get(i);
                System.out.printf(" CLIENTE: %-15s | TIPO: %s\n", p.getCliente().getNome(), p.getTipoEntrega());
                System.out.println(" ITENS: " + p.getItens());
                System.out.printf(" VALOR: R$ %.2f\n", p.getValorTotal());
                System.out.println("==============================================");
            }
        }
    }
}
