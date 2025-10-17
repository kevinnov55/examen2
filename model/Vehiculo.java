package co.edu.poli.parcial.model;
import java.io.Serializable;

/**
 * Clase abstracta que define los atributos y comportamiento común
 * de todos los vehículos del sistema.
 * 
 * @author Kevin
 * @version 1.0
 * @since 2025-10-16
 */
public abstract class Vehiculo implements Serializable {

    protected String placa;
    protected String marca;
    protected String modelo;
    protected double capacidadCarga;
    protected Conductor conductor;

    /**
     * Constructor general para inicializar un vehículo.
     * 
     * @param placa           Placa del vehículo
     * @param marca           Marca del vehículo
     * @param modelo          Modelo del vehículo
     * @param capacidadCarga  Capacidad de carga en kilogramos
     * @param conductor       Conductor asignado al vehículo
     */
    public Vehiculo(String placa, String marca, String modelo, double capacidadCarga, Conductor conductor) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.capacidadCarga = capacidadCarga;
        this.conductor = conductor;
    }

    // Getters y setters con documentación
    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getCapacidadCarga() { return capacidadCarga; }
    public Conductor getConductor() { return conductor; }

    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }
    public void setConductor(Conductor conductor) { this.conductor = conductor; }

    /**
     * Muestra la información general del vehículo.
     * 
     * @return Descripción detallada del vehículo.
     */
    @Override
    public String toString() {
        return "Vehículo [placa=" + placa + ", marca=" + marca + ", modelo=" + modelo +
                ", capacidadCarga=" + capacidadCarga + ", conductor=" + conductor + "]";
    }
}
