// Clase padre
abstract class Vehiculo {

    private final String placa;
    private final String marca;
    private final int kilometraje;

    public Vehiculo(String placa, String marca, int kilometraje) {

        if (kilometraje < 0) {
            throw new IllegalArgumentException("Kilometraje invalido");
        }

        this.placa = placa;
        this.marca = marca;
        this.kilometraje = kilometraje;
    }

    // Aumento del 15% por cada 50000 km
    public double aumentarCosto(double costo) {
        int tramos = kilometraje / 50000;
        return costo + costo * 0.15 * tramos;
    }

    public abstract double calcularMantenimiento();

    public abstract double calcularCombustible(int distancia);

    @Override
    public String toString() {
        return "Placa: " + placa + " | Marca: " + marca
                + " | Kilometraje: " + kilometraje;
    }
}


// Clase Camion
class Camion extends Vehiculo {

    private final int numeroEjes;
    private final double capacidadToneladas;

    public Camion(String placa, String marca, int kilometraje,
                  int numeroEjes, double capacidadToneladas) {

        super(placa, marca, kilometraje);
        this.numeroEjes = numeroEjes;
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public double calcularMantenimiento() {

        double costo = 1000000 + numeroEjes * 200000
                + capacidadToneladas * 100000;

        return aumentarCosto(costo);
    }

    @Override
    public double calcularCombustible(int distancia) {
        return distancia / 4.0;
    }

    @Override
    public String toString() {

        return "Camion | " + super.toString()
                + " | Ejes: " + numeroEjes
                + " | Toneladas: " + capacidadToneladas;
    }
}


// Clase Automovil
class Automovil extends Vehiculo {

    public Automovil(String placa, String marca, int kilometraje) {
        super(placa, marca, kilometraje);
    }

    @Override
    public double calcularMantenimiento() {
        return aumentarCosto(500000);
    }

    @Override
    public double calcularCombustible(int distancia) {
        return distancia / 12.0;
    }

    @Override
    public String toString() {
        return "Automovil de plataforma | " + super.toString();
    }
}


// Clase Microbus
class Microbus extends Vehiculo {

    private final int capacidadPasajeros;
    private final double polizaSeguro;

    public Microbus(String placa, String marca, int kilometraje,
                    int capacidadPasajeros, double polizaSeguro) {

        super(placa, marca, kilometraje);
        this.capacidadPasajeros = capacidadPasajeros;
        this.polizaSeguro = polizaSeguro;
    }

    @Override
    public double calcularMantenimiento() {

        double costo = 800000 + capacidadPasajeros * 30000;

        return aumentarCosto(costo) + polizaSeguro;
    }

    @Override
    public double calcularCombustible(int distancia) {
        return distancia / 7.0;
    }

    @Override
    public String toString() {

        return "Microbus | " + super.toString()
                + " | Pasajeros: " + capacidadPasajeros
                + " | Poliza especial: $" + polizaSeguro;
    }
}


// Clase principal
public class MainFlota {

    public static void main(String[] args) {

        // Upcasting
        Vehiculo camion = new Camion("ABC123", "Volvo", 100000, 4, 20);

        Vehiculo carro = new Automovil("DEF456", "Toyota", 50000);

        Vehiculo microbus = new Microbus("GHI789", "Mercedes", 150000, 25, 400000);

        // Vector de vehiculos
        Vehiculo[] flota = {camion, carro, microbus};

        int distanciaAnual = 20000;
        double totalMantenimiento = 0;
        double totalCombustible = 0;

        // Recorrer el vector
        for (Vehiculo vehiculo : flota) {

            double costo = vehiculo.calcularMantenimiento();

            double consumo = vehiculo.calcularCombustible(distanciaAnual);

            System.out.println(vehiculo);

            System.out.printf("Mantenimiento anual: $%.2f%n", costo);

            System.out.printf("Combustible anual: %.2f litros%n", consumo);

            System.out.println("------------------------");

            totalMantenimiento += costo;
            totalCombustible += consumo;
        }

        System.out.printf("Mantenimiento total: $%.2f%n", totalMantenimiento);

        System.out.printf("Combustible total: %.2f litros%n", totalCombustible);
    }
}