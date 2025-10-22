package modelo;

public class Peto extends Componente {
    private double nivelProteccion;
    private boolean tieneRefuerzoPecho;

    public Peto(String nombre, String material, double peso, boolean activo, double nivelProteccion, boolean tieneRefuerzoPecho) {
        super(nombre, material, peso, activo);
        this.nivelProteccion = nivelProteccion;
        this.tieneRefuerzoPecho = tieneRefuerzoPecho;
    }

    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Peto activado: sensores de presión listos.");
    }

    public double getNivelProteccion() {
        return nivelProteccion;
    }

    public void setNivelProteccion(double nivelProteccion) {
        this.nivelProteccion = nivelProteccion;
    }

    public boolean isTieneRefuerzoPecho() {
        return tieneRefuerzoPecho;
    }

    public void setTieneRefuerzoPecho(boolean tieneRefuerzoPecho) {
        this.tieneRefuerzoPecho = tieneRefuerzoPecho;
    }

    @Override
    public String toString() {
        return "Peto{" + super.toString() +
                ", nivelProteccion=" + nivelProteccion +
                ", tieneRefuerzoPecho=" + tieneRefuerzoPecho +
                '}';
    }
}
