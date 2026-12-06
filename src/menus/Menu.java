package menus;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import compras.Compra;
import compras.GerenciadorCompras;
import produtos.Estoque;
import produtos.Produto;
import produtos.ProdutoJaExisteException;
import produtos.RepositorioProdutos;
import usuarios.Autenticacao;
import usuarios.Usuario;

public class Menu {
    private Scanner scanner;
    private Autenticacao autenticacao;
    private Estoque estoque;
    private RepositorioProdutos repositorio;
    private GerenciadorCompras compras;

    public Menu(Scanner scanner, Autenticacao autenticacao, Estoque estoque,
                RepositorioProdutos repositorio, GerenciadorCompras compras) {
        this.scanner = scanner;
        this.autenticacao = autenticacao;
        this.estoque = estoque;
        this.repositorio = repositorio;
        this.compras = compras;
    }

    public void iniciar() {
        boolean executando = true;
        while (executando) {
            System.out.println("\n=== SMARTSTOCK ===");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Entrar");
            System.out.println("0. Sair");

            try {
                switch (lerInteiro("Opção: ")) {
                    case 1:
                        cadastrarCliente();
                        break;
                    case 2:
                        fazerLogin();
                        break;
                    case 0:
                        salvarDados();
                        executando = false;
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        System.out.println("Até logo!");
    }

    private void cadastrarCliente() {
        String nome = lerTexto("Nome: ");
        String email = lerTexto("E-mail: ");
        String senha = lerTexto("Senha (mínimo 4 caracteres): ");
        autenticacao.cadastrarUsuario(nome, email, senha);
        System.out.println("Cadastro realizado.");
    }

    private void fazerLogin() {
        String email = lerTexto("E-mail: ");
        String senha = lerTexto("Senha: ");
        Usuario usuario = autenticacao.login(email, senha);

        if (usuario == null) {
            System.out.println("E-mail ou senha incorretos.");
            return;
        }
        System.out.println("Bem-vindo(a), " + usuario.getNome() + "!");
        if (usuario.isAdministrador()) {
            menuAdministrador();
        } else {
            menuCliente(usuario);
        }
    }

    private void menuAdministrador() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n=== ADMINISTRAÇÃO ===");
            System.out.println("1. Cadastrar produto");
            System.out.println("2. Editar produto");
            System.out.println("3. Excluir produto");
            System.out.println("4. Consultar estoque");
            System.out.println("5. Pesquisar produto");
            System.out.println("6. Salvar dados");
            System.out.println("0. Sair da conta");

            try {
                switch (lerInteiro("Opção: ")) {
                    case 1:
                        cadastrarProduto();
                        break;
                    case 2:
                        editarProduto();
                        break;
                    case 3:
                        excluirProduto();
                        break;
                    case 4:
                        mostrar(estoque.listarProdutos());
                        break;
                    case 5:
                        mostrar(estoque.pesquisarPorNome(lerTexto("Nome do produto: ")));
                        break;
                    case 6:
                        salvarDados();
                        break;
                    case 0:
                        voltar = true;
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void menuCliente(Usuario cliente) {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n=== CLIENTE ===");
            System.out.println("1. Ver produtos");
            System.out.println("2. Comprar produto");
            System.out.println("3. Ver minhas compras");
            System.out.println("0. Sair da conta");

            try {
                switch (lerInteiro("Opção: ")) {
                    case 1:
                        mostrar(estoque.listarProdutos());
                        break;
                    case 2:
                        List<Produto> disponiveis = estoque.listarProdutos();
                        if (disponiveis.isEmpty()) {
                            System.out.println("Nenhum produto encontrado.");
                            break;
                        }
                        mostrar(disponiveis);
                        int id = lerInteiro("ID do produto: ");
                        int quantidade = lerInteiro("Quantidade: ");
                        Compra compra = compras.realizarCompra(cliente, id, quantidade);
                        System.out.println(String.format("Compra realizada. Total: R$ %.2f", compra.getTotal()));
                        break;
                    case 3:
                        List<Compra> minhasCompras = compras.listarComprasDoCliente(cliente);
                        if (minhasCompras.isEmpty()) {
                            System.out.println("Você ainda não realizou nenhuma compra.");
                        } else {
                            for (Compra c : minhasCompras) {
                                System.out.println(c);
                            }
                        }
                        break;
                    case 0:
                        voltar = true;
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void cadastrarProduto() {
        String nome = lerTexto("Nome: ");
        String descricao = lerTexto("Descrição: ");
        double preco = lerDecimal("Preço: ");
        int quantidade = lerInteiro("Quantidade inicial: ");
        try {
            Produto produto = new Produto(estoque.gerarId(), nome, descricao, preco, quantidade);
            estoque.adicionarProduto(produto);
            System.out.println("Produto cadastrado: " + produto);
        } catch (ProdutoJaExisteException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void editarProduto() {
        List<Produto> produtos = estoque.listarProdutos();
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
            return;
        }
        mostrar(produtos);
        Produto produto = estoque.buscarProduto(lerInteiro("ID do produto a editar: "));
        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        String novoNome = lerTexto("Novo nome: ");
        String novaDescricao = lerTexto("Nova descrição: ");
        double novoPreco = lerDecimal("Novo preço: ");
        int novaQuantidade = lerInteiro("Nova quantidade em estoque: ");

        if (novoNome.isEmpty()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        if (novoPreco <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }
        if (novaQuantidade < 0) {
            throw new IllegalArgumentException("O estoque não pode ser negativo.");
        }
        for (Produto existente : produtos) {
            if (existente.getId() != produto.getId()
                    && existente.getNome().equalsIgnoreCase(novoNome)) {
                throw new IllegalArgumentException("Já existe produto com esse nome.");
            }
        }

        produto.setNome(novoNome);
        produto.setDescricao(novaDescricao);
        produto.setPreco(novoPreco);
        produto.setQuantidadeEstoque(novaQuantidade);
        System.out.println("Produto atualizado.");
    }

    private void excluirProduto() {
        List<Produto> produtos = estoque.listarProdutos();
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
            return;
        }
        mostrar(produtos);
        if (estoque.removerProduto(lerInteiro("ID do produto a excluir: ")) != null) {
            System.out.println("Produto excluído.");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    private void salvarDados() {
        try {
            repositorio.salvar(estoque.listarProdutos());
            System.out.println("Dados salvos.");
        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados: " + e.getMessage());
        }
    }

    private void mostrar(List<Produto> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
            return;
        }
        for (Produto produto : lista) {
            System.out.println(produto);
        }
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private double lerDecimal(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor numérico válido.");
            }
        }
    }
}