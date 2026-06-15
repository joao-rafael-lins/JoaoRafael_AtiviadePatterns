package observer;

public class NotificadorEmail implements CanalNotificacao {
    @Override
    public void atualizar(String evento, String severidade) {
        if (severidade.equalsIgnoreCase("CRÍTICO")) {
            System.out.println("[EMAIL ALERTA] Enviando e-mail urgente para o Administrador: " + evento);
        }
    }
}