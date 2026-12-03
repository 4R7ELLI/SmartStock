package produtos;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Estoque {
    private final Map<Integer, Produto> produtos = new LinkedHashMap<>();

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido.");
        }
        if (produtos.containsKey(produto.getId())) {
            throw new IllegalArgumentException("Já existe produto com esse ID.");
        }
        produtos.put(produto.getId(), produto);
    }

    public Produto buscarProduto(int id) {
        return produtos.get(id);
    }

    public Produto removerProduto(int id) {
        return produtos.remove(id);
    }

    public Collection<Produto> listarProdutos() {
        return Collections.unmodifiableCollection(produtos.values());
    }

    public boolean estaVazio() {
        return produtos.isEmpty();
    }

    public boolean contemProduto(int id) {
        return produtos.containsKey(id);
    }
}
