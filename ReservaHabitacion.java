import java.util.Objects;

public class ReservaHabitacion {

    private String codigoReserva;
    private String nombreHuesped;
    private String tipoHabitacion;
    private int numeroNoches;
    private String estado;
    private double valorTotal;

    public ReservaHabitacion(String codigoReserva, String nombreHuesped, String tipoHabitacion,
                             int numeroNoches, String estado, double valorTotal) {
        this.codigoReserva = codigoReserva;
        this.nombreHuesped = nombreHuesped;
        this.tipoHabitacion = tipoHabitacion;
        this.numeroNoches = numeroNoches;
        this.estado = estado;
        this.valorTotal = valorTotal;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public String getNombreHuesped() {
        return nombreHuesped;
    }

    public void setNombreHuesped(String nombreHuesped) {
        this.nombreHuesped = nombreHuesped;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public int getNumeroNoches() {
        return numeroNoches;
    }

    public void setNumeroNoches(int numeroNoches) {
        this.numeroNoches = numeroNoches;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {
        return "ReservaHabitacion{" +
                "codigoReserva='" + codigoReserva + '\'' +
                ", nombreHuesped='" + nombreHuesped + '\'' +
                ", tipoHabitacion='" + tipoHabitacion + '\'' +
                ", numeroNoches=" + numeroNoches +
                ", estado='" + estado + '\'' +
                ", valorTotal=" + valorTotal +
                '}';
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (objeto == null || getClass() != objeto.getClass()) {
            return false;
        }

        ReservaHabitacion reserva = (ReservaHabitacion) objeto;
        return codigoReserva.equalsIgnoreCase(reserva.codigoReserva);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoReserva.toLowerCase());
    }
}