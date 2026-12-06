public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo) {
        if (titular == null || titular.isBlank()) {
            System.out.println("El titular no puede ser nulo ni estar vacío.");
        } else {
            this.titular = titular;
        }

        if (saldo < 0) {
            System.out.println("El saldo inicial no puede ser negativo.");
        } else {
            this.saldo = saldo;
        }
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void ingresar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a ingresar debe ser mayor que 0.");
        } else {
            this.saldo += cantidad;
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > this.saldo) {
            System.out.println("Cantidad no válida o saldo insuficiente para retirar.");
        } else {
            this.saldo -= cantidad;
        }
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "titular='" + titular + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}