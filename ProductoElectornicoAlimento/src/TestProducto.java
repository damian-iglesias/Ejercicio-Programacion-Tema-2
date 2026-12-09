import java.time.LocalDate;

public class TestProducto {
    public static void main(String[] args) {
        Electronico e = new Electronico("Portátil", 800, 2, 24);
        Alimento a = new Alimento("Leche", 1.2, 10, LocalDate.of(2026, 12, 31));

        e.mostrarInformacion();
        a.mostrarInformacion();

        try {
            new Producto("Error", -5, 1);
        } catch (IllegalArgumentException ex) {
            System.out.println("Rechazado: " + ex.getMessage());
        }
    }
}