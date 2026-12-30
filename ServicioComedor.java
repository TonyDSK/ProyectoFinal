import java.time.LocalDate;
import java.util.*;

/** Reglas del comedor: registro, cola de atención, raciones y reportes. */
public class ServicioComedor {
    private static final List<String> TURNOS_VALIDOS = Arrays.asList("DESAYUNO", "ALMUERZO", "CENA");

    private final Repositorio repositorio;
    private final Map<String, Estudiante> estudiantesPorCodigo = new HashMap<>();
    private final List<Consumo> historial;
    private final Cola<String> fila = new Cola<>();
    private final Pila<Consumo> atencionesRecientes = new Pila<>();

    public ServicioComedor(Repositorio repositorio) {
        this.repositorio = repositorio;
        for (Estudiante estudiante : repositorio.estudiantes()) {
            estudiantesPorCodigo.put(estudiante.codigo, estudiante);
        }
        historial = repositorio.consumos();
    }

    /** Devuelve el estudiante con ese código, o {@code null} si no está registrado. */
    public Estudiante buscar(String codigo) {
        return estudiantesPorCodigo.get(normalizarCodigo(codigo));
    }

    /** Registra un estudiante; el código no puede repetirse ni haber campos vacíos. */
    public void registrar(String codigo, String nombre, String carrera) {
        String codigoNormalizado = normalizarCodigo(codigo);
        if (estudiantesPorCodigo.containsKey(codigoNormalizado)) {
            throw new IllegalArgumentException("El código ya existe");
        }
        Estudiante estudiante = new Estudiante(
                codigoNormalizado, exigirTexto(nombre), exigirTexto(carrera));
        repositorio.guardar(estudiante);
        estudiantesPorCodigo.put(codigoNormalizado, estudiante);
    }

    /** Coloca a un estudiante registrado al final de la cola. */
    public void formar(String codigo) {
        Estudiante estudiante = buscar(codigo);
        if (estudiante == null) {
            throw new IllegalArgumentException("Estudiante no registrado");
        }
        if (fila.contiene(estudiante.codigo)) {
            throw new IllegalStateException("Ya está en la cola");
        }
        fila.encolar(estudiante.codigo);
    }

    /**
     * Atiende al primero de la cola. Solo se permite una ración por turno y día;
     * quien intenta repetir también sale de la cola.
     *
     * @return el estudiante atendido
     * @throws IllegalArgumentException si el turno no es válido
     * @throws IllegalStateException si la cola está vacía o ya recibió su ración
     */
    public Estudiante atender(String turno, LocalDate fecha) {
        String turnoNormalizado = validarTurno(turno);
        String codigo = fila.desencolar();
        validarRacionUnica(codigo, turnoNormalizado, fecha);
        registrarConsumo(new Consumo(codigo, turnoNormalizado, fecha.toString()));
        return estudiantesPorCodigo.get(codigo);
    }

    /** Anula la última atención hecha mientras el programa está abierto. */
    public Consumo deshacer() {
        Consumo ultimo = atencionesRecientes.desapilar();
        repositorio.eliminar(ultimo);
        historial.remove(ultimo);
        return ultimo;
    }

    /** Consumos de una fecha, ordenados por código. */
    public List<Consumo> reporte(LocalDate fecha) {
        List<Consumo> consumosDelDia = new ArrayList<>();
        for (Consumo consumo : historial) {
            if (consumo.fecha.equals(fecha.toString())) {
                consumosDelDia.add(consumo);
            }
        }
        consumosDelDia.sort(Comparator.comparing((Consumo consumo) -> consumo.codigo));
        return consumosDelDia;
    }

    public int enCola() {
        return fila.tamanio();
    }

    private static String exigirTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Campo obligatorio vacío");
        }
        return texto.trim();
    }

    private static String normalizarCodigo(String codigo) {
        return exigirTexto(codigo).toUpperCase();
    }

    private static String validarTurno(String turno) {
        String turnoNormalizado = exigirTexto(turno).toUpperCase();
        if (!TURNOS_VALIDOS.contains(turnoNormalizado)) {
            throw new IllegalArgumentException("Turno no válido");
        }
        return turnoNormalizado;
    }

    private void validarRacionUnica(String codigo, String turno, LocalDate fecha) {
        for (Consumo consumo : historial) {
            boolean yaAtendido = consumo.codigo.equals(codigo)
                    && consumo.turno.equals(turno)
                    && consumo.fecha.equals(fecha.toString());
            if (yaAtendido) {
                throw new IllegalStateException(codigo + " ya recibió su ración de " + turno);
            }
        }
    }

    private void registrarConsumo(Consumo consumo) {
        repositorio.guardar(consumo);
        historial.add(consumo);
        atencionesRecientes.apilar(consumo);
    }
}
