public class TestCuenta {
    public static void main(String[] args) {
        CuentaAhorros ca = new CuentaAhorros("001", 1000, "Ana", 3);
        ca.aplicarInteres();
        ca.mostrarInformacion();

        CuentaCorriente cc = new CuentaCorriente("002", 1000, "Luis", 500);
        cc.retirar(1200);
        cc.mostrarInformacion();

        try {
            cc.retirar(400);
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        Cuenta c = new Cuenta("003", 100, "Eva");
        try {
            c.retirar(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}