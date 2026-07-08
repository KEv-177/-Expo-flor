package modelo;

public class Clavel extends Flor {
    public Clavel(String codigo, String color, double longitudTallo, int aperturaBoton, boolean tieneDanios) {
        super(codigo, "Clavel", color, longitudTallo, aperturaBoton, tieneDanios);
    }

    @Override
    public double obtenerPrecioBase() {
        return 0.35;
    }
}
