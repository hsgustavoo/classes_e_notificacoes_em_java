package notificacoes;

public class PushNotification implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem, String destinatario) {
        System.out.println("[PUSH] Enviando para " + destinatario + ": " + mensagem);
    }
    
    @Override
    public void receberNotificacao() {
        System.out.println("[PUSH] Notificação recebida!");
    }
}