package produtos;

import java.math.BigDecimal;
import java.util.Collection;

public class GerenciadorProdutos {
    private final Estoque estoque;
    private int proximoId = 1;

    public GerenciadorProdutos() {
        this(new Estoque());
    }

    public GerenciadorProdutos(Estoque estoque) {
        if (estoque == null) {
            throw new IllegalArgumentException("O estoque é obrigatório.");
        }
        this.estoque = estoque;
    }

    public Produto cadastrarProduto(String nome, String descricao,
                                    BigDecimal preco, int quantidade) {
        Produto produto = new Produto(
                gerarId(), nome, descricao, preco, quantidade
        );
        estoque.adicionarProduto(produto);
        return produto;
    }

    public Produto cadastrarProduto(String nome, BigDecimal preco, int quantidade) {
        return cadastrarProduto(nome, "", preco, quantidade);
    }

    public boolean editarProduto(int id, String nome, String descricao,
                                 BigDecimal preco, int quantidade) {
        Produto produto = estoque.buscarProduto(id);
        if (produto == null) {
            return false;
        }

        produto.setNome(nome);
        produto.setDescricao(descricao);
        produto.setPreco(preco);
        produto.setQuantidadeEstoque(quantidade);
        return true;
    }

    public boolean excluirProduto(int id) {
        return estoque.removerProduto(id) != null;
    }

    public Produto buscarProduto(int id) {
        return estoque.buscarProduto(id);
    }

    public Collection<Produto> listarProdutos() {
        return estoque.listarProdutos();
    }

    public Estoque getEstoque() {
        return estoque;
    }

    private int gerarId() {
        while (estoque.contemProduto(proximoId)) {
            proximoId++;
        }
        return proximoId++;
    }
}
