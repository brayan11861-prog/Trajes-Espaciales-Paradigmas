package modelo;

public class Herramienta {
    private String nombre;
    private String funcion;
    private double peso;

    public Herramienta(String nombre, String funcion, double peso) {
        this.nombre = nombre;
        this.funcion = funcion;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFuncion() {
        return funcion;
    }

    public void setFuncion(String funcion) {
        this.funcion = funcion;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void usar() {
        System.out.println("🔧 Usando herramienta: " + nombre);
    }

    @Override
    public String toString() {
        return "Herramienta{" +
                "nombre='" + nombre + '\'' +
                ", funcion='" + funcion + '\'' +
                ", peso=" + peso +
                '}';
    }
}

