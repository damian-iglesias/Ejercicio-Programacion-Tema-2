import java.util.Arrays;

public class MainComparable {
    public static void main(String[] args) {
        Corredor[] corredores = {
                new Corredor("Ana", 12.5),
                new Corredor("Luis", 11.2),
                new Corredor("Eva", 13.1),
                new Corredor("Carlos", 10.8),
                new Corredor("Marta", 11.9)
        };

        Arrays.sort(corredores);
        System.out.println(Arrays.toString(corredores));
    }
}