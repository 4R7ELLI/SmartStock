package principal;

import java.util.Scanner;

import compras.GerenciadorCompras;
import menus.Menu;
import produtos.GerenciadorProdutos;
import usuarios.Autenticacao;

public class Main {
    public static void main(String[] args) {
        new Main().iniciar();
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);

        Autenticacao autenticacao = new Autenticacao();
        GerenciadorProdutos gerenciadorProdutos = new GerenciadorProdutos();
        GerenciadorCompras gerenciadorCompras =
                new GerenciadorCompras(gerenciadorProdutos);

        // Credenciais iniciais para o primeiro acesso administrativo.
        autenticacao.cadastrarAdministrador(
                "Administrador",
                "admin@smartstock.com",
                "admin123"
        );

        Menu menu = new Menu(
                scanner,
                autenticacao,
                gerenciadorProdutos,
                gerenciadorCompras
        );
        menu.iniciar();
        scanner.close();
    }
}
