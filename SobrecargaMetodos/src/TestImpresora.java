public class TestImpresora {
    public static void main(String[] args) {
        Impresora imp = new Impresora();
        imp.imprimir(10);
        imp.imprimir(3.14);
        imp.imprimir("Hola");
        imp.imprimir("Adiós", 3);
    }
}