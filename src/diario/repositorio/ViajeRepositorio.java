package diario.repositorio;

import diario.Viaje;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ViajeRepositorio {

    public ArrayList<Viaje> cargarViajes(File archivo) {

        ArrayList<Viaje> viajesCargados = new ArrayList<>();

        try {

            Scanner lector = new Scanner(archivo);

            while (lector.hasNextLine()) {

                String linea = lector.nextLine();
                String[] partes = linea.split(",");

                String destino = partes[0];
                String fecha = partes[1];
                int km = Integer.parseInt(partes[2]);
                String notas = partes[3];

                Viaje viaje = new Viaje(destino, fecha, km, notas);

                viajesCargados.add(viaje);
            }

        } catch (FileNotFoundException e) {

            System.out.println("No se pudo encontrar el archivo.");

        }
        return viajesCargados;
    }

    public void guardarViajes(String nombreArchivo, List<Viaje> listaViajes) {
        try {
            FileWriter fw = new FileWriter(nombreArchivo);
            PrintWriter pw = new PrintWriter(fw);

            for (Viaje v : listaViajes) {
                pw.println(v.getDestino() + "," + v.getFecha() + "," + v.getKm() + "," + v.getNotas());
            }

            pw.close();

        } catch (IOException e) {
            System.out.println("Ha ocurrido un error al guardar el archivo.");
        }
    }

}
