package produtos;

import java.math.BigDecimal;

public class Produto {
    private int id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private int quantidadeEstoque;

    public Produto(int id, String nome, String descricao,
                   BigDecimal preco, int quantidadeEstoque) {
        setId(id);
        setNome(nome);
        setDescricao(descricao);
        setPreco(preco);
        setQuantidadeEstoque(quantidadeEstoque);
    }

    public Produto(int id, String nome, BigDecimal preco, int quantidadeEstoque) {
        this(id, nome, "", preco, quantidadeEstoque);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID deve ser positivo.");
        }
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao == null ? "" : descricao.trim();
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }
        this.preco = preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque < 0) {
            throw new IllegalArgumentException("O estoque não pode ser negativo.");
        }
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public boolean temEstoque(int quantidade) {
        return quantidade > 0 && quantidadeEstoque >= quantidade;
    }

    public void retirarEstoque(int quantidade) {
        if (!temEstoque(quantidade)) {
            throw new IllegalArgumentException("Estoque insuficiente.");
        }
        quantidadeEstoque -= quantidade;
    }

    public void adicionarEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser positiva.");
        }
        quantidadeEstoque += quantidade;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | %s | %s | R$ %.2f | Estoque: %d",
                id, nome, descricao, preco, quantidadeEstoque
        );
    }
}
