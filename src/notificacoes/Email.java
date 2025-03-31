package notificacoes;

public class Email implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem, String destinatario) {
        System.out.println("[E-MAIL] Enviando para " + destinatario + ": " + mensagem);
    }
    
    @Override
    public void receberNotificacao() {
        System.out.println("[E-MAIL] Notificação recebida!");
    }
}