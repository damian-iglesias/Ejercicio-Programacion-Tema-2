public class Rueda {
    private double diametro;

    public Rueda(double diametro) {
        if (diametro <= 0) {
            throw new IllegalArgumentException("El diámetro debe ser mayor que 0");
        }
        this.diametro = diametro;
    }

    public double getDiametro() {
        return diametro;
    }
}