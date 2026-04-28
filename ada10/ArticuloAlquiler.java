package gadgetrent.modelo;

/**
 * Clase Abstracta ArticuloAlquiler
 *
 * Representa la abstracción de cualquier artículo en el catálogo de GadgetRent.
 * Es abstracta porque no existe un "artículo genérico" en la tienda;
 * siempre se alquila algo específico (Laptop, Cámara o Drone).
 *
 * El método calcularSeguro() es abstracto porque la fórmula varía drásticamente
 * según el tipo de artículo (polimorfismo).
 */
public abstract class ArticuloAlquiler {

    // Atributos comunes a todos los artículos
    private String codigoInventario;
    private String marca;
    private double costoDiario;

    /**
     * Constructor base para inicializar un artículo.
     * @param codigoInventario Código único del artículo en inventario.
     * @param marca            Marca del fabricante.
     * @param costoDiario      Costo base de alquiler por día.
     */
    public ArticuloAlquiler(String codigoInventario, String marca, double costoDiario) {
        this.codigoInventario = codigoInventario;
        this.marca = marca;
        this.costoDiario = costoDiario;
    }

    /**
     * Método abstracto para calcular la tarifa de seguro.
     * Cada subclase implementa su propia fórmula.
     * @return La tarifa de seguro calculada.
     */
    public abstract double calcularSeguro();

    /**
     * Devuelve una representación del artículo en formato CSV para persistencia.
     * Cada subclase debe agregar sus atributos propios al final.
     * @return String con los datos separados por comas.
     */
    public abstract String toCSVString();

    /**
     * Devuelve una representación legible del artículo para la interfaz gráfica.
     */
    @Override
    public abstract String toString();

    // ========== Getters y Setters ==========

    public String getCodigoInventario() {
        return codigoInventario;
    }

    public void setCodigoInventario(String codigoInventario) {
        this.codigoInventario = codigoInventario;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getCostoDiario() {
        return costoDiario;
    }

    public void setCostoDiario(double costoDiario) {
        this.costoDiario = costoDiario;
    }
}
