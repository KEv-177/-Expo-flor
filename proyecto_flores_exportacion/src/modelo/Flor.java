package modelo;

public abstract class Flor {
    private String codigo;
    private String tipo;
    private String color;
    private double longitudTallo;
    private int aperturaBoton;
    private boolean tieneDanios;

    public Flor(String codigo, String tipo, String color, double longitudTallo, int aperturaBoton, boolean tieneDanios) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.color = color;
        this.longitudTallo = longitudTallo;
        this.aperturaBoton = aperturaBoton;
        this.tieneDanios = tieneDanios;
    }

    public String getCodigo() { return codigo; }
    public String getTipo() { return tipo; }
    public String getColor() { return color; }
    public double getLongitudTallo() { return longitudTallo; }
    public int getAperturaBoton() { return aperturaBoton; }
    public boolean isTieneDanios() { return tieneDanios; }

    public void setColor(String color) { this.color = color; }
    public void setLongitudTallo(double longitudTallo) { this.longitudTallo = longitudTallo; }
    public void setAperturaBoton(int aperturaBoton) { this.aperturaBoton = aperturaBoton; }
    public void setTieneDanios(boolean tieneDanios) { this.tieneDanios = tieneDanios; }

    public abstract double obtenerPrecioBase();

    @Override
    public String toString() {
        return codigo + " | " + tipo + " | " + color + " | " + longitudTallo + " cm | apertura " + aperturaBoton + "% | daños: " + (tieneDanios ? "Sí" : "No");
    }
}
