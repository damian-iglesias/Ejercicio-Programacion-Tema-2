public class Pelicula {
    private String titulo;
    private String director;
    private int duracionMinutos;

    public Pelicula(String titulo, String director, int duracionMinutos) {
        this.titulo = titulo;
        this.director = director;
        this.duracionMinutos = duracionMinutos;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException("El titulo no puede estar vacio.");
        }
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        if (director == null || director.isBlank()){
            throw new IllegalArgumentException("El director no puede estar vacio.");
        }
        this.director = director;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos <= 0){
            throw new IllegalArgumentException("La pelicula no puede durar menos de 0 minutos.");
        }
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", director='" + director + '\'' +
                ", duracionMinutos=" + duracionMinutos +
                '}';
    }
    public void mostrarInformacion(){
        System.out.println(this);
    }
}
