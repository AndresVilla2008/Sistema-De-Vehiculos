package SistemaVehiculos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Carro auto = new Carro("Toyota", 1300L);
        Moto moto = new Moto("Yamaha", 250L);

        Scanner opcion = new Scanner(System.in);
        int escoger;
        do {
            System.out.println("\n Opciones:");
            System.out.println("1) Informacion del primer vehiculo");
            System.out.println("2) Informacion del segundo vehiculo");
            System.out.println("3) Acelerar el primer vehiculo");
            System.out.println("4) Acelerar el segundo vehiculo");
            System.out.print("Elige: ");
            escoger = opcion.nextInt();

            switch (escoger) {
                case 1:
                    auto.mostrarInfo();
                    break;
                case 2:
                    moto.mostrarInfo();
                    break;
                case 3:
                    auto.acelerar();
                    break;
                case 4:
                    moto.acelerar();
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (escoger != 0);
        opcion.close();
    }
}