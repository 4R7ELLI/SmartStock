package produtos;

import java.util.List;

public interface OperacoesEstoque {
    void adicionarProduto(Produto produto) throws ProdutoJaExisteException;

    Produto buscarProduto(int id);

    List<Produto> pesquisarPorNome(String nome);

    Produto removerProduto(int id);

    List<Produto> listarProdutos();

    boolean contemProduto(int id);

    int gerarId();
}