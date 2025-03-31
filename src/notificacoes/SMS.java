package notificacoes;

public class SMS implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem, String destinatario) {
        System.out.println("[SMS] Enviando para " + destinatario + ": " + mensagem);
    }
    
    @Override
    public void receberNotificacao() {
        System.out.println("[SMS] Notificação recebida!");
    }
}