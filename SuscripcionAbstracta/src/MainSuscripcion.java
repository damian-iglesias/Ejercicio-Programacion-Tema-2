public class MainSuscripcion {
    public static void main(String[] args) {
        Suscripcion[] suscripciones = {
                new SuscripcionFija("Ana", 19.99),
                new SuscripcionPorUso("Luis", 10, 1.5)
        };

        double total = 0;
        for (Suscripcion s : suscripciones) {
            s.mostrarUsuario();
            double cuota = s.calcularCuotaMensual();
            System.out.println("Cuota: " + cuota);
            total += cuota;
        }
        System.out.println("Total: " + total);
    }
}