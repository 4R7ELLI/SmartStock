package produtos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Formato de cada linha: id#nome#descricao#preco#estoque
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
        BufferedReader leitor = null;
        try {
            leitor = new BufferedReader(new FileReader(caminho));
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] campos = linha.split("#");
                if (campos.length != 5) {
                    throw new IOException("Registro de produto inválido.");
                }
                int id = Integer.parseInt(campos[0]);
                double preco = Double.parseDouble(campos[3]);
                int quantidade = Integer.parseInt(campos[4]);
                produtos.add(new Produto(id, campos[1], campos[2], preco, quantidade));
            }
        } catch (FileNotFoundException e) {
            // Primeira execução: o arquivo ainda não existe.
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível carregar os produtos.", e);
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Dados inválidos no arquivo de produtos.", e);
        } finally {
            if (leitor != null) {
                try {
                    leitor.close();
                } catch (IOException e) {
                    System.out.println("Erro ao fechar o arquivo.");
                }
            }
        }
        return produtos;
    }

    public void salvar(List<Produto> produtos) throws IOException {
        BufferedWriter escritor = null;
        try {
            escritor = new BufferedWriter(new FileWriter(caminho));
            for (Produto produto : produtos) {
                escritor.write(produto.getId() + "#" + produto.getNome() + "#"
                        + produto.getDescricao() + "#" + produto.getPreco() + "#"
                        + produto.getQuantidadeEstoque());
                escritor.newLine();
            }
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
    }
}