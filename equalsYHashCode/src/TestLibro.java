public class TestLibro {
    public static void main(String[] args) {
        Libro libro1 = new Libro("El Quijote", "Cervantes", 1605);
        Libro libro2 = new Libro("El Quijote", "Cervantes", 1605);

        System.out.println(libro1 == libro2);
        System.out.println(libro1.equals(libro2));
        System.out.println(libro1.equals(null));
        System.out.println(libro1.equals("texto"));
        System.out.println(libro1.equals(libro1));
    }
}