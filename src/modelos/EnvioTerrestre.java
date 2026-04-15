package modelos;

public class EnvioTerrestre extends Envio {

    private double tarifaKm = 1500;
    private double tarifaKg = 2000;

    public EnvioTerrestre(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * tarifaKm) + (getPeso() * tarifaKg);
    }
}