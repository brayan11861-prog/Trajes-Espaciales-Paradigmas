package modelo;


public class Guantes extends Componente {
    private boolean sensiblesAlTacto;
    private boolean aislantes;

    public Guantes(String nombre, String material, double peso, boolean activo, boolean sensiblesAlTacto, boolean aislantes) {
        super(nombre, material, peso, activo);
        this.sensiblesAlTacto = sensiblesAlTacto;
        this.aislantes = aislantes;
    }

    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Guantes activados: sensores táctiles listos.");
    }

    public boolean isSensiblesAlTacto() {
        return sensiblesAlTacto;
    }

    public void setSensiblesAlTacto(boolean sensiblesAlTacto) {
        this.sensiblesAlTacto = sensiblesAlTacto;
    }

    public boolean isAislantes() {
        return aislantes;
    }

    public void setAislantes(boolean aislantes) {
        this.aislantes = aislantes;
    }

    @Override
    public String toString() {
        return "Guantes{" + super.toString() +
                ", sensiblesAlTacto=" + sensiblesAlTacto +
                ", aislantes=" + aislantes +
                '}';
    }
}
