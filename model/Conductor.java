package co.edu.poli.parcial.model;
import java.io.Serializable;

/**
 * Clase que representa un conductor de vehículo.
 * Contiene información personal y de licencia.
 * 
 * @author Kevin
 * @version 1.0
 * @since 2025-10-16
 */
public class Conductor implements Serializable {

    private int id;
    private String nombre;
    private String licencia;

    /**
     * Constructor que inicializa un conductor con los datos básicos.
     * 
     * @param id        Identificación del conductor
     * @param nombre    Nombre completo del conductor
     * @param licencia  Número o tipo de licencia del conductor
     */
    public Conductor(int id, String nombre, String licencia) {
        this.id = id;
        this.nombre = nombre;
        this.licencia = licencia;
    }

    /** @return ID del conductor */
    public int getId() { return id; }

    /** @return Nombre del conductor */
    public String getNombre() { return nombre; }

    /** @return Licencia del conductor */
    public String getLicencia() { return licencia; }

    /** @param id Nuevo ID del conductor */
    public void setId(int id) { this.id = id; }

    /** @param nombre Nuevo nombre del conductor */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** @param licencia Nueva licencia del conductor */
    public void setLicencia(String licencia) { this.licencia = licencia; }

    /**
     * Representación en texto del conductor.
     * @return Datos del conductor en formato legible.
     */
    @Override
    public String toString() {
        return "Conductor [id=" + id + ", nombre=" + nombre + ", licencia=" + licencia + "]";
    }
}
