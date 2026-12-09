public interface Bluetooth {
    default void conectar() {
        System.out.println("Conectando por Bluetooth");
    }
}