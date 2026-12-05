package compras;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import produtos.Produto;
import usuarios.Usuario;

public class Compra {
    private int id;
    private Usuario cliente;
    private LocalDateTime data;
    // Composição: os itens pertencem à compra e são criados por ela.
    private List<ItemCompra> itens = new ArrayList<ItemCompra>();
    private BigDecimal total = BigDecimal.ZERO;

    public Compra(int id, Usuario cliente) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID da compra deve ser positivo.");
        }
        if (cliente == null || cliente.isAdministrador()) {
            throw new IllegalArgumentException("A compra deve pertencer a um cliente.");
        }
        this.id = id;
        this.cliente = cliente;
        this.data = LocalDateTime.now();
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
        total = total.add(produto.getPreco().multiply(BigDecimal.valueOf(quantidade)));
    }

    public int getId() {
        return id;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public LocalDateTime getData() {
        return data;
    }

    public List<ItemCompra> getItens() {
        return Collections.unmodifiableList(new ArrayList<ItemCompra>(itens));
    }

    private ItemCompra buscarItem(Produto produto) {
        for (ItemCompra item : itens) {
            if (item.getProduto() == produto) {
                return item;
            }
        }
        return null;
    }

    public BigDecimal getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Compra #" + id + " | Cliente: " + cliente.getNome()
                + " | Data: " + data + " | Total: R$ "
                + total.setScale(2, java.math.RoundingMode.HALF_UP);
    }
}
