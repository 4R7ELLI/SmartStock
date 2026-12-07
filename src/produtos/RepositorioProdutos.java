package produtos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Formato de cada linha: id#nome#descricao#preco#quantidadeEstoque
public class RepositorioProdutos {
    private String caminho;

    public RepositorioProdutos() {
        this("produtos.txt");
    }

    public RepositorioProdutos(String caminho) {
        if (caminho == null || caminho.trim().isEmpty()) {
            throw new IllegalArgumentException("O caminho do arquivo é obrigatório.");
        }
        this.caminho = caminho;
    }

    public List<Produto> carregar() {
        List<Produto> produtos = new ArrayList<Produto>();
        File arquivo = new File(caminho);
        if (!arquivo.exists()) {
            // Primeira execução: o arquivo ainda não existe.
            return produtos;
        }
        try (BufferedReader leitor = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] campos = linha.split("#", -1);
                if (campos.length != 5) {
                    throw new IOException("Registro de produto inválido.");
                }
                int id = Integer.parseInt(campos[0].trim());
                String nome = campos[1];
                String descricao = campos[2];
                double preco = Double.parseDouble(campos[3].trim().replace(",", "."));
                int quantidade = Integer.parseInt(campos[4].trim());
                produtos.add(new Produto(id, nome, descricao, preco, quantidade));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível carregar os produtos.", e);
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Dados inválidos no arquivo de produtos.", e);
        }
        return produtos;
    }

    public void carregar(OperacoesEstoque estoque) {
        if (estoque == null) {
            throw new IllegalArgumentException("O estoque é obrigatório.");
        }
        for (Produto produto : carregar()) {
            try {
                estoque.adicionarProduto(produto);
            } catch (ProdutoJaExisteException e) {
                throw new IllegalStateException("Produto duplicado no arquivo de produtos.", e);
            }
        }
    }

    public void salvar(List<Produto> produtos) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(caminho))) {
            for (Produto produto : produtos) {
                escritor.write(produto.getId() + "#"
                        + produto.getNome() + "#"
                        + produto.getDescricao() + "#"
                        + produto.getPreco() + "#"
                        + produto.getQuantidadeEstoque());
                escritor.newLine();
            }
        }
    }
}