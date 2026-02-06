package DIP_VIOLACAO;

public class ServicoSMS implements Comunicador{

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando via SMS: " + mensagem);
    }
}
