public abstract class Arma {
    private String marca;
    private double calibre;
    private int capacidadMuniciones;
    private int alcanceMetros;
    private EstadoArma estado;
    private Policia policia;

    public Arma(String marca, double calibre, int capacidadMuniciones, int alcanceMetros, EstadoArma estado) {
        this.marca = marca;
        this.calibre = calibre;
        this.capacidadMuniciones = capacidadMuniciones;
        this.alcanceMetros = alcanceMetros;
        this.estado = estado;
    }

    public String getMarca() {
        return marca;
    }

//    public void setMarca(String marca) {
//        this.marca = marca;
//    }

    public double getCalibre() {
        return calibre;
    }

//    public void setCalibre(double calibre) {
//        this.calibre = calibre;
//    }

    public int getCapacidadMuniciones() {
        return capacidadMuniciones;
    }

    public void setCapacidadMuniciones(int capacidadMuniciones) {
        this.capacidadMuniciones = capacidadMuniciones;
    }

    public int getAlcanceMetros() {
        return alcanceMetros;
    }

    public void setAlcanceMetros(int alcanceMetros) {
        this.alcanceMetros = alcanceMetros;
    }

    public EstadoArma getEstado() {
        return estado;
    }

    public void setEstado(EstadoArma estado) {
        this.estado = estado;
    }

    public Policia getPolicia() {
        return policia;
    }

    public void setPolicia(Policia policia) {
        this.policia = policia;
    }

    public boolean estaEnCondiciones() {
        return this.estado == EstadoArma.EN_USO && this.calibre >= 9;
    }

    @Override
    public String toString() {
        String infoPolicia = (policia == null) ? "Sin asignar" : policia.toString();

        //    if( policia == null ){
//        infoPolicia = "Sin asignar";
//    } else{
//        infoPolicia =policia.getNombre()+ "" + policia.getApellido()+ " (Legajo: " + policia.getLegajo() + ")";
//    }

        return "Marca: " + marca + " | Calibre: " + calibre + "mm" + " | Municiones: " + capacidadMuniciones + " | Alcance: " + alcanceMetros + "m" + " | Estado: " + estado + " | Asignado a: " + infoPolicia;

    }
}
