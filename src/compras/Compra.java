package compras;

import java.util.ArrayList;
import java.util.List;

import produtos.Produto;
import usuarios.Usuario;

public class Compra {
    private int id;
    private Usuario cliente;
    // Composição: os itens pertencem à compra e são criados por ela.
    private List<ItemCompra> itens = new ArrayList<ItemCompra>();
    private double total = 0;

    public Compra(int id, Usuario cliente) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID da compra deve ser positivo.");
        }
        if (cliente == null || cliente.isAdministrador()) {
            throw new IllegalArgumentException("A compra deve pertencer a um cliente.");
        }
        this.id = id;
        this.cliente = cliente;
    }

    public void adicionarItem(Produto produto, int quantidade) {
        if (produto == null || quantidade <= 0) {
            throw new IllegalArgumentException("Produto e quantidade devem ser válidos.");
        }

        produto.retirarEstoque(quantidade);
        ItemCompra itemExistente = buscarItem(produto);
        if (itemExistente == null) {
            itens.add(new ItemCompra(produto, quantidade));
        } else {
            itemExistente.adicionarQuantidade(quantidade);
        }
        total = total + produto.getPreco() * quantidade;
    }

    public int getId() {
        return id;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public List<ItemCompra> getItens() {
        return new ArrayList<ItemCompra>(itens);
    }

    private ItemCompra buscarItem(Produto produto) {
        for (ItemCompra item : itens) {
            if (item.getProduto().equals(produto)) {
                return item;
            }
        }
        return null;
    }

    public double getTotal() {
        return Math.round(total * 100) / 100.0;
    }

    @Override
    public String toString() {
        return "Compra #" + id + " | Cliente: " + cliente.getNome()
                + " | Total: R$ " + getTotal();
    }
}