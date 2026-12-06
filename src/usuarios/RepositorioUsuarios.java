package usuarios;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Esta classe concentra a persistência em texto; Autenticacao cuida das regras.
// Formato de cada linha: tipo#nome#email#senha (tipo A = administrador, U = usuário)
public class RepositorioUsuarios {
    private String caminho;

    public RepositorioUsuarios() {
        this("usuarios.txt");
    }

    public RepositorioUsuarios(String caminho) {
        if (caminho == null || caminho.trim().isEmpty()) {
            throw new IllegalArgumentException("O caminho do arquivo é obrigatório.");
        }
        this.caminho = caminho;
    }

    public List<Usuario> carregar() {
        List<Usuario> usuarios = new ArrayList<Usuario>();
        BufferedReader leitor = null;
        try {
            leitor = new BufferedReader(new FileReader(caminho));
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] campos = linha.split("#");
                if (campos.length != 4) {
                    throw new IOException("Registro de usuário inválido.");
                }
                if ("A".equals(campos[0])) {
                    usuarios.add(new Administrador(campos[1], campos[2], campos[3]));
                } else if ("U".equals(campos[0])) {
                    usuarios.add(new Usuario(campos[1], campos[2], campos[3]));
                } else {
                    throw new IOException("Tipo de usuário desconhecido.");
                }
            }
        } catch (FileNotFoundException e) {
            // Primeira execução: o arquivo ainda não existe.
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível carregar os usuários.", e);
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Dados inválidos no arquivo de usuários.", e);
        } finally {
            if (leitor != null) {
                try {
                    leitor.close();
                } catch (IOException e) {
                    System.out.println("Erro ao fechar o arquivo.");
                }
            }
        }
        return usuarios;
    }

    public void salvar(List<Usuario> usuarios) throws IOException {
        BufferedWriter escritor = null;
        try {
            escritor = new BufferedWriter(new FileWriter(caminho));
            for (Usuario usuario : usuarios) {
                String tipo = "U";
                if (usuario.isAdministrador()) {
                    tipo = "A";
                }
                escritor.write(tipo + "#" + usuario.getNome() + "#"
                        + usuario.getEmail() + "#" + usuario.getSenha());
                escritor.newLine();
            }
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
    }
}