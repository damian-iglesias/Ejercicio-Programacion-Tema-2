public class Avion implements Volador {
    @Override
    public void volar() {
        System.out.println("El avión vuela con sus motores");
    }

    @Override
    public void aterrizar() {
        System.out.println("El avión aterriza en la pista");
    }
}