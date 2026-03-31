import java.security.SecureRandom;


public class GeradorCaptcha {

    
    private static final String CARACTERES = "ABCDEFGHJKLMNPQRSTUVWXYZ"
                                           + "23456789"
                                           + "@#$%&*!";

   
    private static final int TAMANHO_CAPTCHA = 6;

   
    private static final SecureRandom random = new SecureRandom();

    /**
     * 
     * 
     * @return 
     */
    public static String gerarCodigo() {
        StringBuilder captcha = new StringBuilder();

        for (int i = 0; i < TAMANHO_CAPTCHA; i++) {
            int indice = random.nextInt(CARACTERES.length());
            captcha.append(CARACTERES.charAt(indice));
        }

        return captcha.toString();
    }

    /**
     * 
     *
     * 
     * @param digitado 
     * @param gerado  
     * @return 
     */
    public static boolean validarCaptcha(String digitado, String gerado) {
        if (digitado == null || gerado == null) {
            return false;
        }
       
        return digitado.equals(gerado);
    }
}