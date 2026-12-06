package produtos;

import java.util.ArrayList;
import java.util.List;

public class Estoque implements OperacoesEstoque {
    private List<Produto> produtos = new ArrayList<Produto>();

    @Override
    public void adicionarProduto(Produto produto) throws ProdutoJaExisteException {
        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido.");
        }
        if (contemProduto(produto.getId())) {
            throw new ProdutoJaExisteException("Já existe produto com esse ID.");
        }
        if (produtos.contains(produto)) {
            throw new ProdutoJaExisteException("Já existe produto com esse nome.");
        }
        produtos.add(produto);
    }

    @Override
    public Produto buscarProduto(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }

    @Override
    public List<Produto> pesquisarPorNome(String nome) {
        List<Produto> resultado = new ArrayList<Produto>();
        String busca = "";
        if (nome != null) {
            busca = nome.trim().toLowerCase();
        }
        for (Produto produto : produtos) {
            if (produto.getNome().toLowerCase().contains(busca)) {
                resultado.add(produto);
            }
        }
        return resultado;
    }

    @Override
    public Produto removerProduto(int id) {
        Produto produto = buscarProduto(id);
        if (produto != null) {
            produtos.remove(produto);
        }
        return produto;
    }

    @Override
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