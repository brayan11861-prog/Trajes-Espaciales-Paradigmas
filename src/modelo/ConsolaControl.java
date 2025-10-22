package modelo;


public class ConsolaControl {
    private String id;
    private boolean encendida;
    private String ultimaLectura;

    public ConsolaControl(String id) {
        this.id = id;
        this.encendida = false;
    }

    public void encender() {
        encendida = true;
        System.out.println("Consola encendida.");
    }

    public void mostrarLectura(String lectura) {
        this.ultimaLectura = lectura;
        System.out.println("Lectura actual: " + lectura);
    }

    public void apagar() {
        encendida = false;
        System.out.println("Consola apagada.");
    }

    @Override
    public String toString() {
        return "ConsolaControl{" +
                "id='" + id + '\'' +
                ", encendida=" + encendida +
                ", ultimaLectura='" + ultimaLectura + '\'' +
                '}';
    }
}
