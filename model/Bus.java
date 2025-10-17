package co.edu.poli.parcial.model;

/**
 * Clase que representa un Bus, subclase de Vehículo.
 * Incluye el número de pasajeros como atributo adicional.
 * 
 * @author Kevin
 * @version 1.0
 * @since 2025-10-16
 */
public class Bus extends Vehiculo {

    private int pasajeros;

    /**
     * Constructor del Bus.
     * 
     * @param placa           Placa del bus
     * @param marca           Marca del bus
     * @param modelo          Modelo del bus
     * @param capacidadCarga  Capacidad de carga
     * @param conductor       Conductor del bus
     * @param pasajeros       Número de pasajeros
     */
    public Bus(String placa, String marca, String modelo, double capacidadCarga, Conductor conductor, int pasajeros) {
        super(placa, marca, modelo, capacidadCarga, conductor);
        this.pasajeros = pasajeros;
    }

    /** @return Número de pasajeros */
    public int getPasajeros() { return pasajeros; }

    /** @param pasajeros Nuevo número de pasajeros */
    public void setPasajeros(int pasajeros) { this.pasajeros = pasajeros; }

    /** @return Información detallada del bus */
    @Override
    public String toString() {
        return "Bus [placa=" + placa + ", marca=" + marca + ", modelo=" + modelo +
                ", capacidadCarga=" + capacidadCarga + ", pasajeros=" + pasajeros + ", conductor=" + conductor + "]";
    }
}
