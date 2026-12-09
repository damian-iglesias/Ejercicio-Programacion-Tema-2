public class TestReferencias {
    public static void modificar(Caja c) {
        c.setContenido("modificada");
    }

    public static void reasignar(Caja c) {
        c = new Caja("nueva");
    }

    public static void incrementar(int n) {
        n = n + 10;
    }

    public static void main(String[] args) {
        Caja caja = new Caja("inicial");
        int numero = 5;

        modificar(caja);
        System.out.println(caja.getContenido());

        reasignar(caja);
        System.out.println(caja.getContenido());

        incrementar(numero);
        System.out.println(numero);

        Caja a = new Caja("libros");
        Caja b = a;
        b.setContenido("revistas");
        System.out.println(a.getContenido());

        Caja c = null;
        try {
            System.out.println(c.getContenido());
        } catch (NullPointerException e) {
            System.out.println("Error: la caja es null");
        }
    }
}