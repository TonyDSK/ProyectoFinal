import java.io.File;
import java.time.LocalDate;

public class ComedorTest {
    static int ok = 0, mal = 0;
    static void probar(String nombre, boolean condicion) {
        if (condicion) ok++; else mal++;
        System.out.println((condicion ? "[OK]    " : "[FALLO] ") + nombre);
    }
    static boolean falla(Runnable r) {
        try { r.run(); return false; }
        catch (IllegalArgumentException | IllegalStateException e) { return true; }
    }
    public static void main(String[] args) throws Exception {
        File f = File.createTempFile("comedor", ".dat"); f.delete();
        ServicioComedor s = new ServicioComedor(new RepoArchivo(f));
        LocalDate hoy = LocalDate.of(2026, 12, 1);

        Cola<String> c = new Cola<>(); c.encolar("a"); c.encolar("b");
        probar("Cola respeta FIFO", c.desencolar().equals("a") && c.tamanio() == 1);
        Pila<String> p = new Pila<>(); p.apilar("a"); p.apilar("b");
        probar("Pila respeta LIFO", p.desapilar().equals("b"));

        s.registrar("U1", "Ana", "Sistemas");
        probar("Busca estudiante", s.buscar("u1").nombre.equals("Ana"));
        probar("Rechaza código duplicado", falla(() -> s.registrar("U1", "Luis", "Civil")));
        probar("Rechaza campos vacíos", falla(() -> s.registrar(" ", "Luis", "Civil")));
        probar("No encola a un desconocido", falla(() -> s.formar("X9")));

        s.formar("U1");
        probar("No permite repetir en la cola", falla(() -> s.formar("U1")));
        s.atender("ALMUERZO", hoy);
        probar("Registra la atención", s.reporte(hoy).size() == 1);
        s.formar("U1");
        probar("Una ración por turno y día", falla(() -> s.atender("ALMUERZO", hoy)));
        probar("El rechazado sale de la cola", s.enCola() == 0);
        probar("Cola vacía da error", falla(() -> s.atender("CENA", hoy)));

        ServicioComedor otro = new ServicioComedor(new RepoArchivo(f));
        probar("Los datos persisten", otro.reporte(hoy).size() == 1 && otro.buscar("U1") != null);
        s.deshacer();
        probar("Deshacer anula la última atención", s.reporte(hoy).isEmpty()
            && new ServicioComedor(new RepoArchivo(f)).reporte(hoy).isEmpty());

        f.delete();
        System.out.println("\nCorrectas: " + ok + "  Fallidas: " + mal);
        if (mal > 0) System.exit(1);
    }
}
