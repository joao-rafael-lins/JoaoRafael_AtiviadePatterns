package builder;

public class Dispositivo {
    
    private final String nome;
    private final String ip;
    
    
    private final int porta;
    private final String protocolo;
    private final int intervaloChecagemSegundos;

    
    private Dispositivo(Builder builder) {
        this.nome = builder.nome;
        this.ip = builder.ip;
        this.porta = builder.porta;
        this.protocolo = builder.protocolo;
        this.intervaloChecagemSegundos = builder.intervaloChecagemSegundos;
    }

    
    public String getNome() { return nome; }
    public String getIp() { return ip; }
    public int getPorta() { return porta; }
    public String getProtocolo() { return protocolo; }
    public int getIntervaloChecagemSegundos() { return intervaloChecagemSegundos; }

    @Override
    public String toString() {
        return "Dispositivo [Nome=" + nome + ", IP=" + ip + ", Porta=" + porta + 
               ", Protocolo=" + protocolo + ", Intervalo=" + intervaloChecagemSegundos + "s]";
    }

    
    public static class Builder {
        private final String nome;
        private final String ip;
        private int porta = 80; 
        private String protocolo = "HTTP"; 
        private int intervaloChecagemSegundos = 60; 

        
        public Builder(String nome, String ip) {
            this.nome = nome;
            this.ip = ip;
        }

        
        public Builder porta(int porta) {
            this.porta = porta;
            return this;
        }

        public Builder protocolo(String protocolo) {
            this.protocolo = protocolo;
            return this;
        }

        public Builder intervaloChecagemSegundos(int intervalo) {
            this.intervaloChecagemSegundos = intervalo;
            return this;
        }

        
        public Dispositivo build() {
            return new Dispositivo(this);
        }
    }
}