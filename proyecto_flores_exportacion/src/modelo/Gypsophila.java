package modelo;

public class Gypsophila extends Flor {
    public Gypsophila(String codigo, String color, double longitudTallo, int aperturaBoton, boolean tieneDanios) {
        super(codigo, "Gypsophila", color, longitudTallo, aperturaBoton, tieneDanios);
    }

    @Override
    public double obtenerPrecioBase() {
        return 0.25;
    }
}
