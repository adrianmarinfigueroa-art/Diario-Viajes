package diario;

//Importamos la clase array para usar listas.
import java.util.ArrayList;

import java.io.FileWriter;

import java.io.PrintWriter;

import java.io.IOException;

import diario.repositorio.ViajeRepositorio;

import java.io.File;

import java.util.ArrayList;

public class Diario {

    //Lista donde se guardarán los viajes
    private ArrayList<Viaje> listaViajes = new ArrayList<>();

    //Método para añadir un nuevo viaje al diario.
    public void agregarViaje(Viaje nuevoViaje) {
        listaViajes.add(nuevoViaje);
    }
    
    public ArrayList<Viaje> getListaViajes() {
    return listaViajes;
}

    //Método para mostrar todos los viajes guardados.
    public void mostrarViajes() {
        for (Viaje v : listaViajes) {
            System.out.println("------------------");
            System.out.println("Destino: " + v.getDestino());
            System.out.println("Fecha: " + v.getFecha());
            System.out.println("Kilómetros: " + v.getKm());
            System.out.println("Notas: " + v.getNotas());

        }
        if (listaViajes.isEmpty()) {
            System.out.println("No hay viajes registrados aún.");
        }
    }

    //Método para buscar por destino
    public void buscarPorDestino(String destinoBuscado) {
        boolean encontrado = false;

        for (Viaje v : listaViajes) {
            if (v.getDestino().equalsIgnoreCase(destinoBuscado)) {
                System.out.println("--------------------");
                System.out.println("Destino: " + v.getDestino());
                System.out.println("Fecha: " + v.getFecha());
                System.out.println("Kilómetros: " + v.getKm());
                System.out.println("Notas: " + v.getNotas());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró ningún viaje con ese destino.");
        }

    }

    //Método para buscar cuantos viajes se han realizado.
    public void numeroDeViajes() {
        System.out.println("Número de viajes registrados:  " + listaViajes.size());
    }

    //Método para contar el total de Km.
    public void totalKm() {
        int totalKm = 0;
        for (Viaje v : listaViajes) {
            totalKm += v.getKm();
        }
        System.out.println("El número total de Km es: " + totalKm + " Km");
    }

    //Método para mostrar los destinos.
    public void destinos() {
        System.out.println("Estos son los destinos que ha recorrido: ");
        for (Viaje v : listaViajes) {
            System.out.println("- " + v.getDestino());

        }

    }

    //Calcular promedio de kilómetros.
    public void promedio() {
        if (listaViajes.isEmpty()) {
            System.out.println("No hay viajes registrados. No se puede calcular el promedio. ");
        } else {
            int totalKm = 0;
            int numeroDeViajes = listaViajes.size();

            for (Viaje v : listaViajes) {
                totalKm += v.getKm();
            }

            double promedio = totalKm / (double) numeroDeViajes;
            System.out.println("El promedio de Km por viaje es: " + promedio + " Km.");
        }
    }

    //Mostrar los viajes largos.
    public void viajesLargos() {
        boolean hayLargos = false;
        for (Viaje v : listaViajes) {
            if (v.getKm() > 160) {
                System.out.println("Los viajes más largos son: " + v.getDestino() + " con " + v.getKm() + " Km");
                hayLargos = true;
            }
        }

        if (!hayLargos) {
            System.out.println("No hay viajes de más de 160 Km.");
        }
    }

    //Borrar viaje.
    public void borrarViaje(String destinoBorrar) {
        boolean viajeBorrado = false;
        for (int v = 0; v < listaViajes.size(); v++) {
            Viaje viaje = listaViajes.get(v);

            if (viaje.getDestino().equalsIgnoreCase(destinoBorrar)) {
                listaViajes.remove(v);
                System.out.println("El viaje " + viaje.getDestino() + " Se ha borrado de la lista.");
                viajeBorrado = true;
            }

        }
        if (!viajeBorrado) {
            System.out.println("No se encontró el viaje que buscabas.");
        }

    }

   public void guardarArchivo(String nombreArchivo) {
    ViajeRepositorio repositorio = new ViajeRepositorio();
    repositorio.guardarViajes(nombreArchivo, listaViajes);
}
    
    public void cargarViajesDesdeArchivo(File archivo) {
        ViajeRepositorio repositorio = new ViajeRepositorio();
        
        ArrayList<Viaje> viajesCargados = repositorio.cargarViajes(archivo);
        
        this.listaViajes = viajesCargados;
        
    }

}
