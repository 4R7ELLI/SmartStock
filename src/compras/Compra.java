package compras;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import produtos.Produto;
import usuarios.Usuario;

public class Compra {
    private final int id;
    private final Usuario cliente;
    private final LocalDateTime data;
    private final Map<Produto, Integer> itens = new LinkedHashMap<>();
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
        itens.merge(produto, quantidade, Integer::sum);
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

    public Map<Produto, Integer> getItens() {
        return Collections.unmodifiableMap(itens);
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
