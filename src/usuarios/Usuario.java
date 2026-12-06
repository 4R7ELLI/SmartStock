package usuarios;

public class Usuario {
    private String nome;
    private String email;
    private String senha;

    public Usuario(String nome, String email, String senha) {
        setNome(nome);
        setEmail(email);
        setSenha(senha);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        if (contemCaractereInvalido(nome)) {
            throw new IllegalArgumentException("O nome não pode conter '#' ou quebras de linha.");
        }
        this.nome = nome.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
        String emailNormalizado = email.trim().toLowerCase();
        if (emailNormalizado.isEmpty() || !emailNormalizado.contains("@")
                || !emailNormalizado.contains(".") || emailNormalizado.contains(" ")
                || contemCaractereInvalido(emailNormalizado)) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
        this.email = emailNormalizado;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        if (senha == null || senha.trim().length() < 4) {
            throw new IllegalArgumentException("A senha deve ter pelo menos 4 caracteres.");
        }
        if (contemCaractereInvalido(senha)) {
            throw new IllegalArgumentException("A senha não pode conter '#' ou quebras de linha.");
        }
        this.senha = senha;
    }

    private boolean contemCaractereInvalido(String valor) {
        return valor.contains("#") || valor.contains("\n") || valor.contains("\r");
    }

    public boolean validarSenha(String senha) {
        return this.senha.equals(senha);
    }

    public boolean isAdministrador() {
        return false;
    }

    // Dois usuários são iguais quando têm o mesmo e-mail.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Usuario)) {
            return false;
        }
        Usuario outro = (Usuario) obj;
        return email.equals(outro.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }

    @Override
    public String toString() {
        return nome + " (" + email + ")";
    }
}