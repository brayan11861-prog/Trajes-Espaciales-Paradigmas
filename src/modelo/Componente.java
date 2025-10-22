package modelo;

public abstract class Componente {
    private String nombre;
    private String material;
    private double peso; 
    private boolean activo;

    public Componente(String nombre, String material, double peso, boolean activo) {
        this.nombre = nombre;
        this.material = material;
        this.peso = peso;
        this.activo = activo;
    }

    
    public abstract void activar();

    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Componente{" +
                "nombre='" + nombre + '\'' +
                ", material='" + material + '\'' +
                ", peso=" + peso +
                ", activo=" + activo +
                '}';
    }
}
