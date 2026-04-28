package gadgetrent.persistencia;

import gadgetrent.modelo.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase GestorCSV (Utilidad de Persistencia)
 *
 * Se encarga de leer y escribir todos los datos del sistema en archivos .csv.
 * Toda la información se guarda en texto plano separado por comas,
 * compatible con Excel y respaldable fácilmente.
 *
 * Archivos gestionados:
 *   - articulos.csv  : Catálogo de artículos (Laptops, Cámaras, Drones)
 *   - clientes.csv   : Registro de clientes
 *   - recibos.csv    : Encabezados de recibos
 *   - lineas.csv     : Líneas de detalle de cada recibo
 */
public class GestorCSV {

    // Rutas de los archivos CSV (relativas al directorio de ejecución)
    private static final String RUTA_ARTICULOS = "data/articulos.csv";
    private static final String RUTA_CLIENTES  = "data/clientes.csv";
    private static final String RUTA_RECIBOS   = "data/recibos.csv";
    private static final String RUTA_LINEAS    = "data/lineas.csv";

    // ====================== ARTÍCULOS ======================

    /**
     * Guarda la lista completa de artículos en el archivo CSV.
     * Sobreescribe el archivo completo (estrategia simple sin transacciones).
     *
     * @param articulos Lista de artículos a guardar.
     */
    public static void guardarArticulos(List<ArticuloAlquiler> articulos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_ARTICULOS))) {
            // Encabezado del CSV
            bw.write("TIPO,CODIGO,MARCA,COSTO_DIARIO,ATRIBUTO_ESPECIFICO");
            bw.newLine();
            for (ArticuloAlquiler a : articulos) {
                bw.write(a.toCSVString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("[ERROR] No se pudo guardar articulos.csv: " + e.getMessage());
        }
    }

    /**
     * Carga los artículos desde el archivo CSV.
     * Usa polimorfismo para instanciar el tipo correcto según la primera columna.
     *
     * @return Lista de artículos cargados.
     */
    public static List<ArticuloAlquiler> cargarArticulos() {
        List<ArticuloAlquiler> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARTICULOS);
        if (!archivo.exists()) {
            System.out.println("[INFO] articulos.csv no encontrado. Se inicia con catálogo vacío.");
            return lista;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine(); // Saltar encabezado
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(",");
                String tipo = partes[0].trim().toUpperCase();
                String codigo = partes[1].trim();
                String marca  = partes[2].trim();
                double costo  = Double.parseDouble(partes[3].trim());

                // Polimorfismo en la carga: instanciamos el tipo correcto
                switch (tipo) {
                    case "LAPTOP":
                        int ram = Integer.parseInt(partes[4].trim());
                        lista.add(new Laptop(codigo, marca, costo, ram));
                        break;
                    case "CAMARA":
                        int mp = Integer.parseInt(partes[4].trim());
                        lista.add(new Camara(codigo, marca, costo, mp));
                        break;
                    case "DRONE":
                        int rango = Integer.parseInt(partes[4].trim());
                        lista.add(new Drone(codigo, marca, costo, rango));
                        break;
                    default:
                        System.err.println("[WARN] Tipo desconocido en CSV: " + tipo);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("[ERROR] Error al leer articulos.csv: " + e.getMessage());
        }
        return lista;
    }

    // ====================== CLIENTES ======================

    /**
     * Guarda la lista completa de clientes en el archivo CSV.
     *
     * @param clientes Lista de clientes a guardar.
     */
    public static void guardarClientes(List<Cliente> clientes) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_CLIENTES))) {
            bw.write("NOMBRE,DOCUMENTO,NUM_ARTICULOS");
            bw.newLine();
            for (Cliente c : clientes) {
                bw.write(c.toCSVString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("[ERROR] No se pudo guardar clientes.csv: " + e.getMessage());
        }
    }

    /**
     * Carga los clientes desde el archivo CSV.
     *
     * @return Lista de clientes cargados.
     */
    public static List<Cliente> cargarClientes() {
        List<Cliente> lista = new ArrayList<>();
        File archivo = new File(RUTA_CLIENTES);
        if (!archivo.exists()) {
            System.out.println("[INFO] clientes.csv no encontrado. Se inicia con lista vacía.");
            return lista;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine(); // Saltar encabezado
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(",");
                String nombre   = partes[0].trim();
                String documento = partes[1].trim();
                lista.add(new Cliente(nombre, documento));
            }
        } catch (IOException e) {
            System.err.println("[ERROR] Error al leer clientes.csv: " + e.getMessage());
        }
        return lista;
    }

    // ====================== RECIBOS ======================

    /**
     * Guarda la lista de recibos (encabezados) en CSV.
     *
     * @param recibos Lista de recibos a guardar.
     */
    public static void guardarRecibos(List<Recibo> recibos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_RECIBOS))) {
            bw.write("ID_RECIBO,DOCUMENTO_CLIENTE,FECHA,TOTAL,NUM_LINEAS");
            bw.newLine();
            for (Recibo r : recibos) {
                bw.write(r.toCSVString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("[ERROR] No se pudo guardar recibos.csv: " + e.getMessage());
        }
    }

    /**
     * Guarda las líneas de detalle de todos los recibos en un CSV separado.
     * COMPOSICIÓN: Las líneas se destruyen si se elimina el recibo del sistema.
     *
     * @param recibos Lista de recibos cuyas líneas se guardarán.
     */
    public static void guardarLineasDetalle(List<Recibo> recibos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_LINEAS))) {
            bw.write("ID_RECIBO,DESCRIPCION,DIAS,SUBTOTAL");
            bw.newLine();
            for (Recibo r : recibos) {
                // Solo existen líneas si existe el recibo (composición)
                for (var linea : r.getLineas()) {
                    bw.write(r.getIdRecibo() + "," + linea.toCSVString());
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("[ERROR] No se pudo guardar lineas.csv: " + e.getMessage());
        }
    }
}
