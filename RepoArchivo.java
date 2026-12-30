import java.io.*;
import java.util.*;

/** Persistencia en un fichero mediante serialización. */
public class RepoArchivo implements Repositorio {
    private final File archivo;
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();
    private ArrayList<Consumo> consumos = new ArrayList<>();

    public RepoArchivo() { this(new File("comedor.dat")); }

    @SuppressWarnings("unchecked")
    public RepoArchivo(File archivo) {
        this.archivo = archivo;
        if (!archivo.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {
            estudiantes = (ArrayList<Estudiante>) in.readObject();
            consumos = (ArrayList<Consumo>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("No se pudo leer " + archivo, e);
        }
    }
    private void escribir() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))) {
            out.writeObject(estudiantes);
            out.writeObject(consumos);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo escribir " + archivo, e);
        }
    }
    public List<Estudiante> estudiantes() { return new ArrayList<>(estudiantes); }
    public List<Consumo> consumos() { return new ArrayList<>(consumos); }
    public void guardar(Estudiante e) { estudiantes.add(e); escribir(); }
    public void guardar(Consumo c) { consumos.add(c); escribir(); }
    public void eliminar(Consumo c) { consumos.remove(c); escribir(); }
}
