package modelos;

public class EnvioAereo extends Envio {

    private double tarifaKm = 5000;
    private double tarifaKg = 4000;

    public EnvioAereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * tarifaKm) + (getPeso() * tarifaKg);
    }
}