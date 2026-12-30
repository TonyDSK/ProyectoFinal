/** Pila enlazada (LIFO): permite deshacer atenciones. */
public class Pila<T> {
    private static class Nodo<T> { T dato; Nodo<T> sig; Nodo(T d, Nodo<T> s) { dato = d; sig = s; } }
    private Nodo<T> cima;

    public void apilar(T dato) { cima = new Nodo<>(dato, cima); }
    public T desapilar() {
        if (cima == null) throw new IllegalStateException("No hay nada que deshacer");
        T dato = cima.dato;
        cima = cima.sig;
        return dato;
    }
}
