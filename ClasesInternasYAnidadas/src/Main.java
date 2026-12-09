public class Main {
    public static void main(String[] args) {
        Casa casa = new Casa("Calle Mayor 1");
        Casa.Habitacion h = casa.new Habitacion("Salón");
        h.imprimir();

        Casa.Constructora c = new Casa.Constructora("Obras Sur");
        System.out.println(c.getNombre());
    }
}