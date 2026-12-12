
public class ArmaLarga extends Arma implements Comparable<ArmaLarga> {
    private boolean tieneSelloRenar;
    private String descripcionUso;
    private int nivel;

    public ArmaLarga(String marca, double calibre, int capacidadMuniciones, int alcanceMetros, EstadoArma estado, boolean tieneSelloRenar, String descripcionUso, int nivel) {
        super(marca, calibre, capacidadMuniciones, alcanceMetros, estado);

        //evitamos instanciar un arna con nivel fuera de rango
        if (nivel < 1 || nivel > 5) {
            throw new IllegalArgumentException("Ingresó el valor \"" + nivel + "\", el nivel del arma larga debe estar entre 1 y 5.");
        }

        this.tieneSelloRenar = tieneSelloRenar;
        this.descripcionUso = descripcionUso;
        this.nivel = nivel;
    }

    @Override
    public int compareTo(ArmaLarga otra) {
        return Integer.compare(this.nivel, otra.nivel);
    }

    public boolean isTieneSelloRenar() {
        return tieneSelloRenar;
    }

    public void setTieneSelloRenar(boolean tieneSelloRenar) {
        this.tieneSelloRenar = tieneSelloRenar;
    }

    public String getDescripcionUso() {
        return descripcionUso;
    }

    public void setDescripcionUso(String descripcionUso) {
        this.descripcionUso = descripcionUso;
    }

    public int getNivel() {
        return nivel;
    }

//    public void setNivel(int nivel) {
//        this.nivel = nivel;
//    }

    public void compararCon(ArmaLarga otra) {
        if (otra == null) {
            System.out.println("Error: No se puede comparar con un arma nula");
            return;
        }

        int resultado = this.compareTo(otra);

        if (resultado > 0) {
            System.out.println("El arma \"" + this.getMarca() + " (Nivel " + this.getNivel() + ")\" tiene MAYOR nivel que el arma \"" + otra.getMarca() + " (Nivel " + otra.getNivel() + ")\".");

        } else if (resultado < 0) {
            System.out.println("El arma \"" + this.getMarca() + " (Nivel " + this.getNivel() + ")\" tiene MENOR nivel que el arma \"" + otra.getMarca() + " (Nivel " + otra.getNivel() + ")\".");
        } else {
            System.out.println("El arma \"" + this.getMarca() + " (Nivel " + this.getNivel() + ")\" tiene IGUAL nivel que el arma \"" + otra.getMarca() + " (Nivel " + otra.getNivel() + ")\".");
        }

    }

    @Override
    public String toString() {
        return "[Arma Larga] " + super.toString() + " | Sello RENAR: " + (tieneSelloRenar ? "Sí" : "No") + " | Uso: " + descripcionUso + " | Nivel " + nivel;
    }

}
