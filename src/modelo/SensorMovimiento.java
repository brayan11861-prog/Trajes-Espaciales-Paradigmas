package modelo;


public class SensorMovimiento {
    private String tipo;
    private double sensibilidad;
    private boolean activo;

    public SensorMovimiento(String tipo, double sensibilidad) {
        this.tipo = tipo;
        this.sensibilidad = sensibilidad;
        this.activo = false;
    }

    public void activar() {
        activo = true;
        System.out.println("Sensor de movimiento activado.");
    }

    public void detectarMovimiento() {
        if (activo)
            System.out.println("Movimiento detectado con sensibilidad: " + sensibilidad);
        else
            System.out.println("Sensor desactivado.");
    }

    @Override
    public String toString() {
        return "SensorMovimiento{" +
                "tipo='" + tipo + '\'' +
                ", sensibilidad=" + sensibilidad +
                ", activo=" + activo +
                '}';
    }
}
