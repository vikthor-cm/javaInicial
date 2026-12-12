import javax.lang.model.SourceVersion;
import java.util.ArrayList;

public class Escuadron {
    private String nombre;
    private String comisaria;
    private ArrayList<Policia> policias;
    private ArrayList<Arma> armas;

    public Escuadron(String nombre, String comisaria) {
        this.nombre = nombre;
        this.comisaria = comisaria;
        this.policias = new ArrayList<>();
        this.armas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComisaria() {
        return comisaria;
    }

    public void setComisaria(String comisaria) {
        this.comisaria = comisaria;
    }

    public ArrayList<Policia> getPolicias() {
        return policias;
    }

//    public void setPolicias(ArrayList<Policia> policias) {
//        this.policias = policias;
//    }

    public ArrayList<Arma> getArmas() {
        return armas;
    }

//    public void setArmas(ArrayList<Arma> armas) {
//        this.armas = armas;
//    }


    public int cantidadIntegrantes() {
        return policias.size();
    }

    public void listarArmas() {
        System.out.println("Listado de armas del escuadron \"" + nombre + "\":");
        if (armas.isEmpty()) {
            System.out.println("No hay armas registradas en este escuadron.");
            return;
        }
        int contador = 1;
        for (Arma arma : armas) {
            System.out.printf("%02d. %s%n", contador, arma);
            contador++;
        }
    }

    public int cantidadArmasEnCondiciones() {
        int contador = 0;
        for (Arma arma : armas) {
            if (arma.estaEnCondiciones()) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * rechazamos el valor nulo, si ya existe en el escuadran lo que seria evitar un duplicado
     */

    public void agregarPolicia(Policia policia) {
        if (policia == null) {
            throw new IllegalArgumentException("Error: no se puede agregar un policia nulo.");
        }
        if (policias.contains(policia)) {
            throw new IllegalStateException("Error: el policia"+ policia.toString() + "ya existe en este escuadron.");
        }
        if (policia.getEscuadron() != null) {
            throw new IllegalStateException("Error: el policia " + policia.toString() + " ya esta asignado a otro escuadron.");
        }
        this.policias.add(policia);
        policia.setEscuadron(this);
        System.out.println("Se agrego al policia " + policia + " al escuadron \"" + this.getNombre() + "\".");
    }

    /**
     *
     * rechazamos el valor nulo, si ya esta asignada a este escuadron se rechaza para evitar un duplicado en el inventario.
     *
     */

    public void agregarArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("Error: no se puede agregar un arma \"nula\".");
        }
        if (armas.contains(arma)) {
            throw new IllegalStateException("Error: el arma "+ arma.getMarca()+" ya esta registrada en este escuadron.");
        }

        this.armas.add(arma);
        System.out.println("Se agrego al arma \"" + arma.getMarca() + "\" al inventario del escuadron \"" + this.getNombre() + "\".");
    }


}
