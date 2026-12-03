package compras;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import produtos.GerenciadorProdutos;
import produtos.Produto;
import usuarios.Usuario;

public class GerenciadorCompras {
    private final List<Compra> compras = new ArrayList<>();
    private final GerenciadorProdutos gerenciadorProdutos;
    private int proximoId = 1;

    public GerenciadorCompras(GerenciadorProdutos gerenciadorProdutos) {
        if (gerenciadorProdutos == null) {
            throw new IllegalArgumentException("Gerenciador de produtos obrigatório.");
        }
        this.gerenciadorProdutos = gerenciadorProdutos;
    }

    public Compra realizarCompra(Usuario cliente, int idProduto, int quantidade) {
        if (cliente == null || cliente.isAdministrador()) {
            throw new IllegalArgumentException("Somente clientes podem comprar.");
        }

        Produto produto = gerenciadorProdutos.buscarProduto(idProduto);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }
        if (!produto.temEstoque(quantidade)) {
            throw new IllegalArgumentException("Quantidade inválida ou estoque insuficiente.");
        }

        Compra compra = new Compra(proximoId++, cliente);
        compra.adicionarItem(produto, quantidade);
        compras.add(compra);
        return compra;
    }

    public List<Compra> listarCompras() {
        return Collections.unmodifiableList(compras);
    }

    public List<Compra> listarComprasDoCliente(Usuario cliente) {
        List<Compra> resultado = new ArrayList<>();
        for (Compra compra : compras) {
            if (compra.getCliente().equals(cliente)) {
                resultado.add(compra);
            }
        }
        return Collections.unmodifiableList(resultado);
    }
}
