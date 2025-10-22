package modelo;


public class Casco extends Componente {
 private boolean tieneVisorPolarizado;
 private double nivelOxigeno;

 public Casco(String nombre, String material, double peso, boolean activo, boolean tieneVisorPolarizado, double nivelOxigeno) {
     super(nombre, material, peso, activo);
     this.tieneVisorPolarizado = tieneVisorPolarizado;
     this.nivelOxigeno = nivelOxigeno;
 }

 @Override
 public void activar() {
     setActivo(true);
     System.out.println("Casco activado: sistema de oxígeno funcionando.");
 }


 public boolean isTieneVisorPolarizado() {
     return tieneVisorPolarizado;
 }

 public void setTieneVisorPolarizado(boolean tieneVisorPolarizado) {
     this.tieneVisorPolarizado = tieneVisorPolarizado;
 }

 public double getNivelOxigeno() {
     return nivelOxigeno;
 }

 public void setNivelOxigeno(double nivelOxigeno) {
     this.nivelOxigeno = nivelOxigeno;
 }

 @Override
 public String toString() {
     return "Casco{" + super.toString() +
             ", tieneVisorPolarizado=" + tieneVisorPolarizado +
             ", nivelOxigeno=" + nivelOxigeno +
             '}';
 }
}
