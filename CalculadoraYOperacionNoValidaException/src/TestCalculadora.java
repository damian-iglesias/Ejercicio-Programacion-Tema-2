public class TestCalculadora {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        try {
            System.out.println(calc.calcular(10, 5, "suma"));
            System.out.println(calc.calcular(10, 5, "resta"));
            System.out.println(calc.calcular(10, 5, "multiplicacion"));
            System.out.println(calc.calcular(10, 5, "division"));
            System.out.println(calc.calcular(10, 5, "potencia"));
        } catch (OperacionNoValidaException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(calc.calcular(10, 0, "division"));
        } catch (OperacionNoValidaException | ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}