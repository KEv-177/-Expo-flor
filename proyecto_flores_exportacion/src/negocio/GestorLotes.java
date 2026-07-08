package negocio;

import modelo.*;
import java.util.ArrayList;
import java.util.List;

public class GestorLotes {
    private final List<Lote> lotes = new ArrayList<>();
    private final ClasificadorCalidad clasificador = new ClasificadorCalidad();
    private final AsignadorDestino asignador = new AsignadorDestino();
    private final CalculadoraPrecio calculadora = new CalculadoraPrecio();

    public Lote crearLote(String codigo, List<Flor> flores) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del lote es obligatorio.");
        }
        if (flores == null || flores.isEmpty()) {
            throw new IllegalArgumentException("El lote debe contener al menos una flor.");
        }
        Lote lote = new Lote(codigo);
        for (Flor flor : flores) {
            lote.agregarFlor(flor);
        }
        evaluarLote(lote);
        lotes.add(lote);
        return lote;
    }

    private void evaluarLote(Lote lote) {
        int premium = 0, exportable = 0, local = 0, rechazo = 0;
        for (Flor flor : lote.getFlores()) {
            CategoriaCalidad calidadFlor = clasificador.clasificar(flor);
            switch (calidadFlor) {
                case PREMIUM: premium++; break;
                case EXPORTABLE: exportable++; break;
                case ESTANDAR_LOCAL: local++; break;
                case RECHAZADA: rechazo++; break;
            }
        }
        CategoriaCalidad calidadLote;
        if (rechazo > 0) calidadLote = CategoriaCalidad.RECHAZADA;
        else if (premium == lote.cantidadFlores()) calidadLote = CategoriaCalidad.PREMIUM;
        else if (premium + exportable == lote.cantidadFlores()) calidadLote = CategoriaCalidad.EXPORTABLE;
        else calidadLote = CategoriaCalidad.ESTANDAR_LOCAL;

        lote.setCalidad(calidadLote);
        lote.setDestino(asignador.asignar(calidadLote));
        lote.setPrecioEstimado(calculadora.calcularPrecioLote(lote));
    }

    public List<Lote> listarLotes() { return new ArrayList<>(lotes); }
}
