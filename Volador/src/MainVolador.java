public class MainVolador {
    public static void main(String[] args) {
        Volador[] voladores = { new Ave(), new Avion() };

        for (Volador v : voladores) {
            v.despegar();
            v.volar();
            v.aterrizar();
        }

        System.out.println(Volador.descripcion());
        System.out.println("Altura máxima: " + Volador.ALTURA_MAXIMA_METROS);
    }
}