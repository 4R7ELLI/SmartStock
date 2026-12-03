package usuarios;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Autenticacao {
    private final Map<String, Usuario> usuarios = new LinkedHashMap<>();

    public Autenticacao() {
    }

    public Autenticacao(String nomeAdmin, String emailAdmin, String senhaAdmin) {
        cadastrarAdministrador(nomeAdmin, emailAdmin, senhaAdmin);
    }

    public Usuario cadastrarUsuario(String nome, String email, String senha) {
        validarEmailDisponivel(email);
        Usuario usuario = new Usuario(nome, email, senha);
        usuarios.put(usuario.getEmail(), usuario);
        return usuario;
    }

    public Administrador cadastrarAdministrador(String nome, String email, String senha) {
        validarEmailDisponivel(email);
        Administrador administrador = new Administrador(nome, email, senha);
        usuarios.put(administrador.getEmail(), administrador);
        return administrador;
    }

    public Usuario login(String email, String senha) {
        if (email == null || senha == null) {
            return null;
        }

        Usuario usuario = usuarios.get(email.trim().toLowerCase());
        return usuario != null && usuario.validarSenha(senha) ? usuario : null;
    }

    public Collection<Usuario> listarUsuarios() {
        return java.util.Collections.unmodifiableCollection(usuarios.values());
    }

    private void validarEmailDisponivel(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail é obrigatório.");
        }
        if (usuarios.containsKey(email.trim().toLowerCase())) {
            throw new IllegalArgumentException("Já existe um usuário com esse e-mail.");
        }
    }
}
