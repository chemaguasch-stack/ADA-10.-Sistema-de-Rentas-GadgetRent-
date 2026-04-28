package gadgetrent.modelo;

/**
 * Clase Camara (Cámara Réflex)
 *
 * Hereda de ArticuloAlquiler. NO implementa Rastreable porque
 * los modelos clásicos de cámaras no tienen capacidad GPS.
 *
 * SEGURO: Tarifa fija estándar de $12.00.
 * No importa cuántos megapíxeles tenga; la política es una tarifa plana.
 */
public class Camara extends ArticuloAlquiler {

    // Tarifa de seguro fija para cámaras
    private static final double TARIFA_SEGURO_FIJA = 12.0;

    // Atributo específico de Cámara
    private int megapixeles;

    /**
     * Constructor de Camara.
     * @param codigoInventario Código único de inventario.
     * @param marca            Marca del equipo.
     * @param costoDiario      Costo base diario.
     * @param megapixeles      Resolución de la cámara en megapíxeles.
     */
    public Camara(String codigoInventario, String marca, double costoDiario, int megapixeles) {
        super(codigoInventario, marca, costoDiario);
        this.megapixeles = megapixeles;
    }

    /**
     * Calcula la tarifa de seguro con la tarifa fija estándar.
     * @return La tarifa fija de $12.00.
     */
    @Override
    public double calcularSeguro() {
        return TARIFA_SEGURO_FIJA;
    }

    /**
     * Serializa los datos de la cámara a formato CSV.
     * Formato: CAMARA,codigo,marca,costoDiario,megapixeles
     */
    @Override
    public String toCSVString() {
        return "CAMARA," + getCodigoInventario() + "," + getMarca() + "," + getCostoDiario() + "," + megapixeles;
    }

    @Override
    public String toString() {
        return "Cámara [" + getCodigoInventario() + "] " + getMarca()
                + " | " + megapixeles + " MP | $" + getCostoDiario() + "/día"
                + " | Seguro: $" + String.format("%.2f", calcularSeguro());
    }

    // ========== Getter y Setter específico ==========

    public int getMegapixeles() {
        return megapixeles;
    }

    public void setMegapixeles(int megapixeles) {
        this.megapixeles = megapixeles;
    }
}
