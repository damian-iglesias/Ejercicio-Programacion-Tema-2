public class Bicicleta {
    private String marca;
    private Rueda delantera;
    private Rueda trasera;

    public Bicicleta(String marca, Rueda delantera, Rueda trasera) {
        this.marca = marca;
        this.delantera = delantera;
        this.trasera = trasera;
    }

    public void mostrar() {
        System.out.println(marca + " - Ruedas: " + delantera.getDiametro() + " / " + trasera.getDiametro());
    }
}