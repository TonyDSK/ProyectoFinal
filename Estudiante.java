/** Datos de un estudiante registrado en el comedor. */
public class Estudiante implements java.io.Serializable {
    public String codigo, nombre, carrera;
    public Estudiante() { }
    public Estudiante(String codigo, String nombre, String carrera) {
        this.codigo = codigo; this.nombre = nombre; this.carrera = carrera;
    }
    public String toString() { return codigo + " | " + nombre + " | " + carrera; }
}
