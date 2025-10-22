package modelo;

public class Medida {
    private double altura;
    private double peso;
    private double talla;

    public Medida(double altura, double peso, double talla) {
        this.altura = altura;
        this.peso = peso;
        this.talla = talla;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getTalla() {
        return talla;
    }

    public void setTalla(double talla) {
        this.talla = talla;
    }

    public void mostrarMedidas() {
        System.out.println("📏 Altura: " + altura + "m, Peso: " + peso + "kg, Talla: " + talla);
    }

    @Override
    public String toString() {
        return "Medida{" +
                "altura=" + altura +
                ", peso=" + peso +
                ", talla=" + talla +
                '}';
    }
}
