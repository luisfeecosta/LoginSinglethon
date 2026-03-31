import java.util.Scanner;

/**
 * Classe principal da aplicação - Interface de Login via Console.
 * 
 * Esta classe demonstra o uso do padrão Singleton na prática.
 * Toda vez que chamamos SessaoLogin.getInstancia(), recebemos
 * a MESMA instância, garantindo que exista apenas UMA sessão
 * de login ativa em toda a aplicação.
 * 
 * Funcionalidades:
 * 1. Realizar login (com verificação CAPTCHA anti-bot)
 * 2. Verificar status da sessão
 * 3. Realizar logout
 * 4. Demonstrar que o Singleton funciona (mesma instância)
 */
public class TelaLogin {

    private Scanner scanner;

    public TelaLogin() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Método main - ponto de entrada da aplicação.
     */
    public static void main(String[] args) {
        TelaLogin tela = new TelaLogin();
        tela.iniciar();
    }

    /**
     * Loop principal do menu.
     */
    public void iniciar() {
        int opcao = -1;

        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE LOGIN - PADRÃO SINGLETON   ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println();

        // Inicialização dos Singletons (mostra mensagens de criação)
        System.out.println("Inicializando o sistema...");
        SessaoLogin.getInstancia();
        BancoUsuarios.getInstancia();
        System.out.println();

        System.out.println("Usuários disponíveis para teste:");
        System.out.println("  admin / admin123");
        System.out.println("  joao  / senha456");
        System.out.println("  maria / maria789");
        System.out.println("  aluno / ifgoiano");

        while (opcao != 0) {
            exibirMenu();

            try {
                System.out.print("Escolha uma opção: ");
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("\n✘ Opção inválida! Digite um número.\n");
                continue;
            }

            System.out.println();

            switch (opcao) {
                case 1:
                    realizarLogin();
                    break;
                case 2:
                    verificarStatus();
                    break;
                case 3:
                    realizarLogout();
                    break;
                case 4:
                    demonstrarSingleton();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("✘ Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }

    /**
     * Exibe o menu de opções.
     */
    private void exibirMenu() {
        SessaoLogin sessao = SessaoLogin.getInstancia();
        String statusBarra = sessao.isLogado()
                ? " [Logado: " + sessao.getUsuarioLogado() + "]"
                : " [Desconectado]";

        System.out.println("\n┌────────────────────────────────────────────┐");
        System.out.println("│          MENU PRINCIPAL" + statusBarra);
        System.out.println("├────────────────────────────────────────────┤");
        System.out.println("│  1. Realizar Login                        │");
        System.out.println("│  2. Verificar Status da Sessão            │");
        System.out.println("│  3. Realizar Logout                       │");
        System.out.println("│  4. Demonstrar Singleton (mesma instância)│");
        System.out.println("│  0. Sair                                  │");
        System.out.println("└────────────────────────────────────────────┘");
    }

    /**
     * Opção 1: Realizar login com verificação CAPTCHA.
     */
    private void realizarLogin() {
        System.out.println("══════════ REALIZAR LOGIN ══════════");

        SessaoLogin sessao = SessaoLogin.getInstancia();

        // Verifica se já está logado
        if (sessao.isLogado()) {
            System.out.println("\n✘ Já existe um usuário logado: " + sessao.getUsuarioLogado());
            System.out.println("  Faça logout primeiro (opção 3).");
            return;
        }

        // Verifica se ainda tem tentativas
        if (sessao.getTentativasRestantes() <= 0) {
            System.out.println("\n✘ Sistema bloqueado! Máximo de tentativas excedido.");
            return;
        }

        // Pedir nome de usuário
        System.out.print("\nNome de usuário: ");
        String usuario = scanner.nextLine();

        // Pedir senha
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        // Gerar e exibir o CAPTCHA
        String captchaGerado = GeradorCaptcha.gerarCodigo();
        System.out.println();
        exibirCaptcha(captchaGerado);

        // Pedir que o usuário digite o CAPTCHA
        System.out.print("\nDigite o código acima: ");
        String captchaDigitado = scanner.nextLine();

        // Tentar fazer login
        sessao.login(usuario, senha, captchaDigitado, captchaGerado);
    }

    /**
     * Exibe o código CAPTCHA de forma estilizada no console.
     */
    private void exibirCaptcha(String codigo) {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│   VERIFICAÇÃO DE SEGURANÇA (Anti-Bot)   │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│                                         │");
        System.out.println("│     Digite o código:  [ " + codigo + " ]       │");
        System.out.println("│                                         │");
        System.out.println("│  (números, letras e símbolos aleatórios)│");
        System.out.println("└─────────────────────────────────────────┘");
    }

    /**
     * Opção 2: Verificar o status atual da sessão.
     */
    private void verificarStatus() {
        System.out.println("══════════ STATUS DA SESSÃO ══════════");

        SessaoLogin sessao = SessaoLogin.getInstancia();

        System.out.println("  Instância Singleton: " + sessao.hashCode());
        System.out.println("  Logado: " + (sessao.isLogado() ? "Sim" : "Não"));

        if (sessao.isLogado()) {
            System.out.println("  Usuário: " + sessao.getUsuarioLogado());
            System.out.println("  Horário do login: " + sessao.getHorarioLogin());
        }

        System.out.println("  Tentativas restantes: " + sessao.getTentativasRestantes());
    }

    /**
     * Opção 3: Realizar logout.
     */
    private void realizarLogout() {
        System.out.println("══════════ REALIZAR LOGOUT ══════════");
        SessaoLogin sessao = SessaoLogin.getInstancia();
        sessao.logout();
    }

    /**
     * Opção 4: Demonstrar que o padrão Singleton garante a mesma instância.
     */
    private void demonstrarSingleton() {
        System.out.println("══════════ DEMONSTRAÇÃO DO SINGLETON ══════════");
        System.out.println();

        // Obtém a instância de 3 "pontos diferentes" da aplicação
        SessaoLogin sessao1 = SessaoLogin.getInstancia();
        SessaoLogin sessao2 = SessaoLogin.getInstancia();
        SessaoLogin sessao3 = SessaoLogin.getInstancia();

        System.out.println("Obtendo SessaoLogin.getInstancia() em 3 locais diferentes:");
        System.out.println();
        System.out.println("  sessao1 hashCode: " + sessao1.hashCode());
        System.out.println("  sessao2 hashCode: " + sessao2.hashCode());
        System.out.println("  sessao3 hashCode: " + sessao3.hashCode());
        System.out.println();
        System.out.println("  sessao1 == sessao2 ? " + (sessao1 == sessao2));
        System.out.println("  sessao2 == sessao3 ? " + (sessao2 == sessao3));
        System.out.println("  sessao1 == sessao3 ? " + (sessao1 == sessao3));
        System.out.println();

        if (sessao1 == sessao2 && sessao2 == sessao3) {
            System.out.println("✔ CONFIRMADO: Todas as referências apontam para a");
            System.out.println("  MESMA instância! O padrão Singleton está funcionando.");
            System.out.println();
            System.out.println("  Isso significa que não importa de onde eu chame");
            System.out.println("  getInstancia(), eu sempre recebo o MESMO objeto.");
            System.out.println("  Existe apenas UMA sessão de login na aplicação inteira.");
        }

        // Demonstrar com o BancoUsuarios também
        System.out.println();
        System.out.println("  --- BancoUsuarios também é Singleton ---");
        BancoUsuarios banco1 = BancoUsuarios.getInstancia();
        BancoUsuarios banco2 = BancoUsuarios.getInstancia();
        System.out.println("  banco1 == banco2 ? " + (banco1 == banco2) + " (hashCode: " + banco1.hashCode() + ")");
    }
}