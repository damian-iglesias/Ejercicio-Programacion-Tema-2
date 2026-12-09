public class Biblioteca {
    private String nombre;
    private Libro[] libros = new Libro[5];
    private int cantidad = 0;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public boolean agregarLibro(Libro libro) {
        if (cantidad >= libros.length) {
            return false;
        }
        libros[cantidad++] = libro;
        return true;
    }

    public void mostrarLibros() {
        System.out.println("Biblioteca: " + nombre);
        for (int i = 0; i < cantidad; i++) {
            System.out.println(libros[i].getTitulo());
        }
    }
}