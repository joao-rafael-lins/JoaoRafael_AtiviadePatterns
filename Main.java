import builder.Dispositivo;
import adapter.TelemetriaLegada;
import adapter.TelemetriaAdapter;
import adapter.Monitor;
import observer.MonitorServidor;
import observer.PainelSuporte;
import observer.NotificadorEmail;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. DEMONSTRAÇÃO: BUILDER ===");
        
        Dispositivo servidorWeb = new Dispositivo.Builder("Web Server 01", "192.168.0.10")
                .porta(443)
                .protocolo("HTTPS")
                .intervaloChecagemSegundos(30)
                .build();

        Dispositivo switchBorda = new Dispositivo.Builder("Switch Core", "10.0.0.1")
                .build(); 

        System.out.println(servidorWeb);
        System.out.println(switchBorda);
        System.out.println();

        System.out.println("=== 2. DEMONSTRAÇÃO: ADAPTER ===");
        TelemetriaLegada sistemaLegado = new TelemetriaLegada();
        
        Monitor monitorAtual = new TelemetriaAdapter(sistemaLegado);
        
        
        monitorAtual.registrarMetrica("Uso de CPU", 89.75);
        monitorAtual.registrarMetrica("Consumo Memória RAM", 14.22);
        System.out.println();

        System.out.println("=== 3. DEMONSTRAÇÃO: OBSERVER ===");
        MonitorServidor monitorCentral = new MonitorServidor();
        
        PainelSuporte painel = new PainelSuporte();
        NotificadorEmail email = new NotificadorEmail();

        
        monitorCentral.adicionarObservador(painel);
        monitorCentral.adicionarObservador(email);

        
        System.out.println("-> Evento de Rotina:");
        monitorCentral.emitirAlerta("Backup diário concluído com sucesso.", "INFORMATIVO");
        
        System.out.println("\n-> Evento Crítico:");
        monitorCentral.emitirAlerta("Servidor Web parou de responder na porta 443!", "CRÍTICO");
    }
}