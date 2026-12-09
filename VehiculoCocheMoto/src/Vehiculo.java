public class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public void mostrarInformacion() {
        System.out.println(marca + " " + modelo + " (" + anio + ")");
    }

    public final String descripcionCorta() {
        return marca + " " + modelo;
    }
}