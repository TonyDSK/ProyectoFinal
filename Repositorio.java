import java.util.List;

/** Contrato de persistencia de estudiantes y consumos. */
public interface Repositorio {
    List<Estudiante> estudiantes();
    List<Consumo> consumos();
    void guardar(Estudiante e);
    void guardar(Consumo c);
    void eliminar(Consumo c);
    default void cerrar() { }
}
