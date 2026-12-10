// Clase padre
abstract class VehiculoPeaje {

    private final String placa;

    public VehiculoPeaje(String placa) {

        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("Placa invalida");
        }

        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    public abstract double calcularPeaje();
}


// Clase AutomovilPeaje
class AutomovilPeaje extends VehiculoPeaje {

    public AutomovilPeaje(String placa) {
        super(placa);
    }

    @Override
    public double calcularPeaje() {
        return 10000;
    }
}


// Clase MotoPeaje
class MotoPeaje extends VehiculoPeaje {

    public MotoPeaje(String placa) {
        super(placa);
    }

    @Override
    public double calcularPeaje() {
        return 5000;
    }
}


// Clase CamionPeaje
final class CamionPeaje extends VehiculoPeaje {

    private int numeroEjes;

    public CamionPeaje(String placa, int numeroEjes) {

        super(placa);
        setNumeroEjes(numeroEjes);
    }

    public int getNumeroEjes() {
        return numeroEjes;
    }

    // Setter con validacion
    public void setNumeroEjes(int numeroEjes) {

        if (numeroEjes < 2 || numeroEjes > 6) {
            throw new IllegalArgumentException("Numero de ejes invalido");
        }

        this.numeroEjes = numeroEjes;
    }

    @Override
    public double calcularPeaje() {
        return numeroEjes * 8000.0;
    }
}


// Clase Peaje
class Peaje {

    private double totalRecaudado;
    private int cantidadVehiculos;

    // Cobrar peaje
    public void cobrarPeaje(VehiculoPeaje vehiculo) {

        if (vehiculo == null) {
            throw new IllegalArgumentException("Vehiculo invalido");
        }

        double valor = vehiculo.calcularPeaje();

        totalRecaudado += valor;
        cantidadVehiculos++;

        System.out.println("Placa: " + vehiculo.getPlaca());
        System.out.println("Valor del peaje: $" + valor);
    }

    public double getTotalRecaudado() {
        return totalRecaudado;
    }

    public int getCantidadVehiculos() {
        return cantidadVehiculos;
    }
}


// Clase principal
public class MainPeaje {

    public static void main(String[] args) {

        Peaje peaje = new Peaje();

        // Crear vehiculos
        VehiculoPeaje carro = new AutomovilPeaje("ABC123");

        VehiculoPeaje moto = new MotoPeaje("DEF45G");

        CamionPeaje camion = new CamionPeaje("GHI789", 3);

        // Modificar numero de ejes
        camion.setNumeroEjes(4);

        // Probar un numero de ejes invalido
        try {

            camion.setNumeroEjes(0);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Ejes actuales: " + camion.getNumeroEjes());

        // Vector de vehiculos
        VehiculoPeaje[] vehiculos = {carro, moto, camion};

        // Cobrar a cada vehiculo
        for (VehiculoPeaje vehiculo : vehiculos) {

            peaje.cobrarPeaje(vehiculo);

            System.out.println("--------------------");
        }

        System.out.println("Vehiculos atendidos: "
                + peaje.getCantidadVehiculos());

        System.out.println("Total recaudado: $"
                + peaje.getTotalRecaudado());
    }
}