package modelo;

public class TrajeMantenimientoOrbital extends TrajeEspacial {
	private int cantidadHerramientasIntegradas;
	private boolean tieneConexionRobotica;

	public TrajeMantenimientoOrbital(String id, String modelo, String version, double pesoTotal, Casco casco, Peto peto,
			Pantalones pantalones, Botas botas, Guantes guantes, SoporteVital soporteVital,
			int cantidadHerramientasIntegradas, boolean tieneConexionRobotica) {
		super(id, modelo, version, pesoTotal, casco, peto, pantalones, botas, guantes, soporteVital);
		this.cantidadHerramientasIntegradas = cantidadHerramientasIntegradas;
		this.tieneConexionRobotica = tieneConexionRobotica;
	}

	public void conectarRobot() {
		if (tieneConexionRobotica)
			System.out.println("Conectado al brazo robótico de mantenimiento.");
		else
			System.out.println("Este traje no tiene conexión robótica.");
	}

	@Override
	public String toString() {
		return "TrajeMantenimientoOrbital{" + super.toString() + ", cantidadHerramientasIntegradas="
				+ cantidadHerramientasIntegradas + ", tieneConexionRobotica=" + tieneConexionRobotica + '}';
	}
}
