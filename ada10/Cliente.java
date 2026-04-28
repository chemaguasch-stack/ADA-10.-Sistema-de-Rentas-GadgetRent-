package gadgetrent.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase Cliente
 *
 * Representa a un cliente registrado en la plataforma GadgetRent.
 *
 * RELACIÓN CON ARTÍCULOS: Agregación (no composición).
 * Cuando un cliente se da de baja, los artículos NO se destruyen;
 * siguen existiendo en el inventario para ser alquilados a otros.
 * Por eso se usa una List<ArticuloAlquiler> y no una relación de composición.
 */
public class Cliente {

    private String nombre;
    private String documento;

    /**
     * Lista de artículos actualmente alquilados por el cliente.
     * Relación de AGREGACIÓN: los artículos tienen vida propia fuera del cliente.
     */
    private List<ArticuloAlquiler> articulosAlquilados;

    /**
     * Constructor de Cliente.
     * @param nombre     Nombre completo del cliente.
     * @param documento  Número de documento de identidad.
     */
    public Cliente(String nombre, String documento) {
        this.nombre = nombre;
        this.documento = documento;
        this.articulosAlquilados = new ArrayList<>();
    }

    /**
     * Agrega un artículo a la lista de artículos alquilados del cliente.
     * @param articulo Artículo a agregar.
     */
    public void agregarArticulo(ArticuloAlquiler articulo) {
        if (articulo != null && !articulosAlquilados.contains(articulo)) {
            articulosAlquilados.add(articulo);
        }
    }

    /**
     * Devuelve cuántos artículos tiene alquilados actualmente.
     * @return Número de artículos alquilados.
     */
    public int getNumeroArticulos() {
        return articulosAlquilados.size();
    }

    /**
     * Serializa los datos del cliente a formato CSV.
     * Formato: nombre,documento,cantidadArticulos
     * Los artículos se almacenan por separado en el archivo de artículos.
     */
    public String toCSVString() {
        return nombre + "," + documento + "," + articulosAlquilados.size();
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " | Doc: " + documento
                + " | Artículos alquilados: " + articulosAlquilados.size();
    }

    // ========== Getters y Setters ==========

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public List<ArticuloAlquiler> getArticulosAlquilados() {
        return articulosAlquilados;
    }
}
