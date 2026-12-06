package compras;

import java.util.ArrayList;
import java.util.List;

import produtos.Estoque;
import produtos.Produto;
import usuarios.Usuario;

public class GerenciadorCompras {
    private List<Compra> compras = new ArrayList<Compra>();
    private Estoque estoque;
    private int proximoId = 1;

    public GerenciadorCompras(Estoque estoque) {
        if (estoque == null) {
            throw new IllegalArgumentException("O estoque é obrigatório.");
        }
        this.estoque = estoque;
    }

    public Compra realizarCompra(Usuario cliente, int idProduto, int quantidade) {
        Produto produto = estoque.buscarProduto(idProduto);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser positiva.");
        }
        if (!produto.temEstoque(quantidade)) {
            throw new IllegalArgumentException("Estoque insuficiente.");
        }
        Compra compra = new Compra(proximoId, cliente, produto, quantidade);
        proximoId++;
        compras.add(compra);
        return compra;
    }

    public List<Compra> listarComprasDoCliente(Usuario cliente) {
        List<Compra> resultado = new ArrayList<Compra>();
        if (cliente == null) {
            return resultado;
        }
        for (Compra compra : compras) {
            if (compra.getCliente().equals(cliente)) {
                resultado.add(compra);
            }
        }
        return resultado;
    }
}