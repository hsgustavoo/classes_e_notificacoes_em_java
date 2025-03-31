package notificacoes;

public class MainNotificacoes {
    public static void main(String[] args) {
        Email email = new Email();
        SMS sms = new SMS();
        PushNotification push = new PushNotification();
        
        email.enviarNotificacao("Reunião amanhã às 10h", "chefe@empresa.com");
        email.receberNotificacao();
        email.exibirDestinatario("chefe@empresa.com");
        
        sms.enviarNotificacao("Lembrete: Pagamento em 2 dias", "+5511987654321");
        sms.receberNotificacao();
        
        push.enviarNotificacao("Você tem 3 mensagens não lidas", "user123");
        push.receberNotificacao();
    }
}