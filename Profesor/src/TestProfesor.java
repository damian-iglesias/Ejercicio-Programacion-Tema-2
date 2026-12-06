public class TestProfesor {
    public static void main(String[] args) {
        Profesor profesor = new Profesor("Juan", 2500.50, "Informática");
        profesor.mostrarInformacion();

        try {
            profesor.setSalario(-300);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al cambiar salario: " + e.getMessage());
        }

        profesor.setSalario(0);
        System.out.println("Tras cambiar el salario a 0:");
        System.out.println(profesor);
    }
}