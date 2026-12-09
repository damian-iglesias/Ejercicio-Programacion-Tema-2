public class Corredor implements Comparable<Corredor> {
    private String nombre;
    private double tiempoSegundos;

    public Corredor(String nombre, double tiempoSegundos) {
        this.nombre = nombre;
        this.tiempoSegundos = tiempoSegundos;
    }

    @Override
    public int compareTo(Corredor otro) {
        return Double.compare(this.tiempoSegundos, otro.tiempoSegundos);
    }

    @Override
    public String toString() {
        return nombre + " (" + tiempoSegundos + "s)";
    }
}