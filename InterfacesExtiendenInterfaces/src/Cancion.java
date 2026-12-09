public class Cancion implements Multimedia {
    @Override
    public void reproducir() {
        System.out.println("Reproduciendo canción");
    }

    @Override
    public void grabar() {
        System.out.println("Grabando canción");
    }
}