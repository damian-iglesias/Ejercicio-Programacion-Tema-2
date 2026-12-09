public class Electronico extends Producto {
    private int garantia;

    public Electronico(String nombre, double precio, int cantidad, int garantia) {
        super(nombre, precio, cantidad);
        if (garantia < 0) {
            throw new IllegalArgumentException("La garantía no puede ser negativa");
        }
        this.garantia = garantia;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Garantía: " + garantia + " meses");
    }
}