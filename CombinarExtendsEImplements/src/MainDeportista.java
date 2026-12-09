import java.util.Arrays;

public class MainDeportista {
    public static void main(String[] args) {
        Futbolista[] futbolistas = {
                new Futbolista("Ana", 8),
                new Futbolista("Lucía", 12),
                new Futbolista("Carlos", 15)
        };

        Arrays.sort(futbolistas);
        System.out.println(Arrays.toString(futbolistas));

        Exportable[] exportables = {
                new Futbolista("Lucía", 12),
                new Ciclista("Pablo", 250.0)
        };

        for (Exportable e : exportables) {
            System.out.println(e.exportar());
        }
    }
}