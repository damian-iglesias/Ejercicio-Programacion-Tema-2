public class TestVehiculo {
    public static void main(String[] args) {
        Coche coche = new Coche("Toyota", "Corolla", 2022, 5);
        Moto moto = new Moto("Yamaha", "MT-07", 2021, 689);

        coche.mostrarInformacion();
        moto.mostrarInformacion();
    }
}