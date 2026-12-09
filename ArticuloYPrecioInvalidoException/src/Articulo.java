public class Articulo {
    private String nombre;
    private double precio;

    public Articulo(String nombre, double precio) {
        this.nombre = nombre;
        actualizarPrecio(precio);
    }

    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio < 0) {
            throw new PrecioInvalidoException("El precio no puede ser negativo");
        }
        this.precio = nuevoPrecio;
    }

    public double getPrecio() {
        return precio;
    }
}