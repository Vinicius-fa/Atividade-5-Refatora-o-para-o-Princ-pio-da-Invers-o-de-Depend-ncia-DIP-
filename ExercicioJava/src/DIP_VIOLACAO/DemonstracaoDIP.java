package DIP_VIOLACAO;

public class DemonstracaoDIP {

    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("Demonstração Flexibilidade DIP");
        System.out.println("=".repeat(70));

        String emailUsuario = "usuario@techstore.com";

        // CENARIO 1: EMAIL
        System.out.println("\n CENARIO 1: Recuperação de senha via Email");
        System.out.println("-".repeat(70));
        RecuperadorDeSenha recuperadorEmail = new RecuperadorDeSenha(new ServicoEmail());
        recuperadorEmail.recuperar(emailUsuario);

        // CENARIO 2: SMS
        System.out.println("\n CENARIO 2: Recuperação de senha via SMS");
        System.out.println("-".repeat(70));
        RecuperadorDeSenha recuperadorSMS = new RecuperadorDeSenha(new ServicoSMS());
        recuperadorSMS.recuperar(emailUsuario);

        // CENARIO 3: WhatsApp
        System.out.println("\n CENARIO 3. Recuperação de senha via WhatsApp");
        System.out.println("-".repeat(70));
        RecuperadorDeSenha recuperadorWats = new RecuperadorDeSenha(new ServicoWhatsApp());
        recuperadorWats.recuperar(emailUsuario);
    }
}
