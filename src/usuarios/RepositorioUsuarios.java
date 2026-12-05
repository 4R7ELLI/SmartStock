package usuarios;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

// Esta classe concentra a persistência em texto; Autenticacao cuida das regras.
public class RepositorioUsuarios {
    private Path arquivo;

    public RepositorioUsuarios() {
        this("dados/usuarios.txt");
    }

    public RepositorioUsuarios(String caminho) {
        if (caminho == null || caminho.trim().isEmpty()) {
            throw new IllegalArgumentException("O caminho do arquivo é obrigatório.");
        }
        this.arquivo = Paths.get(caminho);
    }

    public List<Usuario> carregar() {
        List<Usuario> usuarios = new ArrayList<Usuario>();
        File arquivoFisico = arquivo.toFile();
        if (!arquivoFisico.exists()) {
            return usuarios;
        }

        try (BufferedReader leitor = new BufferedReader(new FileReader(arquivoFisico, StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                String[] campos = linha.split("\\|", -1);
                if (campos.length != 4) {
                    throw new IOException("Registro de usuário inválido.");
                }
                String nome = decodificar(campos[1]);
                String email = decodificar(campos[2]);
                String senha = decodificar(campos[3]);
                if ("A".equals(campos[0])) {
                    usuarios.add(new Administrador(nome, email, senha));
                } else if ("U".equals(campos[0])) {
                    usuarios.add(new Usuario(nome, email, senha));
                } else {
                    throw new IOException("Tipo de usuário desconhecido.");
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            throw new IllegalStateException("Não foi possível carregar os usuários.", e);
        }
        return usuarios;
    }

    public void salvar(List<Usuario> usuarios) throws IOException {
        Path pasta = arquivo.getParent();
        if (pasta != null) {
            pasta.toFile().mkdirs();
        }

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(arquivo.toFile(), StandardCharsets.UTF_8))) {
            for (Usuario usuario : usuarios) {
                String tipo = usuario.isAdministrador() ? "A" : "U";
                escritor.write(tipo + "|" + codificar(usuario.getNome()) + "|"
                        + codificar(usuario.getEmail()) + "|" + codificar(usuario.getSenha()));
                escritor.newLine();
            }
        }
    }

    private String codificar(String valor) {
        return Base64.getEncoder().encodeToString(valor.getBytes(StandardCharsets.UTF_8));
    }

    private String decodificar(String valor) {
        return new String(Base64.getDecoder().decode(valor), StandardCharsets.UTF_8);
    }
}
