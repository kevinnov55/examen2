package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.*;
import java.util.ArrayList;

/**
 * Interfaz que define las operaciones CRUD
 * (Crear, Leer, Actualizar, Eliminar) sobre vehículos.
 * 
 * @author Kevin
 * @version 1.0
 * @since 2025-10-16
 */
public interface OperacionCrud {

    /**
     * Crea un nuevo vehículo en la lista.
     * @param v Vehículo a registrar
     */
    void crear(Vehiculo v);

    /**
     * Busca un vehículo por su placa.
     * @param placa Placa del vehículo
     * @return Vehículo encontrado o null si no existe
     */
    Vehiculo buscar(String placa);

    /**
     * Modifica la información de un vehículo existente.
     * @param placa Placa del vehículo a modificar
     * @param nuevo Vehículo con los nuevos datos
     */
    void modificar(String placa, Vehiculo nuevo);

    /**
     * Elimina un vehículo de la lista.
     * @param placa Placa del vehículo a eliminar
     */
    void eliminar(String placa);

    /** Lista todos los vehículos registrados */
    void listar();

    /** @return Lista actual de vehículos */
    ArrayList<Vehiculo> getListaVehiculos();

    /** @param lista Nueva lista de vehículos */
    void setListaVehiculos(ArrayList<Vehiculo> lista);
}
