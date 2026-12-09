public class InterfacesExtendidas {
    public static void main(String[] args) {
        Cancion c = new Cancion();
        Reproducible r = c;
        Grabable g = c;
        Multimedia m = c;

        r.reproducir();
        g.grabar();
        m.reproducir();
        m.grabar();

        Telefono t = new Telefono();
        t.conectar();
    }
}