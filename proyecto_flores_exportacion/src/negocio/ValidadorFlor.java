package negocio;

public class ValidadorFlor {
    public static void validarFlor(String codigo, String color, double longitudTallo, int aperturaBoton) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de la flor es obligatorio.");
        }
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("El color de la flor es obligatorio.");
        }
        if (longitudTallo < 20 || longitudTallo > 120) {
            throw new IllegalArgumentException("La longitud del tallo debe estar entre 20 y 120 cm.");
        }
        if (aperturaBoton < 0 || aperturaBoton > 100) {
            throw new IllegalArgumentException("La apertura del botón debe estar entre 0% y 100%.");
        }
    }
}
