public class Main {
    public static void main(String[] args) {
        Bicicleta bici = new Bicicleta("Orbea", new Rueda(29), new Rueda(29));
        bici.mostrar();

        Biblioteca biblio = new Biblioteca("Central");
        for (int i = 1; i <= 6; i++) {
            boolean agregado = biblio.agregarLibro(new Libro("Libro " + i));
            System.out.println("Libro " + i + " agregado: " + agregado);
        }
        biblio.mostrarLibros();
    }
}