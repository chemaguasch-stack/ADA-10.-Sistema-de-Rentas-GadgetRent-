package gadgetrent.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Recibo
 *
 * Formaliza un contrato de alquiler para un cliente.
 *
 * RELACIÓN DE COMPOSICIÓN con LineaDetalle:
 * El Recibo es el "todo" y las LineaDetalle son sus "partes".
 * Las líneas de detalle no tienen sentido fuera de este recibo;
 * si el recibo se elimina, sus líneas desaparecen con él.
 * La lista de líneas se inicializa en el constructor y solo
 * puede ser modificada a través de los métodos del Recibo.
 */
public class Recibo {

    private String idRecibo;
    private Cliente cliente;
    private LocalDate fechaEmision;

    /**
     * Lista de líneas de detalle: COMPOSICIÓN.
     * Las LineaDetalle son creadas y destruidas junto con el Recibo.
     */
    private final List<LineaDetalle> lineas;

    /**
     * Constructor de Recibo.
     * Inicializa la lista de líneas (composición estricta).
     *
     * @param idRecibo ID único del recibo.
     * @param cliente  Cliente al que pertenece el recibo.
     */
    public Recibo(String idRecibo, Cliente cliente) {
        this.idRecibo = idRecibo;
        this.cliente = cliente;
        this.fechaEmision = LocalDate.now();
        this.lineas = new ArrayList<>(); // Las líneas nacen con el recibo
    }

    /**
     * Agrega una línea de detalle al recibo calculando el subtotal automáticamente.
     * La LineaDetalle es creada y propiedad del Recibo (composición).
     *
     * @param articulo     Artículo alquilado.
     * @param diasAlquiler Número de días del alquiler.
     */
    public void agregarLinea(ArticuloAlquiler articulo, int diasAlquiler) {
        double subtotal = (articulo.getCostoDiario() * diasAlquiler) + articulo.calcularSeguro();
        String descripcion = articulo.getMarca() + " [" + articulo.getCodigoInventario() + "]";
        // La LineaDetalle solo existe dentro del Recibo (composición)
        lineas.add(new LineaDetalle(descripcion, diasAlquiler, subtotal));
    }

    /**
     * Calcula el total del recibo sumando todos los subtotales.
     * @return Total a pagar.
     */
    public double calcularTotal() {
        return lineas.stream().mapToDouble(LineaDetalle::getSubtotal).sum();
    }

    /**
     * Serializa el recibo a formato CSV.
     * Formato: idRecibo,documento_cliente,fecha,total,num_lineas
     */
    public String toCSVString() {
        return idRecibo + "," + cliente.getDocumento() + "," + fechaEmision
                + "," + String.format("%.2f", calcularTotal()) + "," + lineas.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RECIBO #").append(idRecibo).append(" ===\n");
        sb.append("Cliente: ").append(cliente.getNombre()).append("\n");
        sb.append("Fecha: ").append(fechaEmision).append("\n");
        sb.append("Líneas de detalle:\n");
        for (LineaDetalle linea : lineas) {
            sb.append(linea.toString()).append("\n");
        }
        sb.append("TOTAL: $").append(String.format("%.2f", calcularTotal()));
        return sb.toString();
    }

    // ========== Getters ==========

    public String getIdRecibo() {
        return idRecibo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    /**
     * Devuelve una copia no modificable de las líneas de detalle.
     * Las líneas no deben ser modificadas desde fuera del Recibo.
     */
    public List<LineaDetalle> getLineas() {
        return java.util.Collections.unmodifiableList(lineas);
    }
}
