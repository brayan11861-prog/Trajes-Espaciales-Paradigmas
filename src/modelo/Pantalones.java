package modelo;



public class Pantalones extends Componente {
    private boolean tieneCalefaccion;
    private double elasticidad;

    public Pantalones(String nombre, String material, double peso, boolean activo, boolean tieneCalefaccion, double elasticidad) {
        super(nombre, material, peso, activo);
        this.tieneCalefaccion = tieneCalefaccion;
        this.elasticidad = elasticidad;
    }

    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Pantalones activados: calefacción iniciada.");
    }

    public boolean isTieneCalefaccion() {
        return tieneCalefaccion;
    }

    public void setTieneCalefaccion(boolean tieneCalefaccion) {
        this.tieneCalefaccion = tieneCalefaccion;
    }

    public double getElasticidad() {
        return elasticidad;
    }

    public void setElasticidad(double elasticidad) {
        this.elasticidad = elasticidad;
    }

    @Override
    public String toString() {
        return "Pantalones{" + super.toString() +
                ", tieneCalefaccion=" + tieneCalefaccion +
                ", elasticidad=" + elasticidad +
                '}';
    }
}
