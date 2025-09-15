import java.time.LocalDateTime;

public class Cita {
    private Paciente paciente;
    private TipoAtencion tipoAtencion;
    private LocalDateTime fechaHora;
    private EstadoCita estado;
    private boolean esPagoEfectivo;
    private double tarifaPorMinuto;

    public Cita(Paciente paciente, TipoAtencion tipoAtencion, LocalDateTime fechaHora,
                double tarifaPorMinuto, boolean esPagoEfectivo) {
        this.paciente = paciente;
        this.tipoAtencion = tipoAtencion;
        this.fechaHora = fechaHora;
        this.estado = EstadoCita.PROGRAMADA;
        this.tarifaPorMinuto = tarifaPorMinuto;
        this.esPagoEfectivo = esPagoEfectivo;
    }

    public void confirmar() {
        estado = EstadoCita.CONFIRMADA;
    }

    public void finalizar() {
        estado = EstadoCita.FINALIZADA;
    }

    public void cancelar() {
        estado = EstadoCita.CANCELADA;
    }

    public double calcularCosto() {
        return CobroHelper.calcularCosto(tipoAtencion, tarifaPorMinuto, esPagoEfectivo);
    }

    public void mostrarResumen() {
        System.out.println("======= RESUMEN DE CITA =======");
        System.out.println(paciente);
        System.out.println("Tipo de Atención: " + tipoAtencion);
        System.out.println("Fecha y hora: " + fechaHora);
        System.out.println("Estado: " + estado);
        System.out.println("Pago en efectivo: " + (esPagoEfectivo ? "Sí (5% descuento)" : "No"));
        System.out.println("Costo total: Q" + calcularCosto());
        System.out.println("===============================");
    }
}
