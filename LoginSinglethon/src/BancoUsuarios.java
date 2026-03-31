import java.util.HashMap;
import java.util.Map;

/**
 * Classe Singleton que simula um banco de dados de usuários.
 * 
 * Armazena os usuários e senhas cadastrados no sistema.
 * Também implementa o padrão Singleton para garantir que
 * exista apenas uma base de dados em toda a aplicação.
 */
public class BancoUsuarios {

    // ========== ESTRUTURA SINGLETON ==========
    private static BancoUsuarios instancia;

    // Mapa que simula a tabela de usuários (usuario -> senha)
    private Map<String, String> usuarios;

    // Construtor PRIVADO
    private BancoUsuarios() {
        usuarios = new HashMap<>();

        // Usuários pré-cadastrados para simulação
        usuarios.put("admin", "admin123");
        usuarios.put("joao", "senha456");
        usuarios.put("maria", "maria789");
        usuarios.put("aluno", "ifgoiano");

        System.out.println("[Singleton] Banco de usuários carregado com "
                         + usuarios.size() + " usuários.");
    }

    // Método de acesso global
    public static synchronized BancoUsuarios getInstancia() {
        if (instancia == null) {
            instancia = new BancoUsuarios();
        }
        return instancia;
    }

    // ========== MÉTODOS ==========

    /**
     * Valida se o usuário e senha conferem.
     */
    public boolean validarCredenciais(String usuario, String senha) {
        if (usuario == null || senha == null) {
            return false;
        }

        String senhaArmazenada = usuarios.get(usuario.toLowerCase().trim());
        return senhaArmazenada != null && senhaArmazenada.equals(senha);
    }

    /**
     * Verifica se o usuário existe no sistema.
     */
    public boolean existeUsuario(String usuario) {
        if (usuario == null) return false;
        return usuarios.containsKey(usuario.toLowerCase().trim());
    }
}