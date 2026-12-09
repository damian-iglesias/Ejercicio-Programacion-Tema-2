public interface Wifi {
    default void conectar() {
        System.out.println("Conectando por WiFi");
    }
}