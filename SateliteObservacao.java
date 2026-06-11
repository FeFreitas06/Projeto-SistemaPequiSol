public class SateliteObservacao extends Satelite implements Operavel {

    private double resolucaoMetros;

    public SateliteObservacao(int id, String nome, double altitudeKm, String status, double resolucaoMetros) {
        super(id, nome, altitudeKm, status);
        this.resolucaoMetros = resolucaoMetros;
    }

    public double getResolucaoMetros() {
        return resolucaoMetros;
    }

    public void setResolucaoMetros(double resolucaoMetros) {
        this.resolucaoMetros = resolucaoMetros;
    }

    @Override
    public double calcularConsumoEnergia() {
        return 50.0 + 1000.0 / resolucaoMetros;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nTipo: Satélite de Observação" +
               "\nResolução: " + resolucaoMetros + " metros" +
               "\nConsumo de energia: " + calcularConsumoEnergia() + " W";
    }
}
