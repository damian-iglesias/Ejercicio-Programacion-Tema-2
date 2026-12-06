public class TestAutomovil {
    public static void main(String[] args) {
        System.out.println("Año del primer automóvil: " + Automovil.ANIO_PRIMER_AUTOMOVIL);
        Automovil auto = new Automovil("Seat", "Leon", 2022);
        auto.mostrarInformacion();


        try {
            auto.setAnio(1850);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }


        System.out.println("Estado final: " + auto);
    }
}