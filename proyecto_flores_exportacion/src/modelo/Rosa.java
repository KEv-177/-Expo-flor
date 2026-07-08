package modelo;

public class Rosa extends Flor {
    public Rosa(String codigo, String color, double longitudTallo, int aperturaBoton, boolean tieneDanios) {
        super(codigo, "Rosa", color, longitudTallo, aperturaBoton, tieneDanios);
    }

    @Override
    public double obtenerPrecioBase() {
        return 0.55;
    }
}
