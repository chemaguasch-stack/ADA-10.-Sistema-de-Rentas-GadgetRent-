package gadgetrent.modelo;

import gadgetrent.interfaz.Rastreable;

/**
 * Clase Drone
 *
 * Hereda de ArticuloAlquiler e implementa la interfaz Rastreable,
 * ya que los drones soportan monitoreo GPS en tiempo real.
 *
 * SEGURO: La tarifa depende del rango de vuelo máximo.
 *   - Más de 5000 m: costo diario * 0.20
 *   - 1000 a 5000 m: costo diario * 0.12
 *   - Menos de 1000 m: costo diario * 0.08
 */
public class Drone extends ArticuloAlquiler implements Rastreable {

    // Atributo específico de Drone
    private int rangoVueloMetros;

    /**
     * Constructor de Drone.
     * @param codigoInventario   Código único de inventario.
     * @param marca              Marca del equipo.
     * @param costoDiario        Costo base diario.
     * @param rangoVueloMetros   Rango de vuelo máximo en metros.
     */
    public Drone(String codigoInventario, String marca, double costoDiario, int rangoVueloMetros) {
        super(codigoInventario, marca, costoDiario);
        this.rangoVueloMetros = rangoVueloMetros;
    }

    /**
     * Calcula la tarifa de seguro basada en el rango de vuelo.
     * A mayor rango, mayor riesgo, mayor seguro.
     * @return Tarifa de seguro calculada.
     */
    @Override
    public double calcularSeguro() {
        if (rangoVueloMetros > 5000) {
            return getCostoDiario() * 0.20;
        } else if (rangoVueloMetros >= 1000) {
            return getCostoDiario() * 0.12;
        } else {
            return getCostoDiario() * 0.08;
        }
    }

    /**
     * Conecta el drone a la red de rastreo GPS.
     * Implementación del contrato de la interfaz Rastreable.
     */
    @Override
    public void conectarRastreoGPS() {
        System.out.println("[GPS] Drone '" + getMarca() + "' [" + getCodigoInventario() + "] "
                + "con rango " + rangoVueloMetros + "m conectado a red de rastreo.");
    }

    /**
     * Serializa los datos del drone a formato CSV.
     * Formato: DRONE,codigo,marca,costoDiario,rangoVueloMetros
     */
    @Override
    public String toCSVString() {
        return "DRONE," + getCodigoInventario() + "," + getMarca() + "," + getCostoDiario() + "," + rangoVueloMetros;
    }

    @Override
    public String toString() {
        return "Drone [" + getCodigoInventario() + "] " + getMarca()
                + " | Rango: " + rangoVueloMetros + " m | $" + getCostoDiario() + "/día"
                + " | Seguro: $" + String.format("%.2f", calcularSeguro());
    }

    // ========== Getter y Setter específico ==========

    public int getRangoVueloMetros() {
        return rangoVueloMetros;
    }

    public void setRangoVueloMetros(int rangoVueloMetros) {
        this.rangoVueloMetros = rangoVueloMetros;
    }
}
