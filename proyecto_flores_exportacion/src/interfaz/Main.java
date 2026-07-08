package interfaz;

import modelo.*;
import negocio.*;
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final GestorFlores gestorFlores = new GestorFlores();
    private static final GestorLotes gestorLotes = new GestorLotes();

    public static void main(String[] args) {
        int opcion;
        cargarDatosDemo();
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            try {
                switch (opcion) {
                    case 1: registrarFlor(); break;
                    case 2: listarFlores(); break;
                    case 3: crearLote(); break;
                    case 4: listarLotes(); break;
                    case 5: System.out.println("Sistema finalizado correctamente."); break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (opcion != 5);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE CLASIFICACIÓN Y DISTRIBUCIÓN DE FLORES ===\n");
        System.out.println("1. Registrar flor");
        System.out.println("2. Listar flores");
        System.out.println("3. Crear lote con flores registradas");
        System.out.println("4. Listar lotes clasificados");
        System.out.println("5. Salir");
    }

    private static void registrarFlor() {
        System.out.print("Tipo (Rosa/Clavel/Gypsophila): ");
        String tipo = scanner.nextLine();
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Color: ");
        String color = scanner.nextLine();
        double longitud = leerDouble("Longitud del tallo en cm: ");
        int apertura = leerEntero("Apertura del botón (%): ");
        System.out.print("¿Tiene daños? (S/N): ");
        boolean danios = scanner.nextLine().trim().equalsIgnoreCase("S");
        Flor flor = gestorFlores.registrarFlor(tipo, codigo, color, longitud, apertura, danios);
        System.out.println("Flor registrada: " + flor);
    }

    private static void listarFlores() {
        List<Flor> flores = gestorFlores.listarFlores();
        if (flores.isEmpty()) System.out.println("No existen flores registradas.");
        for (Flor flor : flores) System.out.println(flor);
    }

    private static void crearLote() {
        System.out.print("Código del lote: ");
        String codigoLote = scanner.nextLine();
        System.out.print("Ingrese códigos de flores separados por coma: ");
        String[] codigos = scanner.nextLine().split(",");
        List<Flor> seleccionadas = new ArrayList<>();
        for (String codigo : codigos) {
            Flor flor = gestorFlores.buscarPorCodigo(codigo.trim())
                    .orElseThrow(() -> new IllegalArgumentException("No se encontró la flor " + codigo.trim()));
            seleccionadas.add(flor);
        }
        Lote lote = gestorLotes.crearLote(codigoLote, seleccionadas);
        System.out.println("Lote creado y clasificado: " + lote);
    }

    private static void listarLotes() {
        List<Lote> lotes = gestorLotes.listarLotes();
        if (lotes.isEmpty()) System.out.println("No existen lotes registrados.");
        for (Lote lote : lotes) System.out.println(lote);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = Integer.parseInt(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número decimal válido.");
            }
        }
    }

    private static void cargarDatosDemo() {
        try {
            gestorFlores.registrarFlor("Rosa", "F001", "Rojo", 75, 50, false);
            gestorFlores.registrarFlor("Rosa", "F002", "Blanco", 72, 45, false);
            gestorFlores.registrarFlor("Clavel", "F003", "Rosado", 42, 60, false);
            gestorFlores.registrarFlor("Gypsophila", "F004", "Blanco", 30, 70, true);
        } catch (Exception ignored) {
        }
    }
}
