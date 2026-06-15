package observer;

import java.util.ArrayList;
import java.util.List;

public class MonitorServidor {
    private final List<CanalNotificacao> observadores = new ArrayList<>();
    private String ultimoEvento;

    public void adicionarObservador(CanalNotificacao canal) {
        observadores.add(canal);
    }

    public void removerObservador(CanalNotificacao canal) {
        observadores.remove(canal);
    }

    public void emitirAlerta(String evento, String severidade) {
        this.ultimoEvento = evento;
        notificarTodos(severidade);
    }

    private void notificarTodos(String severidade) {
        for (CanalNotificacao obs : observadores) {
            obs.atualizar(ultimoEvento, severidade);
        }
    }
}