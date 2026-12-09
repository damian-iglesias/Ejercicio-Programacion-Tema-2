import java.util.Scanner;

public class EjemploExcepciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero = 0;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print("Introduce un número entero: ");
                numero = Integer.parseInt(sc.nextLine());
                System.out.println("Número: " + numero);
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: no es un número entero");
            } finally {
                System.out.println("Fin de la lectura");
            }
        }

        int[] array = {10, 20, 30, 40, 50};
        try {
            System.out.print("Introduce un índice (0-4): ");
            int indice = Integer.parseInt(sc.nextLine());
            System.out.println("Valor: " + array[indice]);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("El dato no es válido");
        }

        try {
            int n = Integer.parseInt("abc");
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("Error de formato");
        } catch (Exception e) {
            System.out.println("Error general");
        }

        sc.close();
    }
}