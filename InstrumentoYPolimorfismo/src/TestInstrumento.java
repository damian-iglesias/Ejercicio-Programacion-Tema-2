import java.util.ArrayList;

public class TestInstrumento {
    public static void presentar(Instrumento i) {
        i.tocar();
    }

    public static void main(String[] args) {
        Instrumento[] array = {
                new Guitarra("Fender"),
                new Bateria("Yamaha"),
                new Instrumento("Flauta")
        };

        for (Instrumento i : array) {
            i.tocar();
            if (i instanceof Bateria) {
                ((Bateria) i).golpearPlatillo();
            }
        }

        ArrayList<Instrumento> lista = new ArrayList<>();
        lista.add(new Guitarra("Gibson"));
        lista.add(new Bateria("Pearl"));
        for (Instrumento i : lista) {
            presentar(i);
        }

        Instrumento inst = new Guitarra("Ibanez");
        try {
            Bateria b = (Bateria) inst;
        } catch (ClassCastException e) {
            System.out.println("Error de casting: " + e.getMessage());
        }
    }
}