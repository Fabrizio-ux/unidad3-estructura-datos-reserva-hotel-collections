import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static GestorReservaHabitacion gestor = new GestorReservaHabitacion();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            try {
                switch (opcion) {
                    case 1:
                        registrarReserva();
                        break;
                    case 2:
                        verTodasLasReservas();
                        break;
                    case 3:
                        verReservasPendientes();
                        break;
                    case 4:
                        procesarSiguienteReserva();
                        break;
                    case 5:
                        verHistorialProcesadas();
                        break;
                    case 6:
                        buscarPorCodigoMap();
                        break;
                    case 7:
                        buscarPorHuespedStream();
                        break;
                    case 8:
                        filtrarReservasStream();
                        break;
                    case 9:
                        ordenarReservasStream();
                        break;
                    case 10:
                        verEstadisticasStreamYMap();
                        break;
                    case 11:
                        verAgrupamientosStreamYMap();
                        break;
                    case 12:
                        cancelarReservaPendiente();
                        break;
                    case 13:
                        deshacerUltimoProcesamiento();
                        break;
                    case 14:
                        verCantidadElementos();
                        break;
                    case 15:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion no valida. Intente nuevamente.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();

        } while (opcion != 15);
    }

    private static void mostrarMenu() {
        System.out.println("=================================================");
        System.out.println(" SISTEMA DE RESERVAS DE HOTEL - JAVA COLLECTIONS");
        System.out.println("=================================================");
        System.out.println("1. Registrar reserva");
        System.out.println("2. Ver todas las reservas registradas");
        System.out.println("3. Ver reservas pendientes");
        System.out.println("4. Procesar siguiente reserva");
        System.out.println("5. Ver historial de reservas procesadas");
        System.out.println("6. Buscar reserva por codigo usando Map");
        System.out.println("7. Buscar reserva por huesped usando Stream");
        System.out.println("8. Filtrar reservas usando Stream");
        System.out.println("9. Ordenar reservas usando Stream");
        System.out.println("10. Ver estadisticas usando Stream y Map");
        System.out.println("11. Ver agrupamientos usando Stream y Map");
        System.out.println("12. Cancelar reserva pendiente");
        System.out.println("13. Deshacer ultimo procesamiento");
        System.out.println("14. Ver cantidad de elementos");
        System.out.println("15. Salir");
        System.out.println("=================================================");
    }

    private static void registrarReserva() {
        System.out.println("--- Registrar nueva reserva ---");

        String codigoReserva = leerTexto("Codigo de reserva: ");
        String nombreHuesped = leerTexto("Nombre del huesped: ");
        String tipoHabitacion = leerTexto("Tipo de habitacion: ");
        int numeroNoches = leerEnteroPositivo("Numero de noches: ");
        double valorTotal = leerDoublePositivo("Valor total de la reserva: ");

        ReservaHabitacion reserva = new ReservaHabitacion(
                codigoReserva,
                nombreHuesped,
                tipoHabitacion,
                numeroNoches,
                "PENDIENTE",
                valorTotal
        );

        gestor.registrarReserva(reserva);

        System.out.println("Reserva registrada correctamente.");
        System.out.println("La reserva fue agregada a List, Queue y Map.");
    }

    private static void verTodasLasReservas() {
        System.out.println("--- Todas las reservas registradas en List ---");
        gestor.verTodasLasReservas();
    }

    private static void verReservasPendientes() {
        System.out.println("--- Reservas pendientes en Queue ---");
        gestor.verReservasPendientes();
    }

    private static void procesarSiguienteReserva() {
        System.out.println("--- Procesar siguiente reserva ---");

        ReservaHabitacion procesada = gestor.procesarSiguienteReserva();

        System.out.println("Reserva procesada correctamente:");
        System.out.println(procesada);
        System.out.println("La reserva salio de Queue y paso al Deque historial.");
    }

    private static void verHistorialProcesadas() {
        System.out.println("--- Historial de reservas procesadas en Deque ---");
        gestor.verHistorialProcesadas();
    }

    private static void buscarPorCodigoMap() {
        System.out.println("--- Buscar reserva por codigo usando Map ---");

        String codigo = leerTexto("Ingrese el codigo de reserva: ");

        ReservaHabitacion encontrada = gestor.buscarPorCodigoMap(codigo);

        System.out.println("Reserva encontrada rapidamente en Map:");
        System.out.println(encontrada);
    }

    private static void buscarPorHuespedStream() {
        System.out.println("--- Buscar reserva por huesped usando Stream ---");

        String nombre = leerTexto("Ingrese el nombre del huesped: ");

        Optional<ReservaHabitacion> resultado = gestor.buscarPorHuespedStream(nombre);

        if (resultado.isPresent()) {
            System.out.println("Reserva encontrada usando Stream y findFirst():");
            System.out.println(resultado.get());
        } else {
            System.out.println("No se encontro una reserva con ese huesped.");
        }
    }

    private static void filtrarReservasStream() {
        System.out.println("--- Filtrar reservas usando Stream ---");
        System.out.println("1. Filtrar por estado");
        System.out.println("2. Filtrar por tipo de habitacion");

        int opcion = leerEntero("Seleccione una opcion de filtro: ");

        if (opcion == 1) {
            String estado = leerTexto("Ingrese estado a filtrar (PENDIENTE, PROCESADO, CANCELADO): ");
            List<ReservaHabitacion> filtradas = gestor.filtrarPorEstadoStream(estado);
            imprimirListaReservas(filtradas);
        } else if (opcion == 2) {
            String tipo = leerTexto("Ingrese tipo de habitacion: ");
            List<ReservaHabitacion> filtradas = gestor.filtrarPorTipoHabitacionStream(tipo);
            imprimirListaReservas(filtradas);
        } else {
            System.out.println("Opcion de filtro no valida.");
        }
    }

    private static void ordenarReservasStream() {
        System.out.println("--- Ordenar reservas usando Stream ---");
        System.out.println("1. Ordenar por nombre del huesped");
        System.out.println("2. Ordenar por valor total descendente");

        int opcion = leerEntero("Seleccione una opcion de ordenamiento: ");

        if (opcion == 1) {
            List<ReservaHabitacion> ordenadas = gestor.ordenarPorNombreHuespedStream();
            System.out.println("Reservas ordenadas por nombre del huesped:");
            imprimirListaReservas(ordenadas);
        } else if (opcion == 2) {
            List<ReservaHabitacion> ordenadas = gestor.ordenarPorValorTotalDescendenteStream();
            System.out.println("Reservas ordenadas por valor total descendente:");
            imprimirListaReservas(ordenadas);
        } else {
            System.out.println("Opcion de ordenamiento no valida.");
        }
    }

    private static void verEstadisticasStreamYMap() {
        System.out.println("--- Estadisticas usando Stream y Map ---");

        System.out.println("Cantidad por estado:");
        imprimirMapaConteo(gestor.estadisticasPorEstadoStream());

        System.out.println("Cantidad por tipo de habitacion:");
        imprimirMapaConteo(gestor.estadisticasPorTipoHabitacionStream());

        System.out.println("Nombres de huespedes obtenidos con map():");
        gestor.obtenerNombresHuespedesStream().forEach(System.out::println);

        System.out.println("Existe al menos una reserva pendiente segun anyMatch(): "
                + gestor.existeReservaPendienteStream());

        System.out.println("Todas las reservas tienen codigo segun allMatch(): "
                + gestor.todasTienenCodigoStream());

        System.out.println("No hay reservas canceladas segun noneMatch(): "
                + gestor.noHayReservasCanceladasStream());

        System.out.println("Tamanio del indice reconstruido con Collectors.toMap(): "
                + gestor.reconstruirIndiceConStream().size());
    }

    private static void verAgrupamientosStreamYMap() {
        System.out.println("--- Agrupamientos usando Stream y Map ---");
        System.out.println("1. Agrupar por tipo de habitacion");
        System.out.println("2. Agrupar por estado");

        int opcion = leerEntero("Seleccione una opcion de agrupamiento: ");

        if (opcion == 1) {
            Map<String, List<ReservaHabitacion>> agrupadas = gestor.agruparPorTipoHabitacionStream();
            imprimirAgrupamiento(agrupadas);
        } else if (opcion == 2) {
            Map<String, List<ReservaHabitacion>> agrupadas = gestor.agruparPorEstadoStream();
            imprimirAgrupamiento(agrupadas);
        } else {
            System.out.println("Opcion de agrupamiento no valida.");
        }
    }

    private static void cancelarReservaPendiente() {
        System.out.println("--- Cancelar reserva pendiente ---");

        String codigo = leerTexto("Ingrese el codigo de reserva a cancelar: ");

        ReservaHabitacion cancelada = gestor.cancelarReservaPendiente(codigo);

        System.out.println("Reserva cancelada correctamente:");
        System.out.println(cancelada);
        System.out.println("La reserva permanece en List y Map, pero sale de Queue.");
    }

    private static void deshacerUltimoProcesamiento() {
        System.out.println("--- Deshacer ultimo procesamiento ---");

        ReservaHabitacion devuelta = gestor.deshacerUltimoProcesamiento();

        System.out.println("Se deshizo el ultimo procesamiento.");
        System.out.println("La reserva regreso a la Queue de pendientes:");
        System.out.println(devuelta);
    }

    private static void verCantidadElementos() {
        System.out.println("--- Cantidad de elementos ---");
        gestor.mostrarCantidadElementos();
    }

    private static void imprimirListaReservas(List<ReservaHabitacion> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay reservas para mostrar.");
            return;
        }

        lista.forEach(System.out::println);
    }

    private static void imprimirMapaConteo(Map<String, Long> mapa) {
        if (mapa.isEmpty()) {
            System.out.println("No hay datos para mostrar.");
            return;
        }

        mapa.forEach((clave, valor) ->
                System.out.println(clave + ": " + valor)
        );
    }

    private static void imprimirAgrupamiento(Map<String, List<ReservaHabitacion>> mapa) {
        if (mapa.isEmpty()) {
            System.out.println("No hay datos agrupados para mostrar.");
            return;
        }

        mapa.forEach((clave, lista) -> {
            System.out.println("Grupo: " + clave);
            lista.forEach(System.out::println);
            System.out.println();
        });
    }

    private static String leerTexto(String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("El campo no puede estar vacio.");
            }

        } while (texto.isEmpty());

        return texto;
    }

    private static int leerEntero(String mensaje) {
        int numero = -1;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                numero = Integer.parseInt(scanner.nextLine().trim());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero valido.");
            }
        }

        return numero;
    }

    private static int leerEnteroPositivo(String mensaje) {
        int numero;

        do {
            numero = leerEntero(mensaje);

            if (numero <= 0) {
                System.out.println("El numero debe ser mayor que cero.");
            }

        } while (numero <= 0);

        return numero;
    }

    private static double leerDoublePositivo(String mensaje) {
        double numero = -1;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                numero = Double.parseDouble(scanner.nextLine().trim());

                if (numero <= 0) {
                    System.out.println("El valor debe ser mayor que cero.");
                } else {
                    valido = true;
                }

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un valor numerico valido.");
            }
        }

        return numero;
    }
}