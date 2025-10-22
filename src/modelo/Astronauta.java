package modelo;

public class Astronauta {
    private String nombre;
    private String identificacion;
    private String misionActual;
    private TrajeEspacial trajeAsignado;

    public Astronauta(String nombre, String identificacion, String misionActual) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.misionActual = misionActual;
    }

    public void asignarTraje(TrajeEspacial traje) {
        this.trajeAsignado = traje;
        System.out.println(nombre + " ha recibido el traje " + traje.getTipo());
    }

    public void monitorearTraje() {
        if (trajeAsignado != null) {
            trajeAsignado.realizarChequeoSistema();
        } else {
            System.out.println("No hay traje asignado para " + nombre);
        }
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setMision(String misionActual) {
        this.misionActual = misionActual;
    }
}