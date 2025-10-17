package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.*;
import java.util.ArrayList;

/**
 * Implementación de la interfaz OperacionCrud.
 * Usa un ArrayList para gestionar los vehículos.
 * 
 * @author Kevin
 * @version 1.0
 * @since 2025-10-16
 */
public class ImplOperacionCrud {

    private ArrayList<Vehiculo> listaVehiculos;

    /**
     * Constructor que inicializa la lista de vehículos.
     * 
     * @param tamanoInicial Tamaño inicial del ArrayList
     */
    public ImplOperacionCrud(int tamanoInicial) {
        listaVehiculos = new ArrayList<>(tamanoInicial);
    }

    /** {@inheritDoc} */
    public void crear(Vehiculo v) {
        listaVehiculos.add(v);
        System.out.println("Vehículo agregado correctamente.");
    }

    /** {@inheritDoc} */
    public Vehiculo buscar(String placa) {
        for (Vehiculo v : listaVehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) return v;
        }
        return null;
    }

    /** {@inheritDoc} */
    public void modificar(String placa, Vehiculo nuevo) {
        for (int i = 0; i < listaVehiculos.size(); i++) {
            if (listaVehiculos.get(i).getPlaca().equalsIgnoreCase(placa)) {
                listaVehiculos.set(i, nuevo);
                System.out.println("Vehículo modificado correctamente.");
                return;
            }
        }
        System.out.println("Vehículo no encontrado para modificar.");
    }

    /** {@inheritDoc} */

    public void eliminar(String placa) {
        Vehiculo encontrado = buscar(placa);
        if (encontrado != null) {
            listaVehiculos.remove(encontrado);
            System.out.println("Vehículo eliminado correctamente.");
        } else {
            System.out.println("Vehículo no encontrado para eliminar.");
        }
    }

    /** {@inheritDoc} */
    public void listar() {
        if (listaVehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados.");
        } else {
            for (Vehiculo v : listaVehiculos) {
                System.out.println(v);
            }
        }
    }

    /** {@inheritDoc} */

    public ArrayList<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    /** {@inheritDoc} */
    public void setListaVehiculos(ArrayList<Vehiculo> lista) {
        this.listaVehiculos = lista;
    }
}

