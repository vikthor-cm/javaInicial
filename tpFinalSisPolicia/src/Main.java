//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("-".repeat(74));
        System.out.println("-".repeat(18) + "Victor Campos - JAVA INICIAL: TP FINAL"+"-".repeat(18));
        System.out.println("-".repeat(74));
        System.out.println("-".repeat(11) + "Sistema de gestión de personal y armamento policial" + "-".repeat(12));
        System.out.println("-".repeat(74));

        Escuadron escuadron = new Escuadron("Halcon", "Comisaria 7ma - Huergo");

        Policia policia1 = new Policia("Pedro", "Perez", 2020);
        Policia policia2 = new Policia("Maria", "Casa", 2021);
        Policia policia3 = new Policia("Juan", "Puertas", 2022);
        Policia policia4 = new Policia("Carlos", "Hierro", 2023);

        ArmaCorta armaCorta1 = new ArmaCorta("Bersa", 9.0, 17, 50, EstadoArma.EN_USO, false);
        ArmaCorta armaCorta2 = new ArmaCorta("Glock", 5.6, 10, 220, EstadoArma.EN_USO, true);

        ArmaLarga armaLarga3 = new ArmaLarga("Remington", 18, 8, 100, EstadoArma.EN_USO, true, "Control de disturbios", 4);
        ArmaLarga armaLarga4 = new ArmaLarga("FN", 9.0, 20, 600, EstadoArma.EN_MANTENIMIENTO, true, "Operaciones de largo alcance", 5);

        policia1.asignarArma(armaCorta1);
        policia2.asignarArma(armaCorta2);
        policia3.asignarArma(armaLarga4);
        System.out.println();

        escuadron.agregarPolicia(policia1);
        escuadron.agregarPolicia(policia2);
        escuadron.agregarPolicia(policia3);
        escuadron.agregarPolicia(policia4);
        System.out.println();

        escuadron.agregarArma(armaCorta1);
        escuadron.agregarArma(armaCorta2);
        escuadron.agregarArma(armaLarga3);
        escuadron.agregarArma(armaLarga4);
        System.out.println();

        System.out.println("-".repeat(74));
        System.out.println("-".repeat(33) + "REPORTE" + "-".repeat(34));
        System.out.println("-".repeat(74));
        System.out.println("Escuadron \"" + escuadron.getNombre() + "\" (" + escuadron.getComisaria() + ").");

        System.out.println("Cantidad de integrantes del escuadron: " + escuadron.cantidadIntegrantes()+".");
//        System.out.println("Listado de armas del escuadron:");
        escuadron.listarArmas();
        System.out.println();

        System.out.println("Cantidad de armas en condiciones de ser usadas: " + escuadron.cantidadArmasEnCondiciones()+".");
        System.out.println();

        System.out.println("¿Puede disparar el arma corta mas de 200 metros?");
        System.out.println("[Arma corta] \"" + armaCorta1.getMarca() + "\": " + (armaCorta1.puedeDispararAMasDE200m() ? "Si" : "No"));
        System.out.println("[Arma corta] \"" + armaCorta2.getMarca() + "\": " + (armaCorta2.puedeDispararAMasDE200m() ? "Si" : "No"));
        System.out.println();

        System.out.println("Comparacion de armas largas:");
        armaLarga3.compararCon(armaLarga4);
        System.out.println();

        System.out.println("-".repeat(74));
        System.out.println("-".repeat(33) + "ERRORES" + "-".repeat(34));
        System.out.println("-".repeat(74));

        try {
            ArmaLarga armaLarga5 = new ArmaLarga("Barret", 12, 10, 1500, EstadoArma.NUEVA, true, "De prueba", 7);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        }
        System.out.println();

        try {
            policia4.asignarArma(armaCorta2);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}