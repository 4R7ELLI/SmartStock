package principal;

import java.util.List;
import java.util.Scanner;

import compras.GerenciadorCompras;
import menus.Menu;
import produtos.Estoque;
import produtos.Produto;
import produtos.RepositorioProdutos;
import usuarios.Autenticacao;

public class Main {
    public static void main(String[] args) {
        new Main().iniciar();
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        try {
            Autenticacao autenticacao = new Autenticacao();
            Estoque estoque = new Estoque();
            RepositorioProdutos repositorioProdutos = new RepositorioProdutos();
            repositorioProdutos.carregar(estoque);

            GerenciadorCompras gerenciadorCompras = new GerenciadorCompras(estoque);

            // Credenciais iniciais para o primeiro acesso administrativo.
            autenticacao.cadastrarAdministrador(
                    "Administrador",
                    "admin@smartstock.com",
                    "admin123"
            );

            listarProdutos(estoque);

            System.out.println("\nAcesso do administrador: admin@smartstock.com / admin123");

            Menu menu = new Menu(
                    scanner,
                    autenticacao,
                    estoque,
                    repositorioProdutos,
                    gerenciadorCompras
            );
            menu.iniciar();
        } catch (IllegalStateException e) {
            System.out.println("Erro ao iniciar o sistema: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private void listarProdutos(Estoque estoque) {
        List<Produto> produtos = estoque.listarProdutos();

        System.out.println("=== PRODUTOS EM ESTOQUE ===");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }
}