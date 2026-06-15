package observer;

public class PainelSuporte implements CanalNotificacao {
    @Override
    public void atualizar(String evento, String severidade) {
        System.out.println("[PAINEL SUPORTE - " + severidade + "] Notificação recebida: " + evento);
    }
}