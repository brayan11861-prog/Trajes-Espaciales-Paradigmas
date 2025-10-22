package vision;

import modelo.*;

public class main {
    public static void main(String[] args) {
//Este es el primer main que creo, donde no use CRUD asi que este quedara aqui para ver los cambios que hice con lo aprendido usando CRUD
        
        Casco casco1 = new Casco("C-01", "Transparente reforzado", 0, true, false, 0);
        Peto peto1 = new Peto("P-01", "Titanio ultraligero", 5.2, false, 0, false);
        Pantalones pantalones1 = new Pantalones("PA-01", "Aislante térmico", 3.1, false, false, 0);
        Botas botas1 = new Botas("B-01", "Antigravedad", 2.0, false, false, 0);
        Guantes guantes1 = new Guantes("G-01", "Sensor táctil", 0, true, false, false);

        
        SoporteVital soporte1 = new SoporteVital("SV-01", 98.5, 21.0, 1.0);

        
        TrajeEspacial trajeEmergencia = new TrajeEmergencia(
                "T-001", "Eagle", "v1.0", 15.4,
                casco1, peto1, pantalones1, botas1, guantes1, soporte1,
                null, 0
        );

        TrajeEspacial trajeMantenimiento = new TrajeMantenimientoOrbital(
                "T-002", "Falcon", "v2.1", 18.6,
                casco1, peto1, pantalones1, botas1, guantes1, soporte1,
                0, false
        );

        
        Astronauta astro1 = new Astronauta("Brayan", "ASTR-01", "Misión Marte");
        Astronauta astro2 = new Astronauta("Camila", "ASTR-02", "Órbita lunar");

        
        astro1.asignarTraje(trajeEmergencia);
        astro2.asignarTraje(trajeMantenimiento);

       
        System.out.println("--- Monitoreo de trajes ---");
        astro1.monitorearTraje();
        astro2.monitorearTraje();

        
        System.out.println("--- Reparación directa ---");
        System.out.println(trajeEmergencia.toString());
        System.out.println(trajeMantenimiento.toString());
    }
}
