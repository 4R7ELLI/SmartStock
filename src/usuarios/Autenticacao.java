package usuarios;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Autenticacao {
    private List<Usuario> usuarios;
    private RepositorioUsuarios repositorio;

    public Autenticacao() {
        this(new RepositorioUsuarios());
    }

    public Autenticacao(String nomeAdmin, String emailAdmin, String senhaAdmin) {
        this();
        cadastrarAdministrador(nomeAdmin, emailAdmin, senhaAdmin);
    }

    public Autenticacao(RepositorioUsuarios repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException("O repositório é obrigatório.");
        }
        this.repositorio = repositorio;
        this.usuarios = new ArrayList<Usuario>();
        this.usuarios.addAll(repositorio.carregar());
    }

    public Usuario cadastrarUsuario(String nome, String email, String senha) {
        validarEmailDisponivel(email);
        Usuario usuario = new Usuario(nome, email, senha);
        usuarios.add(usuario);
        salvarUsuarios();
        return usuario;
    }

    public Administrador cadastrarAdministrador(String nome, String email, String senha) {
        if (email != null) {
            String emailNormalizado = email.trim().toLowerCase();
            for (Usuario usuario : usuarios) {
                if (usuario.isAdministrador()
                        && usuario.getEmail().equals(emailNormalizado)
                        && usuario.validarSenha(senha)) {
                    return (Administrador) usuario;
                }
            }
        }
        validarEmailDisponivel(email);
        Administrador administrador = new Administrador(nome, email, senha);
        usuarios.add(administrador);
        salvarUsuarios();
        return administrador;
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

    public List<Usuario> listarUsuarios() {
        return new ArrayList<Usuario>(usuarios);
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
