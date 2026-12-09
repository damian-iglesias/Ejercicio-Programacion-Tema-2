public class Procesador {
    private int nucleos;

    public Procesador(int nucleos) {
        if (nucleos <= 0) {
            throw new IllegalArgumentException("Los núcleos deben ser mayores que 0");
        }
        this.nucleos = nucleos;
    }

    public int getNucleos() {
        return nucleos;
    }
}