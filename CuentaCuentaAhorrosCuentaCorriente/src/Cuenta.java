public class Cuenta {
    protected String numeroCuenta;
    protected double saldo;
    protected String titular;

    public Cuenta(String numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void ingresar(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad no válida");
        }
        saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            throw new IllegalArgumentException("No se puede retirar esa cantidad");
        }
        saldo -= cantidad;
    }

    public void mostrarInformacion() {
        System.out.println(numeroCuenta + " - " + titular + " - Saldo: " + saldo);
    }
}