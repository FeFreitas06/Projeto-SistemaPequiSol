public class CubeSat extends Satelite implements Operavel {

    private double massaKg;

    public CubeSat(int id, String nome, double altitudeKm, String status, double massaKg) {
        super(id, nome, altitudeKm, status);
        this.massaKg = massaKg;
    }

    public double getMassaKg() {
        return massaKg;
    }

    public void setMassaKg(double massaKg) {
        this.massaKg = massaKg;
    }

    @Override
    public double calcularConsumoEnergia() {
        return 5.0 + massaKg * 0.8;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nTipo: CubeSat" +
               "\nMassa: " + massaKg + " kg" +
               "\nConsumo de energia: " + calcularConsumoEnergia() + " W";
    }
}
