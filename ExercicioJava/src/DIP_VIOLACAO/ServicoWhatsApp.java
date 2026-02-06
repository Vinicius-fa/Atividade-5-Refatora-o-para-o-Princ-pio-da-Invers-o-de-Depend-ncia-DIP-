package DIP_VIOLACAO;

public class ServicoWhatsApp implements Comunicador{

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando via WhatsApp: " + mensagem);
    }
}
