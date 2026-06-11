public class SateliteComunicacao extends Satelite implements Operavel {

    private double larguraBandaMbps;

    public SateliteComunicacao(int id, String nome, double altitudeKm, String status, double larguraBandaMbps) {
        super(id, nome, altitudeKm, status);
        this.larguraBandaMbps = larguraBandaMbps;
    }

    public double getLarguraBandaMbps() {
        return larguraBandaMbps;
    }

    public void setLarguraBandaMbps(double larguraBandaMbps) {
        this.larguraBandaMbps = larguraBandaMbps;
    }

    @Override
    public double calcularConsumoEnergia() {
        return 30.0 + larguraBandaMbps * 1.5;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nTipo: Satélite de Comunicação" +
               "\nLargura de banda: " + larguraBandaMbps + " Mbps" +
               "\nConsumo de energia: " + calcularConsumoEnergia() + " W";
    }
}
