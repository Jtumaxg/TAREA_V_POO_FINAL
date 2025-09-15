import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // ==== Pacientes ====
        Paciente paciente1 = new Paciente("María López", "1708501234567", 29, "4411-2299");
        Paciente paciente2 = new Paciente("Carlos Méndez", "1708512345678", 42, "5511-8899");
        Paciente paciente3 = new Paciente("Ana González", "1708599988776", 35, "3322-7744");

        // ==== Tipos de atención ====
        TipoAtencion consulta = new TipoAtencion("Consulta General", 30, 3);
        TipoAtencion emergencia = new TipoAtencion("Emergencia", 60, 1);
        TipoAtencion procedimiento = new TipoAtencion("Procedimiento Médico", 90, 2);

        // ==== Fechas de cita ====
        LocalDateTime fecha1 = LocalDateTime.of(2025, 9, 15, 10, 30);
        LocalDateTime fecha2 = LocalDateTime.of(2025, 9, 15, 11, 30);
        LocalDateTime fecha3 = LocalDateTime.of(2025, 9, 15, 13, 0);

        // ==== Crear citas ====
        Cita cita1 = new Cita(paciente1, consulta, fecha1, 2.0, true);  // Efectivo (5% descuento)
        Cita cita2 = new Cita(paciente2, emergencia, fecha2, 2.5, true); // Efectivo (5% descuento)
        Cita cita3 = new Cita(paciente3, procedimiento, fecha3, 3.0, false); // NO efectivo (sin descuento)

        // ==== Flujo de estado ====
        cita1.confirmar(); cita1.finalizar();
        cita2.confirmar(); cita2.finalizar();
        cita3.confirmar(); cita3.finalizar();

        // ==== Mostrar resúmenes ====
        cita1.mostrarResumen();
        cita2.mostrarResumen();
        cita3.mostrarResumen();
    }
}
