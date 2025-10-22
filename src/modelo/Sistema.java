package modelo;

public abstract class Sistema {
    protected String nombre;
    protected boolean activo;

    public Sistema(String nombre) {
        this.nombre = nombre;
        this.activo = false;
    }

    public abstract void activar();
    public abstract void desactivar();

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Sistema{" +
                "nombre='" + nombre + '\'' +
                ", activo=" + activo +
                '}';
    }
}

