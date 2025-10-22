package modelo;

public class Mision {
    private String nombre;
    private String objetivo;
    private String fechaInicio;
    private int duracionDias;

    public Mision(String nombre, String objetivo, String fechaInicio, int duracionDias) {
        this.nombre = nombre;
        this.objetivo = objetivo;
        this.fechaInicio = fechaInicio;
        this.duracionDias = duracionDias;
    }

    public void iniciarMision() {
        System.out.println("Misión " + nombre + " iniciada con objetivo: " + objetivo);
    }

    public void finalizarMision() {
        System.out.println("Misión " + nombre + " completada.");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    @Override
    public String toString() {
        return "Mision{" +
                "nombre='" + nombre + '\'' +
                ", objetivo='" + objetivo + '\'' +
                ", fechaInicio='" + fechaInicio + '\'' +
                ", duracionDias=" + duracionDias +
                '}';
    }
}
