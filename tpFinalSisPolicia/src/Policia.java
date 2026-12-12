public class Policia {
    private String nombre;
    private String apellido;
    private int legajo;
    private Escuadron escuadron;
    private Arma arma;

    public Policia(String nombre, String apellido, int legajo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getLegajo() {
        return legajo;
    }
//
//    public void setLegajo(int legajo) {
//        this.legajo = legajo;
//    }

    public Escuadron getEscuadron() {
        return escuadron;
    }

    public void setEscuadron(Escuadron escuadron) {
        this.escuadron = escuadron;
    }

    public Arma getArma() {
        return arma;
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    /**
     *
     * si el arma es nula lanza excepcion asi como si el arma esta asignada a otro policia la operacion es rechazada y tambien si el policia actualmente ya tiene otra arma a su cargo
     *
     */

    public void asignarArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("Error: No se puede asignar un arma \"nula\".");
        }
        if (this.arma != null) {
            throw new IllegalStateException("Asignacion rechazada, el policia " + this.getNombre() + " " + this.getApellido() + " ya tiene un arma asignada");

        }
        if (arma.getPolicia() != null) {
            throw new IllegalStateException("Asignacion rechazada, el arma ya esta asignada a otro policia [" + arma.getPolicia().toString() + "].");

        }
        this.arma = arma;
        arma.setPolicia(this);
        System.out.println("Se asigno el arma \"" + arma.getMarca() + "\" al policia " + this.toString() + ".");

    }

    @Override
    public String toString() {
        return "\"" + nombre + " " + apellido + "\" (Legajo: " + legajo + ")";
    }

}
