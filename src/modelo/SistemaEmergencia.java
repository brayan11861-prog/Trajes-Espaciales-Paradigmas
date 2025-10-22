package modelo;

public class SistemaEmergencia extends Sistema {
    private double nivelAlerta;
    private boolean oxigenoExtra;

    public SistemaEmergencia(String nombre, double nivelAlerta, boolean oxigenoExtra) {
        super(nombre);
        this.nivelAlerta = nivelAlerta;
        this.oxigenoExtra = oxigenoExtra;
    }

    @Override
    public void activar() {
        activo = true;
        System.out.println("⚠️ Sistema de emergencia activado. Nivel de alerta: " + nivelAlerta);
    }

    @Override
    public void desactivar() {
        activo = false;
        System.out.println("Sistema de emergencia desactivado.");
    }

    @Override
    public String toString() {
        return "SistemaEmergencia{" +
                "nombre='" + nombre + '\'' +
                ", nivelAlerta=" + nivelAlerta +
                ", oxigenoExtra=" + oxigenoExtra +
                ", activo=" + activo +
                '}';
    }
}
