package modelo;

public class TrajeEmergencia extends TrajeEspacial {

    private SistemaEmergencia sistemaEmergencia; 
    private int nivelProteccionRadiacion;

    public TrajeEmergencia(String id, String modelo, String version, double pesoTotal,
                           Casco casco, Peto peto, Pantalones pantalones, Botas botas,
                           Guantes guantes, SoporteVital soporteVital,
                           SistemaEmergencia sistemaEmergencia, int nivelProteccionRadiacion) {
        super(id, modelo, version, pesoTotal, casco, peto, pantalones, botas, guantes, soporteVital);
        this.sistemaEmergencia = sistemaEmergencia;
        this.nivelProteccionRadiacion = nivelProteccionRadiacion;
    }

    public void activarEmergencia() {
        System.out.println("⚠️ Emergencia activada: el traje " + getModelo() + " está protegiendo al astronauta.");
    }

    @Override
    public String toString() {
        return "TrajeEmergencia [" + super.toString() +
                ", nivelProteccionRadiacion=" + nivelProteccionRadiacion +
                ", sistemaEmergencia=" + (sistemaEmergencia != null ? sistemaEmergencia : "No asignado") +
                "]";
    }

    // Getters y Setters
    public SistemaEmergencia getSistemaEmergencia() {
        return sistemaEmergencia;
    }

    public void setSistemaEmergencia(SistemaEmergencia sistemaEmergencia) {
        this.sistemaEmergencia = sistemaEmergencia;
    }

    public int getNivelProteccionRadiacion() {
        return nivelProteccionRadiacion;
    }

    public void setNivelProteccionRadiacion(int nivelProteccionRadiacion) {
        this.nivelProteccionRadiacion = nivelProteccionRadiacion;
    }
}
