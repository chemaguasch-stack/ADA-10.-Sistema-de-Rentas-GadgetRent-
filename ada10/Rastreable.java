package gadgetrent.interfaz;

/**
 * Interfaz Rastreable
 * Define el contrato para los artículos que soportan conexión GPS.
 * Al usar una interfaz, se garantiza que en el futuro se puedan agregar
 * nuevos tipos de artículos rastreables (patines, tablets, etc.)
 * sin modificar el código existente (Principio Abierto/Cerrado).
 */
public interface Rastreable {

    /**
     * Conecta el artículo a la red de rastreo GPS para monitoreo en tiempo real.
     * La implementación varía según el tipo de equipo.
     */
    void conectarRastreoGPS();
}
