public class CuentaCorriente extends Cuenta {
    private double sobregiro;

    public CuentaCorriente(String numeroCuenta, double saldo, String titular, double sobregiro) {
        super(numeroCuenta, saldo, titular);
        this.sobregiro = sobregiro;
    }

    @Override
    public void retirar(double cantidad) {
        if (cantidad <= 0 || saldo - cantidad < -sobregiro) {
            throw new IllegalArgumentException("Supera el límite de sobregiro");
        }
        saldo -= cantidad;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Sobregiro: " + sobregiro);
    }
}