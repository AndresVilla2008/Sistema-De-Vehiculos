package SistemaVehiculos;

public class ClaseBase {
    private String tipo;
    private String marca;
    private Long cilindraje;

    public ClaseBase(String tipo, String marca, Long cilindraje){
        this.tipo = tipo;
        this.marca = marca;
        this.cilindraje = cilindraje;
    }
    
    public String getTipo(){
        return tipo;
    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }

    public Long getCilindraje(){
        return cilindraje;
    }

    public void setCilindraje(Long cilindraje){
        this.cilindraje = cilindraje;
    }

    public void mostrarInfo(){
        System.out.println("\nTipo: "+ tipo);
        System.out.println("Marca: "+ marca);
        System.out.println("Clindraje: "+ cilindraje +"cc");
    }

    public void acelerar() {
        Double aceleracion = calcularAceleracion(cilindraje);

        System.out.println("\nSimulando aceleración para " + marca + " " + cilindraje + "cc \n");

        Double tiempo = 0D;
        Double velocidad = 0D;

        while (tiempo <= 5) {
            velocidad = aceleracion * tiempo;

            Double velocidadKH = velocidad * 3.6;

            Long tiempoEntero = Math.round(tiempo);
            Long velocidadEntero = Math.round(velocidadKH);

            System.out.println("Tiempo: " + tiempoEntero + "s \nVelocidad: " + velocidadEntero + "km/h");
            tiempo++;
        }
    }

    protected Double calcularAceleracion(Long cilindraje){
        if(cilindraje <= 250){
            return 1.0;
        } else if(cilindraje <= 800){
            return 1.8;
        } else if(cilindraje <= 1300){
            return 2.2;
        } else {
            return 3.0;
        }
    }
}