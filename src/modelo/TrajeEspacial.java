package modelo;

public abstract class TrajeEspacial {
    
    private String id;
    private String modelo;
    private String version;
    private double pesoTotal;

    
    private Casco casco;
    private Peto peto;
    private Pantalones pantalones;
    private Botas botas;
    private Guantes guantes;
    private SoporteVital soporteVital;

    
    public TrajeEspacial(String id, String modelo, String version, double pesoTotal,
                         Casco casco, Peto peto, Pantalones pantalones, Botas botas,
                         Guantes guantes, SoporteVital soporteVital) {
        this.id = id;
        this.modelo = modelo;
        this.version = version;
        this.pesoTotal = pesoTotal;
        this.casco = casco;
        this.peto = peto;
        this.pantalones = pantalones;
        this.botas = botas;
        this.guantes = guantes;
        this.soporteVital = soporteVital;
    }

    
    public void realizarChequeoSistema() {
        System.out.println(" Chequeando sistemas del " + getTipo() + "...");
        if (soporteVital != null) soporteVital.monitorear();
    }

    public void repararTraje() {
        System.out.println(" Reparando traje " + modelo + "...");
    }

    public String getTipo() {
        return this.getClass().getSimpleName();
    }

   
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public double getPesoTotal() { return pesoTotal; }
    public void setPesoTotal(double pesoTotal) { this.pesoTotal = pesoTotal; }

    public Casco getCasco() { return casco; }
    public void setCasco(Casco casco) { this.casco = casco; }

    public Peto getPeto() { return peto; }
    public void setPeto(Peto peto) { this.peto = peto; }

    public Pantalones getPantalones() { return pantalones; }
    public void setPantalones(Pantalones pantalones) { this.pantalones = pantalones; }

    public Botas getBotas() { return botas; }
    public void setBotas(Botas botas) { this.botas = botas; }

    public Guantes getGuantes() { return guantes; }
    public void setGuantes(Guantes guantes) { this.guantes = guantes; }

    public SoporteVital getSoporteVital() { return soporteVital; }
    public void setSoporteVital(SoporteVital soporteVital) { this.soporteVital = soporteVital; }

    
    @Override
    public String toString() {
        return "TrajeEspacial{" +
                "id='" + id + '\'' +
                ", modelo='" + modelo + '\'' +
                ", version='" + version + '\'' +
                ", pesoTotal=" + pesoTotal +
                ", casco=" + (casco != null ? "Presente" : "No incluido") +
                ", soporteVital=" + (soporteVital != null ? "Activo" : "Inactivo") +
                '}';
    }

}
