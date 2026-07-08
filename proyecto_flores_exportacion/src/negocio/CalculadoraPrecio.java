package negocio;

import modelo.*;

public class CalculadoraPrecio {
    public double calcularPrecioLote(Lote lote) {
        double subtotal = 0;
        for (Flor flor : lote.getFlores()) {
            subtotal += flor.obtenerPrecioBase() * obtenerFactorCalidad(lote.getCalidad()) * obtenerFactorDestino(lote.getDestino());
        }
        return subtotal;
    }

    private double obtenerFactorCalidad(CategoriaCalidad calidad) {
        if (calidad == CategoriaCalidad.PREMIUM) return 1.40;
        if (calidad == CategoriaCalidad.EXPORTABLE) return 1.15;
        if (calidad == CategoriaCalidad.ESTANDAR_LOCAL) return 0.85;
        return 0.0;
    }

    private double obtenerFactorDestino(Destino destino) {
        if (destino == Destino.UNION_EUROPEA) return 1.25;
        if (destino == Destino.ESTADOS_UNIDOS) return 1.15;
        if (destino == Destino.MERCADO_LOCAL) return 0.75;
        return 0.0;
    }
}
