package modelo;


public class Botas extends Componente {
    private boolean antideslizantes;
    private double nivelPresion;

    public Botas(String nombre, String material, double peso, boolean activo, boolean antideslizantes, double nivelPresion) {
        super(nombre, material, peso, activo);
        this.antideslizantes = antideslizantes;
        this.nivelPresion = nivelPresion;
    }

    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Botas activadas: ajuste de presión completado.");
    }

    public boolean isAntideslizantes() {
        return antideslizantes;
    }

    public void setAntideslizantes(boolean antideslizantes) {
        this.antideslizantes = antideslizantes;
    }

    public double getNivelPresion() {
        return nivelPresion;
    }

    public void setNivelPresion(double nivelPresion) {
        this.nivelPresion = nivelPresion;
    }

    @Override
    public String toString() {
        return "Botas{" + super.toString() +
                ", antideslizantes=" + antideslizantes +
                ", nivelPresion=" + nivelPresion +
                '}';
    }
}
