public class MainConfiguracion {
    public static void main(String[] args) {
        String[] pruebas = {"8080", "abc", "70000"};

        for (String texto : pruebas) {
            try {
                int puerto = Configuracion.leerPuerto(texto);
                System.out.println("Puerto correcto: " + puerto);
            } catch (ConfiguracionException e) {
                System.out.println("Mensaje: " + e.getMessage());
                if (e.getCause() != null) {
                    System.out.println("Causa: " + e.getCause() + " (" + e.getCause().getClass().getSimpleName() + ")");
                }
            }
        }
    }
}