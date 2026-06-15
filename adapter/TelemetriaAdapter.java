package adapter;

public class TelemetriaAdapter implements Monitor {
    private final TelemetriaLegada sistemaLegado;

    public TelemetriaAdapter(TelemetriaLegada sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    @Override
    public void registrarMetrica(String nomeMetrica, double valor) {
        String valorFormatado = String.format("%.2f", valor);
        sistemaLegado.gravarDadoAntigo(nomeMetrica, valorFormatado);
    }
}