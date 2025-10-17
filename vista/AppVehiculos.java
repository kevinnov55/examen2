package co.edu.poli.parcial.vista;

import co.edu.poli.parcial.model.*;
import co.edu.poli.parcial.servicios.*;
import java.io.*;
import java.util.*;

/**
 * Clase principal que representa la aplicación de gestión de vehículos.
 * Permite realizar operaciones CRUD (crear, leer, actualizar, eliminar)
 * e incluye funcionalidad para guardar y cargar los datos mediante serialización.
 *
 * <p>El sistema maneja dos tipos de vehículos: {@link Bus} y {@link Camion},
 * ambos heredan de la clase abstracta {@link Vehiculo}.</p>
 *
 * @author Kevin
 * @version 2.0
 * @since 2025-10-16
 */
public class AppVehiculos {

    /** Nombre del archivo donde se serializan los datos. */
    private static final String ARCHIVO = "vehiculos.dat";

    /** Instancia del CRUD que maneja la lista de vehículos. */
    private static ImplOperacionCrud crud = new ImplOperacionCrud(0);

    /**
     * Método principal que muestra el menú y controla la ejecución de la aplicación.
     *
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("MENÚ DE GESTIÓN DE VEHÍCULOS");
            System.out.println("1. Crear Bus");
            System.out.println("2. Crear Camión");
            System.out.println("3. Listar todos los vehículos");
            System.out.println("4. Buscar vehículo por placa");
            System.out.println("5. Modificar Camión");
            System.out.println("6. Eliminar Bus");
            System.out.println("7. Guardar en archivo (Serializar)");
            System.out.println("8. Leer desde archivo (Deserializar)");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> crearBus(sc);
                case 2 -> crearCamion(sc);
                case 3 -> crud.listar();
                case 4 -> buscarVehiculo(sc);
                case 5 -> modificarCamion(sc);
                case 6 -> eliminarBus(sc);
                case 7 -> serializar();
                case 8 -> deserializar();
                case 9 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida. Intente nuevamente.");
            }

            if (opcion != 9) {
                System.out.print("Presione ENTER para continuar...");
                sc.nextLine();
            }

        } while (opcion != 9);
        sc.close();
    }
    /**
     * Crea un nuevo objeto {@link Bus} y lo agrega al sistema.
     *
     * @param sc Objeto Scanner para la entrada de datos.
     */
    private static void crearBus(Scanner sc) {
        System.out.println("CREAR BUS");
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        System.out.print("Marca: ");
        String marca = sc.nextLine();
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Capacidad de carga (kg): ");
        double capacidad = sc.nextDouble();
        System.out.print("Número de pasajeros: ");
        int pasajeros = sc.nextInt();
        sc.nextLine();

        System.out.println("DATOS DEL CONDUCTOR");
        System.out.print("ID del conductor: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nombre del conductor: ");
        String nombre = sc.nextLine();
        System.out.print("Licencia del conductor: ");
        String licencia = sc.nextLine();

        Conductor conductor = new Conductor(id, nombre, licencia);
        Bus bus = new Bus(placa, marca, modelo, capacidad, conductor, pasajeros);
        crud.crear(bus);
    }

    /**
     * Crea un nuevo objeto {@link Camion} y lo agrega al sistema.
     *
     * @param sc Objeto Scanner para la entrada de datos.
     */
    private static void crearCamion(Scanner sc) {
        System.out.println("CREAR CAMIÓN");
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        System.out.print("Marca: ");
        String marca = sc.nextLine();
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Capacidad de carga (kg): ");
        double capacidad = sc.nextDouble();
        sc.nextLine();
        System.out.print("Tipo de mercancía (ligera/pesada/perecedera): ");
        String tipo = sc.nextLine();

        System.out.println("DATOS DEL CONDUCTOR");
        System.out.print("ID del conductor: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nombre del conductor: ");
        String nombre = sc.nextLine();
        System.out.print("Licencia del conductor: ");
        String licencia = sc.nextLine();

        Conductor conductor = new Conductor(id, nombre, licencia);
        Camion camion = new Camion(placa, marca, modelo, capacidad, conductor, tipo);
        crud.crear(camion);
    }

    /**
     * Busca un vehículo por su placa e imprime su información.
     *
     * @param sc Objeto Scanner para la entrada de datos.
     */
    private static void buscarVehiculo(Scanner sc) {
        System.out.print("Ingrese la placa del vehículo a buscar: ");
        String placa = sc.nextLine();
        Vehiculo v = crud.buscar(placa);
        if (v != null) {
            System.out.println("Vehículo encontrado:");
            System.out.println(v);
        } else {
            System.out.println("No se encontró un vehículo con esa placa.");
        }
    }

    /**
     * Modifica el tipo de mercancía de un camión existente.
     *
     * @param sc Objeto Scanner para la entrada de datos.
     */
    private static void modificarCamion(Scanner sc) {
        System.out.print("Ingrese la placa del camión a modificar: ");
        String placa = sc.nextLine();
        Vehiculo v = crud.buscar(placa);

        if (v instanceof Camion camion) {
            System.out.print("Nuevo tipo de mercancía: ");
            String tipo = sc.nextLine();
            camion.setTipoMercancia(tipo);
            crud.modificar(placa, camion);
        } else {
            System.out.println("No se encontró un camión con esa placa.");
        }
    }

    /**
     * Elimina un bus del sistema según su placa.
     *
     * @param sc Objeto Scanner para la entrada de datos.
     */
    private static void eliminarBus(Scanner sc) {
        System.out.print("Ingrese la placa del bus a eliminar: ");
        String placa = sc.nextLine();
        Vehiculo v = crud.buscar(placa);

        if (v instanceof Bus) {
            crud.eliminar(placa);
        } else {
            System.out.println("No existe un bus con esa placa.");
        }
    }

    /**
     * Guarda los vehículos en un archivo binario mediante serialización.
     * Usa {@link ObjectOutputStream} para escribir el ArrayList.
     */
    private static void serializar() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(crud.getListaVehiculos());
            System.out.println("Vehículos guardados exitosamente en archivo.");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /**
     * Carga los vehículos desde un archivo binario mediante deserialización.
     * Usa {@link ObjectInputStream} para leer el ArrayList.
     */
    @SuppressWarnings("unchecked")
    private static void deserializar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            ArrayList<Vehiculo> lista = (ArrayList<Vehiculo>) ois.readObject();
            crud.setListaVehiculos(lista);
            System.out.println("Vehículos cargados exitosamente desde archivo.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
