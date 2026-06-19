
package diario;


public class Viaje {
    
    //Atributos de la clase (permiten guardar los datos)
    private String destino;
    private String fecha;
    private int km;
    private String notas;
    
    //Constructor: Se ejecuta automáticamente al crear un objeto de esta clase.
    //Da valor inicial a los atributos del viaje (destino, fecha, km y notas).
    public Viaje(String destino, String fecha, int km, String notas) {    
        this.destino = destino;
        this.fecha = fecha;
        this.km = km;
        this.notas = notas;
    }

    //Método get: Permite leer los datos. (Consultar el dato)
    public String getDestino() {
        return destino;
    }

    //Método set: Permite cambiarlo. (Editar el dato)
    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getKm() {
        return km;
    }

    public void setKm(int km) {
        this.km = km;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }
    
    
}
