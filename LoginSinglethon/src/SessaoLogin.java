import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class SessaoLogin {

  
    private static SessaoLogin instancia;

    private String usuarioLogado;
    private boolean logado;
    private String horarioLogin;
    private int tentativasRestantes;

    private static final int MAX_TENTATIVAS = 3;

    private SessaoLogin() {
        this.usuarioLogado = null;
        this.logado = false;
        this.horarioLogin = null;
        this.tentativasRestantes = MAX_TENTATIVAS;
        System.out.println("[Singleton] Instância de SessaoLogin criada.");
    }

    public static synchronized SessaoLogin getInstancia() {
        if (instancia == null) {
            instancia = new SessaoLogin();
        }
        return instancia;
    }

    
    /**
     * 
     * @param usuario        
     * @param senha           
     * @param captchaDigitado 
     * @param captchaGerado   
     * @return 
     */
    public boolean login(String usuario, String senha, 
                         String captchaDigitado, String captchaGerado) {

        if (logado) {
            System.out.println("\n✘ Já existe um usuário logado: " + usuarioLogado);
            System.out.println("  Faça logout antes de entrar com outra conta.");
            return false;
        }

        // Regra 2: Ainda tem tentativas?
        if (tentativasRestantes <= 0) {
            System.out.println("\n✘ Número máximo de tentativas excedido!");
            System.out.println("  O sistema foi bloqueado por segurança.");
            System.out.println("  Reinicie a aplicação para tentar novamente.");
            return false;
        }

       
        if (!GeradorCaptcha.validarCaptcha(captchaDigitado, captchaGerado)) {
            tentativasRestantes--;
            System.out.println("\n✘ Código de verificação INCORRETO!");
            System.out.println("  Isso indica que você pode ser um bot.");
            System.out.println("  Tentativas restantes: " + tentativasRestantes);
            return false;
        }


        BancoUsuarios banco = BancoUsuarios.getInstancia();
        if (!banco.validarCredenciais(usuario, senha)) {
            tentativasRestantes--;
            System.out.println("\n✘ Usuário ou senha incorretos!");
            System.out.println("  Tentativas restantes: " + tentativasRestantes);
            return false;
        }

        this.usuarioLogado = usuario;
        this.logado = true;
        this.horarioLogin = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        this.tentativasRestantes = MAX_TENTATIVAS; // Reset das tentativas

        System.out.println("\n✔ Login realizado com sucesso!");
        System.out.println("  Usuário: " + usuarioLogado);
        System.out.println("  Horário: " + horarioLogin);
        return true;
    }

    public void logout() {
        if (!logado) {
            System.out.println("\n✘ Nenhum usuário está logado no momento.");
            return;
        }

        System.out.println("\n✔ Logout realizado com sucesso!");
        System.out.println("  Usuário '" + usuarioLogado + "' desconectado.");

        this.usuarioLogado = null;
        this.logado = false;
        this.horarioLogin = null;
        this.tentativasRestantes = MAX_TENTATIVAS;
    }

   

    public boolean isLogado() {
        return logado;
    }

    public String getUsuarioLogado() {
        return usuarioLogado;
    }

    public String getHorarioLogin() {
        return horarioLogin;
    }

    public int getTentativasRestantes() {
        return tentativasRestantes;
    }
}