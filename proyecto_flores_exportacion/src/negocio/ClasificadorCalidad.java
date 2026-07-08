package negocio;

import modelo.CategoriaCalidad;
import modelo.Flor;

public class ClasificadorCalidad {
    public CategoriaCalidad clasificar(Flor flor) {
        if (flor.isTieneDanios()) return CategoriaCalidad.RECHAZADA;
        if (flor.getLongitudTallo() >= 70 && flor.getAperturaBoton() >= 35 && flor.getAperturaBoton() <= 65) {
            return CategoriaCalidad.PREMIUM;
        }
        if (flor.getLongitudTallo() >= 50 && flor.getAperturaBoton() >= 25 && flor.getAperturaBoton() <= 75) {
            return CategoriaCalidad.EXPORTABLE;
        }
        if (flor.getLongitudTallo() >= 35) {
            return CategoriaCalidad.ESTANDAR_LOCAL;
        }
        return CategoriaCalidad.RECHAZADA;
    }
}
