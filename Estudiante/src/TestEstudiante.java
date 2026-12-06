public class TestEstudiante {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Ana", 20, 0);
        Estudiante e2 = new Estudiante("Luis", 22, 10);
        Estudiante e3 = new Estudiante("Marta", 19, 7.5);

        try {
            e1.setNota(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Error con nota -1: " + e.getMessage());
        }

        try {
            e2.setNota(10.5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error con nota 10.5: " + e.getMessage());
        }

        try {
            Estudiante e4 = new Estudiante("Carlos", 21, -1);
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo crear a Carlos: " + e.getMessage());
        }

        System.out.println("Total de estudiantes creados: " + Estudiante.getTotalEstudiantes());
    }
}