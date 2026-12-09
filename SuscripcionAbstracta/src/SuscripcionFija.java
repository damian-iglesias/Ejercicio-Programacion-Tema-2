public class SuscripcionFija extends Suscripcion {
    private double cuotaMensual;

    public SuscripcionFija(String nombreUsuario, double cuotaMensual) {
        super(nombreUsuario);
        if (cuotaMensual < 0) {
            throw new IllegalArgumentException("La cuota no puede ser negativa");
        }
        this.cuotaMensual = cuotaMensual;
    }

    @Override
    public double calcularCuotaMensual() {
        return cuotaMensual;
    }
}