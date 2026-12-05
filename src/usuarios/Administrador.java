package usuarios;

public class Administrador extends Usuario {

    // A especialização mantém os dados comuns em Usuario e redefine seu papel.
    public Administrador(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    // O papel é resolvido por polimorfismo, sem testar o tipo concreto do objeto.
    @Override
    public boolean isAdministrador() {
        return true;
    }
}
