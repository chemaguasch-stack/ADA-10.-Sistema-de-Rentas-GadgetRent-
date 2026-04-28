package gadgetrent;

import gadgetrent.ui.VentanaPrincipal;
import gadgetrent.modelo.*;
import gadgetrent.persistencia.GestorCSV;

import javax.swing.SwingUtilities;
import java.io.File;
import java.util.List;

/**
 * Main — Punto de entrada de la aplicación GadgetRent
 *
 * Pasos al iniciar:
 *  1. Garantizar que exista la carpeta "data/" con archivos CSV de prueba.
 *  2. Lanzar la interfaz gráfica en el Event Dispatch Thread (EDT) de Swing.
 */
public class Main {

    public static void main(String[] args) {

        // Crear la carpeta de datos si no existe
        new File("data").mkdirs();

        // Generar datos de prueba si el CSV está vacío o no existe
        inicializarDatosPrueba();

        // Lanzar interfaz gráfica en el hilo de Swing (EDT)
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }

    /**
     * Crea datos de prueba en los archivos CSV si no existen.
     * Esto permite probar la aplicación inmediatamente sin configuración manual.
     */
    private static void inicializarDatosPrueba() {
        File archivoArticulos = new File("data/articulos.csv");

        if (!archivoArticulos.exists() || archivoArticulos.length() == 0) {
            System.out.println("[INIT] Generando datos de prueba en data/articulos.csv...");

            List<ArticuloAlquiler> muestra = List.of(
                new Laptop("LAP-001", "Dell XPS 15",     89.99, 32),
                new Laptop("LAP-002", "Apple MacBook Pro",110.00, 16),
                new Laptop("LAP-003", "Lenovo ThinkPad",  55.00, 8),
                new Laptop("LAP-004", "HP Spectre x360",  75.50, 4),
                new Camara("CAM-001", "Canon EOS 90D",    60.00, 32),
                new Camara("CAM-002", "Nikon D850",       85.00, 45),
                new Camara("CAM-003", "Sony Alpha A7 IV", 95.00, 33),
                new Drone("DRO-001",  "DJI Mavic 3",     120.00, 12000),
                new Drone("DRO-002",  "DJI Mini 3 Pro",   75.00, 4000),
                new Drone("DRO-003",  "Autel EVO Nano",   45.00, 800)
            );

            GestorCSV.guardarArticulos(muestra);

            // También generar clientes de prueba
            List<Cliente> clientes = List.of(
                new Cliente("Ana García López", "RFC-AG-001"),
                new Cliente("Carlos Mendoza Ríos", "RFC-CM-002"),
                new Cliente("María Fernández Cruz", "RFC-MF-003")
            );
            GestorCSV.guardarClientes(clientes);

            System.out.println("[INIT] Datos de prueba generados correctamente.");
        }
    }
}
