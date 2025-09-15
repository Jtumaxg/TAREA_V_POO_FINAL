public class CobroHelper {

    public static double calcularCosto(TipoAtencion atencion, double tarifaPorMinuto, boolean esEfectivo) {
        double base = atencion.getDuracionMinutos() * tarifaPorMinuto;

        if (esEfectivo) {
            base *= 0.95; // 5% de descuento
        }

        return base;
    }
}
