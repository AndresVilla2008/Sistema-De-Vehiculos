package SistemaVehiculos;

public class Carro extends ClaseBase {
    public Carro(String marca, Long cilindraje){
        super("Carro", marca, cilindraje);
    }

    public void acelerar(){
        System.out.println("\nCarro " + getMarca() + " con " + getCilindraje() + "cc");
        super.acelerar();
    }
}