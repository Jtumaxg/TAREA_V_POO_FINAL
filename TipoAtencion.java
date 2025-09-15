public class TipoAtencion {
    private String nombre;
    private int duracionMinutos;
    private int prioridad;

    public TipoAtencion(String nombre, int duracionMinutos, int prioridad) {
        this.nombre = nombre;
        this.duracionMinutos = duracionMinutos;
        this.prioridad = prioridad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public int getPrioridad() {
        return prioridad;
    }

    @Override
    public String toString() {
        return nombre + " (" + duracionMinutos + " min, prioridad: " + prioridad + ")";
    }
}
