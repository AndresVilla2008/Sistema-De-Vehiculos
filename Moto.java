package SistemaVehiculos;

public class Moto extends ClaseBase {
    public Moto(String marca, Long cilindraje){
        super("Moto", marca, cilindraje);
    }

    public void acelerar(){
        System.out.println("\nMoto " + getMarca() + " con " + getCilindraje() + "cc");
        super.acelerar();
    }
}