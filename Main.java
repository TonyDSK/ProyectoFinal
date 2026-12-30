import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/** Menú de consola del comedor universitario. */
public class Main {
    private static final String OPCION_SALIR = "0";
    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        Repositorio repositorio = crearRepositorio(args);
        ServicioComedor servicio = new ServicioComedor(repositorio);
        String opcion = "";
        while (!opcion.equals(OPCION_SALIR)) {
            mostrarMenu(servicio.enCola());
            opcion = pedir("Opción");
            try {
                ejecutar(opcion, servicio);
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Aviso: " + error.getMessage());
            }
        }
        repositorio.cerrar();
    }

    /** Usa NeoDatis si se pasa el argumento "neodatis"; si no, un fichero. */
    private static Repositorio crearRepositorio(String[] args) throws Exception {
        boolean usarNeodatis = args.length > 0 && args[0].equals("neodatis");
        if (usarNeodatis) {
            // Se carga por nombre para compilar el modo fichero sin la librería NeoDatis.
            return (Repositorio) Class.forName("RepoNeodatis").getDeclaredConstructor().newInstance();
        }
        return new RepoArchivo();
    }

    private static void mostrarMenu(int enCola) {
        System.out.println("\n=== COMEDOR UNIVERSITARIO (en cola: " + enCola + ") ===\n"
                + "1. Registrar estudiante\n2. Buscar\n3. Formar en la cola\n4. Atender\n"
                + "5. Deshacer atención\n6. Reporte de hoy\n0. Salir");
    }

    private static void ejecutar(String opcion, ServicioComedor servicio) {
        switch (opcion) {
            case "1":
                registrar(servicio);
                break;
            case "2":
                buscar(servicio);
                break;
            case "3":
                servicio.formar(pedir("Código"));
                System.out.println("En la cola");
                break;
            case "4":
                String turno = pedir("Turno (DESAYUNO/ALMUERZO/CENA)");
                System.out.println("Atendido: " + servicio.atender(turno, LocalDate.now()));
                break;
            case "5":
                System.out.println("Anulado: " + servicio.deshacer());
                break;
            case "6":
                mostrarReporte(servicio);
                break;
            case OPCION_SALIR:
                break;
            default:
                System.out.println("Opción no válida");
        }
    }

    private static void registrar(ServicioComedor servicio) {
        String codigo = pedir("Código");
        String nombre = pedir("Nombre");
        String carrera = pedir("Carrera");
        servicio.registrar(codigo, nombre, carrera);
        System.out.println("Registrado");
    }

    private static void buscar(ServicioComedor servicio) {
        Estudiante estudiante = servicio.buscar(pedir("Código"));
        System.out.println(estudiante == null ? "No encontrado" : estudiante);
    }

    private static void mostrarReporte(ServicioComedor servicio) {
        List<Consumo> consumos = servicio.reporte(LocalDate.now());
        consumos.forEach(System.out::println);
        System.out.println("Total de raciones atendidas: " + consumos.size());
    }

    private static String pedir(String texto) {
        System.out.print(texto + ": ");
        return entrada.nextLine();
    }
}
