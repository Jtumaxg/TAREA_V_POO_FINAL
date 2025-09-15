public class Paciente {
    private String nombre;
    private String identificacion;
    private int edad;
    private String telefono;

    public Paciente(String nombre, String identificacion, int edad, String telefono) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.edad = edad;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public int getEdad() {
        return edad;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return "Paciente: " + nombre + " | DPI: " + identificacion + " | Edad: " + edad;
    }
}
