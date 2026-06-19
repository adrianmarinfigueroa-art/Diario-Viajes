package diario;

import java.io.File;
import java.util.Scanner;
import diario.vista.VentanaPrincipal;

public class Main {

    public static void main(String[] args) {

        //Creamos clase Scanner para poder interactuar con el usuario.
        Scanner sc = new Scanner(System.in);

        //Crear el diario (lista vacía)
        Diario miDiario = new Diario();

        //Cargar viajes guardados desde archivo
        File archivo = new File("diario.txt");
        miDiario.cargarViajesDesdeArchivo(archivo);

        VentanaPrincipal ventana = new VentanaPrincipal(miDiario);
        ventana.setVisible(true);

        /*//Crear un viaje
        Viaje v1 = new Viaje("Ninh Binh", "2024-11-02", 180, "Carreteras verdes, silencio absoluto");
        Viaje v2 = new Viaje("Bac Son", "2024-11-07", 120, "Campos de agricultura.");
        Viaje v3 = new Viaje("Ladak", "2025-07-20", 160, "Cañones y paso de carretera precioso");
        Viaje v4 = new Viaje("Varanasi", "2025-07-15", 200, "Diferente a todo.");

        //Agregar el viaje al diario
        miDiario.agregarViaje(v1);
        miDiario.agregarViaje(v2);
        miDiario.agregarViaje(v3);
        miDiario.agregarViaje(v4);
        */
        

        //Declaramos una variable con un valor que permita entrar en el bucle.
        int opcion = 0;

        //Usamos un blucle while para mostrar el menú. Mientras el usuario no pulse 8 se seguirá mostrando
        while (opcion != 8) {
            System.out.println("1. Registrar un viaje.");
            System.out.println("2. Buscar un viaje.");
            System.out.println("3. Ver todos viajes.");
            System.out.println("4. Ver la media de Km realizada.");
            System.out.println("5. Ver los viajes más largos.");
            System.out.println("6. Borrar viaje.");
            System.out.println("7. Guardar viaje.");
            System.out.println("8. Salir");

            opcion = sc.nextInt();
            sc.nextLine();
            //Usaremos un switch para la selección de método.
            switch (opcion) {
                case 1:
                    System.out.println("Añada el destino: ");
                    String destino = sc.nextLine();

                    System.out.println("Añada la fecha:");
                    String fecha = sc.nextLine();

                    System.out.println("Añada los Km: ");
                    int km = sc.nextInt();

                    sc.nextLine();

                    System.out.println("Añada las notas: ");
                    String notas = sc.nextLine();

                    //Creamos el objeto viaje donde guardaremos los datos recogidos.
                    Viaje nuevoViaje = new Viaje(destino, fecha, km, notas);

                    //Usamos el método de la clase Diario para guardarlo:
                    miDiario.agregarViaje(nuevoViaje);
                    System.out.println("Viaje registrado correctamente.");

                    break;

                case 2:
                    System.out.println("Indique el destino del viaje: ");
                    String Destino = sc.nextLine();

                    //Agregamos el método que nos permite buscar nuestro destino:
                    miDiario.buscarPorDestino(Destino);

                    break;

                case 3:
                    miDiario.mostrarViajes();

                    break;

                case 4:
                    miDiario.promedio();

                    break;

                case 5:
                    miDiario.viajesLargos();

                    break;
                case 6:
                    System.out.println("Indique el nombre del destino que el viaje quiere borrar: ");
                    String destinoBorrar = sc.nextLine();

                    miDiario.borrarViaje(destinoBorrar);

                    break;

                case 7:
                    System.out.println("Su viaje se guardó correctamente.");
                    miDiario.guardarArchivo("diario.txt");

                    break;

                case 8:
                    System.out.println("Hasta pronto.");
                    break;

                default:
                    System.out.println("No ha seleccionado ninguna opción.");

                    break;
            }
        }

    }
}

/*Pruebas automáticas
        //Mostrar los viajes guardados
        miDiario.mostrarViajes();

        //Buscar un viaje por el destino.
        miDiario.buscarPorDestino("Madrid");

        //Comprobar el número de viajes registrado.
        miDiario.numeroDeViajes();

        //Mostrar el número total de Km.
        miDiario.totalKm();

        //Mostrar solo los destinos que ha recorrido.
        miDiario.destinos();

        //Mostrar el promedio de Km.
        miDiario.promedio();

        //Mostrar los viajes más largos.
        miDiario.viajesLargos();
 */
