package negocio;

import modelo.CategoriaCalidad;
import modelo.Destino;

public class AsignadorDestino {
    public Destino asignar(CategoriaCalidad calidad) {
        switch (calidad) {
            case PREMIUM: return Destino.UNION_EUROPEA;
            case EXPORTABLE: return Destino.ESTADOS_UNIDOS;
            case ESTANDAR_LOCAL: return Destino.MERCADO_LOCAL;
            default: return Destino.RECHAZO;
        }
    }
}
