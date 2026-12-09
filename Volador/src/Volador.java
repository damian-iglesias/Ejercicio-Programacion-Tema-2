public interface Volador {
    int ALTURA_MAXIMA_METROS = 12000;

    void volar();

    default void aterrizar() {
        System.out.println("Aterrizando...");
    }

    default void despegar() {
        anunciar("Despegando...");
    }

    private void anunciar(String mensaje) {
        System.out.println("[AVISO] " + mensaje);
    }

    static String descripcion() {
        return "Un Volador es capaz de despegar, volar y aterrizar.";
    }
}