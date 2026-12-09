public class Bateria extends Instrumento {
    public Bateria(String nombre) {
        super(nombre);
    }

    @Override
    public void tocar() {
        System.out.println("Golpeando la batería " + nombre);
    }

    public void golpearPlatillo() {
        System.out.println("¡Crash!");
    }
}