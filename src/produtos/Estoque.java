package produtos;

import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private List<Produto> produtos = new ArrayList<Produto>();

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido.");
        }
        if (contemProduto(produto.getId())) {
            throw new IllegalArgumentException("Já existe produto com esse ID.");
        }
        produtos.add(produto);
    }

    public Produto buscarProduto(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }

    public Produto removerProduto(int id) {
        Produto produto = buscarProduto(id);
        if (produto != null) {
            produtos.remove(produto);
        }
        return produto;
    }

    public List<Produto> listarProdutos() {
        return new ArrayList<Produto>(produtos);
    }

    public boolean estaVazio() {
        return produtos.isEmpty();
    }

    public boolean contemProduto(int id) {
        return buscarProduto(id) != null;
    }
}
