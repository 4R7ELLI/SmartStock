package compras;

import produtos.Produto;
import usuarios.Usuario;

public class Compra {
    private int id;
    private Usuario cliente;
    private Produto produto;
    private int quantidade;
    private double precoUnitario;

    public Compra(int id, Usuario cliente, Produto produto, int quantidade) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID da compra deve ser positivo.");
        }
        if (cliente == null || cliente.isAdministrador()) {
            throw new IllegalArgumentException("A compra deve pertencer a um cliente.");
        }
        if (produto == null) {
            throw new IllegalArgumentException("O produto é obrigatório.");
        }
        produto.retirarEstoque(quantidade);
        this.id = id;
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.getPreco();
    }

    public int getId() {
        return id;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public double getTotal() {
        return Math.round(precoUnitario * quantidade * 100) / 100.0;
    }

    @Override
    public String toString() {
        return "Compra #" + id + " | Cliente: " + cliente.getNome() + " | "
                + produto.getNome() + " x" + quantidade
                + " | Total: " + String.format("R$ %.2f", getTotal());
    }
}