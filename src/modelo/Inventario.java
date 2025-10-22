package modelo;

import java.util.ArrayList;

public class Inventario {
    private String codigo;
    private String categoria;
    private String descripcion;
    private ArrayList<Herramienta> herramientas;
    private ArrayList<Accesorio> accesorios;

    public Inventario(String codigo, String categoria, String descripcion) {
        this.codigo = codigo;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.herramientas = new ArrayList<>();
        this.accesorios = new ArrayList<>();
    }

    public void agregarHerramienta(Herramienta h) {
        herramientas.add(h);
    }

    public void agregarAccesorio(Accesorio a) {
        accesorios.add(a);
    }

    public ArrayList<Herramienta> getHerramientas() {
        return herramientas;
    }

    public ArrayList<Accesorio> getAccesorios() {
        return accesorios;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Inventario{" +
                "codigo='" + codigo + '\'' +
                ", categoria='" + categoria + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", herramientas=" + herramientas.size() +
                ", accesorios=" + accesorios.size() +
                '}';
    }
}
