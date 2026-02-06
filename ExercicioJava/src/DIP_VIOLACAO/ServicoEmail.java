package DIP_VIOLACAO;

public class ServicoEmail implements Comunicador{

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando via Email: " + mensagem);
    }
}
