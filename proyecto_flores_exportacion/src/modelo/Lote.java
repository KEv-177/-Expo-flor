package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lote {
    private String codigo;
    private LocalDate fecha;
    private List<Flor> flores;
    private CategoriaCalidad calidad;
    private Destino destino;
    private double precioEstimado;

    public Lote(String codigo) {
        this.codigo = codigo;
        this.fecha = LocalDate.now();
        this.flores = new ArrayList<>();
    }

    public String getCodigo() { return codigo; }
    public LocalDate getFecha() { return fecha; }
    public List<Flor> getFlores() { return Collections.unmodifiableList(flores); }
    public CategoriaCalidad getCalidad() { return calidad; }
    public Destino getDestino() { return destino; }
    public double getPrecioEstimado() { return precioEstimado; }

    public void agregarFlor(Flor flor) { flores.add(flor); }
    public void setCalidad(CategoriaCalidad calidad) { this.calidad = calidad; }
    public void setDestino(Destino destino) { this.destino = destino; }
    public void setPrecioEstimado(double precioEstimado) { this.precioEstimado = precioEstimado; }

    public int cantidadFlores() { return flores.size(); }

    @Override
    public String toString() {
        return "Lote " + codigo + " | fecha: " + fecha + " | flores: " + cantidadFlores() +
                " | calidad: " + calidad + " | destino: " + destino + " | precio estimado: $" + String.format("%.2f", precioEstimado);
    }
}
