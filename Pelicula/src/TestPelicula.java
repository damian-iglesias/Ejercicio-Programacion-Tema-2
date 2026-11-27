public class TestPelicula {
    static void main(String[] args) {
        Pelicula pelicula = new Pelicula("Mare nostrum", "Gorge Washgingwad", 120);
        pelicula.mostrarInformacion();

        pelicula.setTitulo("Origen");
        pelicula.setDirector("Nolan");
        pelicula.setDuracionMinutos(20);
        pelicula.mostrarInformacion();

        try {
            pelicula.setDuracionMinutos(-10);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }


}
