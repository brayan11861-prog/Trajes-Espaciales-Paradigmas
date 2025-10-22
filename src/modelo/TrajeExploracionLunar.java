package modelo;


public class TrajeExploracionLunar extends TrajeEspacial {
    private double resistenciaRadiacion;
    private boolean tienePropulsorPequeño;

    public TrajeExploracionLunar(String id, String modelo, String version, double pesoTotal,
                                 Casco casco, Peto peto, Pantalones pantalones, Botas botas,
                                 Guantes guantes, SoporteVital soporteVital,
                                 double resistenciaRadiacion, boolean tienePropulsorPequeño) {
        super(id, modelo, version, pesoTotal, casco, peto, pantalones, botas, guantes, soporteVital);
        this.resistenciaRadiacion = resistenciaRadiacion;
        this.tienePropulsorPequeño = tienePropulsorPequeño;
    }

    public void activarPropulsor() {
        if (tienePropulsorPequeño) {
            System.out.println("Propulsor lunar activado.");
        } else {
            System.out.println("Este traje no posee propulsor.");
        }
    }

    @Override
    public String toString() {
        return "TrajeExploracionLunar{" + super.toString() +
                ", resistenciaRadiacion=" + resistenciaRadiacion +
                ", tienePropulsorPequeño=" + tienePropulsorPequeño +
                '}';
    }
}
