package gadgetrent.modelo;

/**
 * Clase LineaDetalle
 *
 * Representa una línea de detalle dentro de un Recibo.
 *
 * RELACIÓN DE COMPOSICIÓN con Recibo:
 * Esta clase no tiene sentido ni existencia fuera de un Recibo específico.
 * Si el Recibo se destruye o anula, sus LineaDetalle desaparecen con él.
 * Por eso LineaDetalle no tiene constructor público independiente del contexto
 * y es gestionada internamente por la clase Recibo.
 */
public class LineaDetalle {

    private String descripcion;
    private int diasAlquiler;
    private double subtotal;

    /**
     * Constructor de LineaDetalle.
     * Solo debe ser instanciado desde la clase Recibo (composición).
     *
     * @param descripcion  Descripción del artículo alquilado.
     * @param diasAlquiler Número de días del alquiler.
     * @param subtotal     Monto total de esta línea (costoDiario * dias + seguro).
     */
    public LineaDetalle(String descripcion, int diasAlquiler, double subtotal) {
        this.descripcion = descripcion;
        this.diasAlquiler = diasAlquiler;
        this.subtotal = subtotal;
    }

    /**
     * Serializa la línea de detalle a formato CSV.
     * Formato: descripcion,diasAlquiler,subtotal
     */
    public String toCSVString() {
        return descripcion + "," + diasAlquiler + "," + String.format("%.2f", subtotal);
    }

    @Override
    public String toString() {
        return "  • " + descripcion + " | " + diasAlquiler + " días | Subtotal: $"
                + String.format("%.2f", subtotal);
    }

    // ========== Getters ==========

    public String getDescripcion() {
        return descripcion;
    }

    public int getDiasAlquiler() {
        return diasAlquiler;
    }

    public double getSubtotal() {
        return subtotal;
    }
}
