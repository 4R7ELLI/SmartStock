package usuarios;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Autenticacao {
    private List<Usuario> usuarios = new ArrayList<Usuario>();
    private RepositorioUsuarios repositorio;

    public Autenticacao() {
        this(new RepositorioUsuarios());
    }

    public Autenticacao(RepositorioUsuarios repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException("O repositório é obrigatório.");
        }
        this.repositorio = repositorio;
        usuarios.addAll(repositorio.carregar());
    }

    public Usuario cadastrarUsuario(String nome, String email, String senha) {
        validarEmailDisponivel(email);
        Usuario usuario = new Usuario(nome, email, senha);
        usuarios.add(usuario);
        try {
            salvarUsuarios();
        } catch (RuntimeException e) {
            usuarios.remove(usuario);
            throw e;
        }
        return usuario;
    }

    public void cadastrarAdministrador(String nome, String email, String senha) {
        Usuario existente = login(email, senha);
        if (existente != null && existente.isAdministrador()) {
            return;
        }
        validarEmailDisponivel(email);
        Administrador admin = new Administrador(nome, email, senha);
        usuarios.add(admin);
        try {
            salvarUsuarios();
        } catch (RuntimeException e) {
            usuarios.remove(admin);
            throw e;
        }
    }

    public Usuario login(String email, String senha) {
        if (email == null || senha == null) {
            return null;
        }
        String emailNormalizado = email.trim().toLowerCase();
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equals(emailNormalizado) && usuario.validarSenha(senha)) {
                return usuario;
            }
        }
        return null;
    }

    private void validarEmailDisponivel(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail é obrigatório.");
        }
        String emailNormalizado = email.trim().toLowerCase();
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equals(emailNormalizado)) {
                throw new IllegalArgumentException("Já existe um usuário com esse e-mail.");
            }
        }
    }

    private void salvarUsuarios() {
        try {
            repositorio.salvar(usuarios);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível salvar os usuários.", e);
        }
    }
}