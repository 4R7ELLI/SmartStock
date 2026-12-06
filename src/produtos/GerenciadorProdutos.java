package produtos;

import java.io.IOException;
import java.util.List;

public class GerenciadorProdutos {
    private Estoque estoque;
    private RepositorioProdutos repositorio;
    private int proximoId = 1;

    public GerenciadorProdutos() {
        this(new Estoque(), new RepositorioProdutos());
    }

    public GerenciadorProdutos(Estoque estoque, RepositorioProdutos repositorio) {
        if (estoque == null) {
            throw new IllegalArgumentException("O estoque é obrigatório.");
        }
        if (repositorio == null) {
            throw new IllegalArgumentException("O repositório é obrigatório.");
        }
        this.estoque = estoque;
        this.repositorio = repositorio;
        carregarProdutos();
    }

    public Produto cadastrarProduto(String nome, String descricao,
                                    double preco, int quantidade)
            throws ProdutoJaExisteException {
        Produto produto = new Produto(
                gerarId(), nome, descricao, preco, quantidade
        );
        estoque.adicionarProduto(produto);
        return produto;
    }

    public Produto cadastrarProduto(String nome, double preco, int quantidade)
            throws ProdutoJaExisteException {
        return cadastrarProduto(nome, "", preco, quantidade);
    }

    public boolean editarProduto(int id, String nome, String descricao,
                                 double preco, int quantidade) {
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

    public List<Produto> pesquisarPorNome(String nome) {
        return estoque.pesquisarPorNome(nome);
    }

    public List<Produto> listarProdutos() {
        return estoque.listarProdutos();
    }

    public void salvarProdutos() throws IOException {
        repositorio.salvar(estoque.listarProdutos());
    }

    public Estoque getEstoque() {
        return estoque;
    }

    private void carregarProdutos() {
        for (Produto produto : repositorio.carregar()) {
            try {
                estoque.adicionarProduto(produto);
            } catch (ProdutoJaExisteException e) {
                System.out.println("Produto repetido no arquivo foi ignorado: "
                        + produto.getNome());
            }
        }
    }

    private int gerarId() {
        while (estoque.contemProduto(proximoId)) {
            proximoId++;
        }
        return proximoId++;
    }
}