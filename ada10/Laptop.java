package gadgetrent.modelo;

import gadgetrent.interfaz.Rastreable;

/**
 * Clase Laptop
 *
 * Hereda de ArticuloAlquiler e implementa la interfaz Rastreable,
 * ya que las laptops soportan conexión a la red GPS de la empresa.
 *
 * SEGURO: La tarifa depende de la cantidad de RAM.
 *   - Más de 16 GB: costo diario * 0.15
 *   - 8 a 16 GB:    costo diario * 0.10
 *   - Menos de 8 GB: tarifa fija de $5.00
 */
public class Laptop extends ArticuloAlquiler implements Rastreable {

    // Atributo específico de Laptop
    private int ramGB;

    /**
     * Constructor de Laptop.
     * @param codigoInventario Código único de inventario.
     * @param marca            Marca del equipo.
     * @param costoDiario      Costo base diario.
     * @param ramGB            Cantidad de RAM en gigabytes.
     */
    public Laptop(String codigoInventario, String marca, double costoDiario, int ramGB) {
        super(codigoInventario, marca, costoDiario);
        this.ramGB = ramGB;
    }

    /**
     * Calcula la tarifa de seguro basada en la RAM.
     * @return Tarifa de seguro calculada.
     */
    @Override
    public double calcularSeguro() {
        if (ramGB > 16) {
            return getCostoDiario() * 0.15;
        } else if (ramGB >= 8) {
            return getCostoDiario() * 0.10;
        } else {
            return 5.0; // Tarifa mínima fija
        }
    }

    /**
     * Conecta la laptop a la red de rastreo GPS.
     * Implementación del contrato de la interfaz Rastreable.
     */
    @Override
    public void conectarRastreoGPS() {
        System.out.println("[GPS] Laptop '" + getMarca() + "' [" + getCodigoInventario() + "] conectada a red de rastreo.");
    }

    /**
     * Serializa los datos de la laptop a formato CSV.
     * Formato: TIPO,codigo,marca,costoDiario,ramGB
     */
    @Override
    public String toCSVString() {
        return "LAPTOP," + getCodigoInventario() + "," + getMarca() + "," + getCostoDiario() + "," + ramGB;
    }

    @Override
    public String toString() {
        return "Laptop [" + getCodigoInventario() + "] " + getMarca()
                + " | RAM: " + ramGB + " GB | $" + getCostoDiario() + "/día"
                + " | Seguro: $" + String.format("%.2f", calcularSeguro());
    }

    // ========== Getter y Setter específico ==========

    public int getRamGB() {
        return ramGB;
    }

    public void setRamGB(int ramGB) {
        this.ramGB = ramGB;
    }
}
