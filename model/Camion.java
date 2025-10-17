package co.edu.poli.parcial.model;

/**
 * Clase que representa un Camión, subclase de Vehículo.
 * Contiene el tipo de mercancía que transporta.
 * 
 * @author Kevin
 * @version 1.0
 * @since 2025-10-16
 */
public class Camion extends Vehiculo {

    private String tipoMercancia;

    /**
     * Constructor del Camión.
     * 
     * @param placa           Placa del camión
     * @param marca           Marca del camión
     * @param modelo          Modelo del camión
     * @param capacidadCarga  Capacidad de carga
     * @param conductor       Conductor asignado
     * @param tipoMercancia   Tipo de mercancía transportada
     */
    public Camion(String placa, String marca, String modelo, double capacidadCarga, Conductor conductor, String tipoMercancia) {
        super(placa, marca, modelo, capacidadCarga, conductor);
        this.tipoMercancia = tipoMercancia;
    }

    /** @return Tipo de mercancía */
    public String getTipoMercancia() { return tipoMercancia; }

    /** @param tipoMercancia Nuevo tipo de mercancía */
    public void setTipoMercancia(String tipoMercancia) { this.tipoMercancia = tipoMercancia; }

    /** @return Información detallada del camión */
    @Override
    public String toString() {
        return "Camión [placa=" + placa + ", marca=" + marca + ", modelo=" + modelo +
                ", capacidadCarga=" + capacidadCarga + ", tipoMercancia=" + tipoMercancia + ", conductor=" + conductor + "]";
    }
}
