package modelo;

public class SoporteVital extends Sistema {
    private double nivelOxigeno;
    private double temperatura;
    private double presionInterna;

    public SoporteVital(String nombre, double nivelOxigeno, double temperatura, double presionInterna) {
        super(nombre);
        this.nivelOxigeno = nivelOxigeno;
        this.temperatura = temperatura;
        this.presionInterna = presionInterna;
    }

    @Override
    public void activar() {
        activo = true;
        System.out.println("Soporte vital activado. Oxígeno estable.");
    }

    @Override
    public void desactivar() {
        activo = false;
        System.out.println("Soporte vital desactivado.");
    }

    public void monitorear() {
        System.out.println("Monitoreando: O₂=" + nivelOxigeno + "%, T=" + temperatura + "°C, P=" + presionInterna + " atm.");
    }

    @Override
    public String toString() {
        return "SoporteVital{" +
                "nombre='" + nombre + '\'' +
                ", nivelOxigeno=" + nivelOxigeno +
                ", temperatura=" + temperatura +
                ", presionInterna=" + presionInterna +
                ", activo=" + activo +
                '}';
    }
}

