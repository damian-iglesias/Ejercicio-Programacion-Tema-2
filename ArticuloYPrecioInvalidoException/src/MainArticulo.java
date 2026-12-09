public class MainArticulo {
    public static void main(String[] args) {
        Articulo a = new Articulo("Teclado", 25.0);

        a.actualizarPrecio(30.0);
        System.out.println(a.getPrecio());

        a.actualizarPrecio(0);
        System.out.println(a.getPrecio());

        try {
            a.actualizarPrecio(-10);
        } catch (PrecioInvalidoException e) {
            System.out.println(e.getMessage());
        }
    }
}