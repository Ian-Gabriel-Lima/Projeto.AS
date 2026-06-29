package Classes;

import java.util.ArrayList;

public class MenuPrincipal {
    public static ArrayList<Produto> cardapio = new ArrayList<>();
    public static ArrayList<Pedido> historicoPedidos = new ArrayList<>();
    public static double faturamentoTotal = 0.0;

    public void inicio() {


        System.out.println("\n==========================================");
        System.out.println("      CADASTRO DO ADMINISTRADOR");
        System.out.println("==========================================");

        String nome = IO.readln("Nome: ");
        String telefone = IO.readln("Telefone: ");
        String senha = IO.readln("Crie uma senha: ");

        Admin admin = new Admin(nome, telefone, senha);

        if (cardapio.isEmpty()) {
            cardapio.add(new Produto(1, "Xis da casa", 25.90));
            cardapio.add(new Produto(2, "Xis Salada", 28.50));
            cardapio.add(new Produto(3, "Xis Tudão", 32.50));
            cardapio.add(new Produto(4, "Batata Frita", 15.99));
            cardapio.add(new Produto(5, "Polenta Frita", 16.00));
            cardapio.add(new Produto(6, "Tábua de carnes", 150.00));
            cardapio.add(new Produto(7, "Refrigerante Lata", 7.00));
            cardapio.add(new Produto(8, "Cerveja lata", 12.50));
            cardapio.add(new Produto(9, "Suco natural", 10.00));
            cardapio.add(new Produto(10, "Água Natural s/gás", 6.80));
            cardapio.add(new Produto(11, "Água Natural c/gás", 7.20));
        }

        int opcao = 0;

        do {
            System.out.println("\n==========================================");
            System.out.println("        SISTEMA DE GESTÃO");
            System.out.println("==========================================");
            System.out.println(" [1] ACESSAR COMO CLIENTE");
            System.out.println(" [2] ACESSAR COMO EMPRESA (ADMIN)");
            System.out.println(" [0] FINALIZAR SISTEMA");
            System.out.println("===========================================");

            opcao = Integer.parseInt(IO.readln("Selecione a opção desejada: "));

            switch (opcao) {
                case 1:
                    new MenuCliente().inicio();
                    break;
                case 2:
                    new MenuEmpresa().inicio();
                    break;
                case 0:
                    String senhaDigitada = IO.readln("Digite a senha do administrador: ");
                    if (admin.login(senhaDigitada)) {
                        System.out.println("\nEncerrando!!! Faturamento Final: R$ " + faturamentoTotal);
                    } else {
                        System.out.println("Senha incorreta!");
                        opcao = -1;
                    }
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}