package negocio;

import modelo.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GestorFlores {
    private final List<Flor> flores = new ArrayList<>();

    public Flor registrarFlor(String tipo, String codigo, String color, double longitud, int apertura, boolean danios) {
        ValidadorFlor.validarFlor(codigo, color, longitud, apertura);
        if (buscarPorCodigo(codigo).isPresent()) {
            throw new IllegalArgumentException("Ya existe una flor registrada con el código " + codigo + ".");
        }
        Flor flor;
        switch (tipo.toLowerCase()) {
            case "rosa": flor = new Rosa(codigo, color, longitud, apertura, danios); break;
            case "clavel": flor = new Clavel(codigo, color, longitud, apertura, danios); break;
            case "gypsophila": flor = new Gypsophila(codigo, color, longitud, apertura, danios); break;
            default: throw new IllegalArgumentException("Tipo de flor no permitido. Use Rosa, Clavel o Gypsophila.");
        }
        flores.add(flor);
        return flor;
    }

    public Optional<Flor> buscarPorCodigo(String codigo) {
        return flores.stream().filter(f -> f.getCodigo().equalsIgnoreCase(codigo)).findFirst();
    }

    public List<Flor> listarFlores() { return new ArrayList<>(flores); }

    public void eliminarFlor(String codigo) {
        boolean eliminado = flores.removeIf(f -> f.getCodigo().equalsIgnoreCase(codigo));
        if (!eliminado) throw new IllegalArgumentException("No existe una flor con el código indicado.");
    }
}
