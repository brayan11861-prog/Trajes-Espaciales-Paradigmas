package modelo;


public class SistemaFiltrado extends Sistema {
    private String tipoFiltro;
    private int nivelPureza;

    public SistemaFiltrado(String nombre, String tipoFiltro, int nivelPureza) {
        super(nombre);
        this.tipoFiltro = tipoFiltro;
        this.nivelPureza = nivelPureza;
    }

    @Override
    public void activar() {
        activo = true;
        System.out.println("Sistema de filtrado activado con filtro " + tipoFiltro);
    }

    @Override
    public void desactivar() {
        activo = false;
        System.out.println("Sistema de filtrado desactivado.");
    }

    public void reemplazarFiltro(String nuevoFiltro) {
        this.tipoFiltro = nuevoFiltro;
        System.out.println("Filtro reemplazado por: " + nuevoFiltro);
    }

    @Override
    public String toString() {
        return "SistemaFiltrado{" + super.toString() +
                ", tipoFiltro='" + tipoFiltro + '\'' +
                ", nivelPureza=" + nivelPureza +
                '}';
    }
}

