public class TestCuentaBancaria {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Pepe", 2000);
        cuenta.ingresar(200);
        cuenta.ingresar(-50);
        cuenta.retirar(5000);
        cuenta.retirar(500);
        System.out.println("Saldo final: " + cuenta.getSaldo());
        System.out.println(cuenta);
    }
}