import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.stream.Collectors;

public class GestorReservaHabitacion {

    private List<ReservaHabitacion> reservas;
    private Queue<ReservaHabitacion> pendientes;
    private Deque<ReservaHabitacion> historial;
    private Map<String, ReservaHabitacion> indicePorCodigo;

    public GestorReservaHabitacion() {
        reservas = new ArrayList<>();
        pendientes = new LinkedList<>();
        historial = new ArrayDeque<>();
        indicePorCodigo = new HashMap<>();
    }

    public void registrarReserva(ReservaHabitacion reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("La reserva no puede ser nula.");
        }

        if (reserva.getCodigoReserva() == null || reserva.getCodigoReserva().isBlank()) {
            throw new IllegalArgumentException("El codigo de reserva no puede estar vacio.");
        }

        if (indicePorCodigo.containsKey(reserva.getCodigoReserva().toLowerCase())) {
            throw new IllegalArgumentException("Ya existe una reserva con ese codigo.");
        }

        reserva.setEstado("PENDIENTE");

        reservas.add(reserva);
        pendientes.offer(reserva);
        indicePorCodigo.put(reserva.getCodigoReserva().toLowerCase(), reserva);
    }

    public void verTodasLasReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }

        reservas.forEach(System.out::println);
    }

    public void verReservasPendientes() {
        if (pendientes.isEmpty()) {
            System.out.println("No hay reservas pendientes.");
            return;
        }

        System.out.println("Cantidad de reservas pendientes: " + pendientes.size());
        System.out.println("Siguiente reserva pendiente: " + pendientes.peek());
        System.out.println("Listado de reservas pendientes:");

        pendientes.forEach(System.out::println);
    }

    public ReservaHabitacion procesarSiguienteReserva() {
        ReservaHabitacion procesada = pendientes.poll();

        if (procesada == null) {
            throw new IllegalStateException("No hay reservas pendientes para procesar.");
        }

        procesada.setEstado("PROCESADO");
        historial.push(procesada);

        return procesada;
    }

    public void verHistorialProcesadas() {
        if (historial.isEmpty()) {
            System.out.println("No hay reservas procesadas en el historial.");
            return;
        }

        System.out.println("Cantidad de reservas procesadas: " + historial.size());
        System.out.println("Ultima reserva procesada: " + historial.peek());
        System.out.println("Historial de reservas procesadas:");

        historial.forEach(System.out::println);
    }

    public ReservaHabitacion buscarPorCodigoMap(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio.");
        }

        if (!indicePorCodigo.containsKey(codigo.toLowerCase())) {
            throw new IllegalArgumentException("No existe una reserva con ese codigo.");
        }

        return indicePorCodigo.get(codigo.toLowerCase());
    }

    public Optional<ReservaHabitacion> buscarPorHuespedStream(String nombreHuesped) {
        if (nombreHuesped == null || nombreHuesped.isBlank()) {
            throw new IllegalArgumentException("El nombre del huesped no puede estar vacio.");
        }

        return reservas.stream()
                .filter(r -> r.getNombreHuesped().equalsIgnoreCase(nombreHuesped))
                .findFirst();
    }

    public List<ReservaHabitacion> filtrarPorEstadoStream(String estado) {
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacio.");
        }

        return reservas.stream()
                .filter(r -> r.getEstado().equalsIgnoreCase(estado))
                .toList();
    }

    public List<ReservaHabitacion> filtrarPorTipoHabitacionStream(String tipoHabitacion) {
        if (tipoHabitacion == null || tipoHabitacion.isBlank()) {
            throw new IllegalArgumentException("El tipo de habitacion no puede estar vacio.");
        }

        return reservas.stream()
                .filter(r -> r.getTipoHabitacion().equalsIgnoreCase(tipoHabitacion))
                .toList();
    }

    public List<ReservaHabitacion> ordenarPorNombreHuespedStream() {
        return reservas.stream()
                .sorted(Comparator.comparing(ReservaHabitacion::getNombreHuesped))
                .toList();
    }

    public List<ReservaHabitacion> ordenarPorValorTotalDescendenteStream() {
        return reservas.stream()
                .sorted(Comparator.comparingDouble(ReservaHabitacion::getValorTotal).reversed())
                .toList();
    }

    public Map<String, Long> estadisticasPorEstadoStream() {
        return reservas.stream()
                .collect(Collectors.groupingBy(
                        ReservaHabitacion::getEstado,
                        Collectors.counting()
                ));
    }

    public Map<String, Long> estadisticasPorTipoHabitacionStream() {
        return reservas.stream()
                .collect(Collectors.groupingBy(
                        ReservaHabitacion::getTipoHabitacion,
                        Collectors.counting()
                ));
    }

    public Map<String, List<ReservaHabitacion>> agruparPorTipoHabitacionStream() {
        return reservas.stream()
                .collect(Collectors.groupingBy(ReservaHabitacion::getTipoHabitacion));
    }

    public Map<String, List<ReservaHabitacion>> agruparPorEstadoStream() {
        return reservas.stream()
                .collect(Collectors.groupingBy(ReservaHabitacion::getEstado));
    }

    public List<String> obtenerNombresHuespedesStream() {
        return reservas.stream()
                .map(ReservaHabitacion::getNombreHuesped)
                .toList();
    }

    public long contarReservasPorEstadoStream(String estado) {
        return reservas.stream()
                .filter(r -> r.getEstado().equalsIgnoreCase(estado))
                .count();
    }

    public boolean existeReservaPendienteStream() {
        return reservas.stream()
                .anyMatch(r -> r.getEstado().equalsIgnoreCase("PENDIENTE"));
    }

    public boolean todasTienenCodigoStream() {
        return reservas.stream()
                .allMatch(r -> r.getCodigoReserva() != null && !r.getCodigoReserva().isBlank());
    }

    public boolean noHayReservasCanceladasStream() {
        return reservas.stream()
                .noneMatch(r -> r.getEstado().equalsIgnoreCase("CANCELADO"));
    }

    public Map<String, ReservaHabitacion> reconstruirIndiceConStream() {
        return reservas.stream()
                .collect(Collectors.toMap(
                        r -> r.getCodigoReserva().toLowerCase(),
                        r -> r,
                        (existente, repetido) -> existente
                ));
    }

    public ReservaHabitacion cancelarReservaPendiente(String codigo) {
        ReservaHabitacion reserva = buscarPorCodigoMap(codigo);

        if (!reserva.getEstado().equalsIgnoreCase("PENDIENTE")) {
            throw new IllegalStateException("Solo se pueden cancelar reservas pendientes.");
        }

        reserva.setEstado("CANCELADO");

        pendientes.removeIf(r -> r.getCodigoReserva().equalsIgnoreCase(codigo));

        return reserva;
    }

    public ReservaHabitacion deshacerUltimoProcesamiento() {
        if (historial.isEmpty()) {
            throw new IllegalStateException("No hay reservas procesadas para deshacer.");
        }

        ReservaHabitacion ultima = historial.pop();
        ultima.setEstado("PENDIENTE");
        pendientes.offer(ultima);

        return ultima;
    }

    public void mostrarCantidadElementos() {
        System.out.println("Total de reservas registradas en List: " + reservas.size());
        System.out.println("Reservas pendientes en Queue: " + pendientes.size());
        System.out.println("Reservas procesadas en Deque historial: " + historial.size());
        System.out.println("Reservas registradas en Map: " + indicePorCodigo.size());

        System.out.println("Pendientes segun Stream: " + contarReservasPorEstadoStream("PENDIENTE"));
        System.out.println("Procesadas segun Stream: " + contarReservasPorEstadoStream("PROCESADO"));
        System.out.println("Canceladas segun Stream: " + contarReservasPorEstadoStream("CANCELADO"));
    }

    public boolean estaVacio() {
        return reservas.isEmpty();
    }
}