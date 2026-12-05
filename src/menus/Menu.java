package menus;

import java.math.BigDecimal;
import java.util.Scanner;

import compras.Compra;
import compras.GerenciadorCompras;
import produtos.GerenciadorProdutos;
import produtos.Produto;
import usuarios.Autenticacao;
import usuarios.Usuario;

public class Menu {
    private Scanner scanner;
    private Autenticacao autenticacao;
    private GerenciadorProdutos produtos;
    private GerenciadorCompras compras;

    public Menu(Scanner scanner, Autenticacao autenticacao,
                GerenciadorProdutos produtos, GerenciadorCompras compras) {
        this.scanner = scanner;
        this.autenticacao = autenticacao;
        this.produtos = produtos;
        this.compras = compras;
    }

    public void iniciar() {
        boolean executando = true;

        while (executando) {
            System.out.println("\n=== SMARTSTOCK ===");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Entrar");
            System.out.println("0. Sair");
            int opcao = lerInteiro("Opção: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrarCliente();
                        break;
                    case 2:
                        Usuario usuario = fazerLogin();
                        if (usuario != null) {
                            if (usuario.isAdministrador()) {
                                menuAdministrador(usuario);
                            } else {
                                menuCliente(usuario);
                            }
                        }
                        break;
                    case 0:
                        executando = false;
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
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

    private Usuario fazerLogin() {
        String email = lerTexto("E-mail: ");
        String senha = lerTexto("Senha: ");
        Usuario usuario = autenticacao.login(email, senha);

        if (usuario == null) {
            System.out.println("E-mail ou senha incorretos.");
        } else {
            System.out.println("Bem-vindo(a), " + usuario.getNome() + "!");
        }
        return usuario;
    }

    private void menuAdministrador(Usuario admin) {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n=== ADMINISTRAÇÃO ===");
            System.out.println("1. Cadastrar produto");
            System.out.println("2. Editar produto");
            System.out.println("3. Excluir produto");
            System.out.println("4. Consultar estoque");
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
                        listarProdutos();
                        break;
                    case 0:
                        voltar = true;
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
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
                        listarProdutos();
                        break;
                    case 2:
                        listarProdutos();
                        int id = lerInteiro("ID do produto: ");
                        int quantidade = lerInteiro("Quantidade: ");
                        Compra compra = compras.realizarCompra(cliente, id, quantidade);
                        System.out.println("Compra realizada. Total: R$ " + compra.getTotal());
                        break;
                    case 3:
                        for (Compra compraCliente : compras.listarComprasDoCliente(cliente)) {
                            System.out.println(compraCliente);
                        }
                        break;
                    case 0:
                        voltar = true;
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void cadastrarProduto() {
        String nome = lerTexto("Nome: ");
        String descricao = lerTexto("Descrição: ");
        BigDecimal preco = lerDecimal("Preço: ");
        int quantidade = lerInteiro("Quantidade inicial: ");
        Produto produto = produtos.cadastrarProduto(nome, descricao, preco, quantidade);
        System.out.println("Produto cadastrado: " + produto);
    }

    private void editarProduto() {
        listarProdutos();
        int id = lerInteiro("ID do produto a editar: ");
        String nome = lerTexto("Novo nome: ");
        String descricao = lerTexto("Nova descrição: ");
        BigDecimal preco = lerDecimal("Novo preço: ");
        int quantidade = lerInteiro("Nova quantidade em estoque: ");

        if (produtos.editarProduto(id, nome, descricao, preco, quantidade)) {
            System.out.println("Produto atualizado.");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    private void excluirProduto() {
        listarProdutos();
        int id = lerInteiro("ID do produto a excluir: ");
        System.out.println(produtos.excluirProduto(id)
                ? "Produto excluído."
                : "Produto não encontrado.");
    }

    private void listarProdutos() {
        if (produtos.listarProdutos().isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto produto : produtos.listarProdutos()) {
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

    private BigDecimal lerDecimal(String mensagem) {
        while (true) {
            try {
                String valor = lerTexto(mensagem).replace(",", ".");
                return new BigDecimal(valor);
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor numérico válido.");
            }
        }
    }
}
