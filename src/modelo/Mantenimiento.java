package modelo;

public class Mantenimiento {
    private String codigo;
    private String fecha;
    private String descripcion;
    private String encargado;

    public Mantenimiento(String codigo, String fecha, String descripcion, String encargado) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.encargado = encargado;
    }

    public void programarMantenimiento() {
        System.out.println("Mantenimiento programado para: " + fecha);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEncargado() {
        return encargado;
    }

    public void setEncargado(String encargado) {
        this.encargado = encargado;
    }

    @Override
    public String toString() {
        return "Mantenimiento{" +
                "codigo='" + codigo + '\'' +
                ", fecha='" + fecha + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", encargado='" + encargado + '\'' +
                '}';
    }
}

