/** Cola enlazada (FIFO): la fila del comedor. */
public class Cola<T> {
    private static class Nodo<T> { T dato; Nodo<T> sig; Nodo(T d) { dato = d; } }
    private Nodo<T> frente, fin;
    private int tamanio;

    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fin == null) frente = nuevo; else fin.sig = nuevo;
        fin = nuevo;
        tamanio++;
    }
    public T desencolar() {
        if (frente == null) throw new IllegalStateException("La cola está vacía");
        T dato = frente.dato;
        frente = frente.sig;
        if (frente == null) fin = null;
        tamanio--;
        return dato;
    }
    public boolean contiene(T dato) {
        for (Nodo<T> actual = frente; actual != null; actual = actual.sig) {
            if (actual.dato.equals(dato)) return true;
        }
        return false;
    }
    public int tamanio() { return tamanio; }
}
