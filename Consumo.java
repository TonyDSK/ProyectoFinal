/** Ración entregada a un estudiante en un turno y una fecha (formato AAAA-MM-DD). */
public class Consumo implements java.io.Serializable {
    public String codigo, turno, fecha;
    public Consumo() { }
    public Consumo(String codigo, String turno, String fecha) {
        this.codigo = codigo; this.turno = turno; this.fecha = fecha;
    }
    public String toString() { return fecha + " | " + turno + " | " + codigo; }
}
