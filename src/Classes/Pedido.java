package Classes;

import java.util.ArrayList;

public class Pedido {

    private int id;
    private Cliente cliente;
    private ArrayList<Produto> itens;
    private String status;
    private double valorTotal;
    private String tipoEntrega;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public Pedido(int id, Cliente cliente, String status, double valorTotal, String tipoEntrega) {
        this.id = id;
        this.cliente = cliente;
        this.status = status;
        this.valorTotal = valorTotal;
        this.tipoEntrega = tipoEntrega;
        this.itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        if (this.itens == null) {
            this.itens = new ArrayList<>();
        }
        this.itens.add(produto);
        this.valorTotal += produto.getPreco();
        System.out.println(produto.getNome() + " adicionado!");
    }

    public void processarPagamento(int opcao) {

        switch (opcao) {
            case 1:
                this.status = "Pago (via Pix)";
                System.out.println("Pagamento via Pix processado com sucesso!");
                break;
            case 2:
                this.status = "Pago (via Cartão de Débito)";
                System.out.println("Pagamento via Cartão de Débito processado com sucesso!");
                break;
            case 3:
                this.status = "Pago (via Cartão de Crédito)";
                System.out.println("Pagamento via Cartão de Crédito processado com sucesso!");
                break;
            case 4:
                this.status = "Pago (via Dinheiro)";
                System.out.println("Pagamento em Dinheiro processado com sucesso!");
                break;
            default:
                System.out.println("Forma de pagamento inválida.");
        }
    }

    public void atualizarStatus() {
        System.out.println("\n===== ACOMPANHAMENTO DO PEDIDO =====");

        try {
            status = "Pedido recebido";
            System.out.println("Status: " + status);
            Thread.sleep(1500);

            status = "Pedido em preparo";
            System.out.println("Status: " + status);
            Thread.sleep(1500);

            if ("Entrega".equals(tipoEntrega)) {
                status = "Saiu para entrega";
                System.out.println("Status: " + status);
                Thread.sleep(1500);

                status = "Pedido entregue";
                System.out.println("Status: " + status);
            } else {
                status = "Pronto para retirada";
                System.out.println("Status: " + status);
                Thread.sleep(1500);

                status = "Pedido retirado";
                System.out.println("Status: " + status);
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<Produto> getItens() {
        return itens;
    }

    public void setItens(ArrayList<Produto> itens) {
        this.itens = itens;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", cliente=" + cliente +
                ", itens=" + itens +
                ", status='" + status + '\'' +
                ", valorTotal=" + valorTotal +
                ", tipoEntrega='" + tipoEntrega + '\'' +
                '}';
    }
}
