// Clase padre
abstract class VehiculoParqueadero {

    private final String placa;

    public VehiculoParqueadero(String placa) {

        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("Placa invalida");
        }

        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    public abstract double calcularPago(int horas);
}


// Clase carro
class CarroParqueadero extends VehiculoParqueadero {

    public CarroParqueadero(String placa) {
        super(placa);
    }

    @Override
    public double calcularPago(int horas) {
        return horas * 4000.0;
    }
}


// Clase moto
class MotoParqueadero extends VehiculoParqueadero {

    public MotoParqueadero(String placa) {
        super(placa);
    }

    @Override
    public double calcularPago(int horas) {
        return horas * 2000.0;
    }
}


// Clase CupoParqueadero
class CupoParqueadero {

    private VehiculoParqueadero vehiculo;

    public boolean estaOcupado() {
        return vehiculo != null;
    }

    public boolean tienePlaca(String placa) {

        return vehiculo != null
                && vehiculo.getPlaca().equalsIgnoreCase(placa);
    }

    // Ocupar un cupo
    public void ocupar(VehiculoParqueadero vehiculo) {

        if (vehiculo == null || estaOcupado()) {
            throw new IllegalArgumentException("No se puede ocupar el cupo");
        }

        this.vehiculo = vehiculo;
    }

    // Liberar un cupo
    public double liberar(int horas) {

        if (vehiculo == null) {
            throw new IllegalStateException("Cupo vacio");
        }

        if (horas < 1 || horas > 24) {
            throw new IllegalArgumentException("Cantidad de horas invalida");
        }

        double pago = vehiculo.calcularPago(horas);

        vehiculo = null;

        return pago;
    }
}


// Clase Parqueadero
class Parqueadero {

    private final CupoParqueadero[] cupos;
    private double totalRecaudado;

    public Parqueadero(int capacidad) {

        if (capacidad < 1 || capacidad > 100) {
            throw new IllegalArgumentException("Capacidad invalida");
        }

        cupos = new CupoParqueadero[capacidad];

        for (int i = 0; i < cupos.length; i++) {
            cupos[i] = new CupoParqueadero();
        }
    }

    // Ingresar vehiculo
    public void ingresarVehiculo(VehiculoParqueadero vehiculo) {

        if (vehiculo == null) {
            throw new IllegalArgumentException("Vehiculo invalido");
        }

        for (CupoParqueadero cupo : cupos) {

            if (cupo.tienePlaca(vehiculo.getPlaca())) {

                System.out.println("El vehiculo ya esta registrado");
                return;
            }
        }

        for (CupoParqueadero cupo : cupos) {

            if (!cupo.estaOcupado()) {

                cupo.ocupar(vehiculo);

                System.out.println("Ingreso: " + vehiculo.getPlaca());
                return;
            }
        }

        System.out.println("Parqueadero lleno");
    }

    // Retirar vehiculo
    public void retirarVehiculo(String placa, int horas) {

        for (CupoParqueadero cupo : cupos) {

            if (cupo.tienePlaca(placa)) {

                double pago = cupo.liberar(horas);

                totalRecaudado += pago;

                System.out.println("Salida: " + placa + " | Pago: $" + pago);

                return;
            }
        }

        System.out.println("Vehiculo no encontrado");
    }

    // Mostrar estado del parqueadero
    public void mostrarEstado() {

        int libres = 0;

        for (CupoParqueadero cupo : cupos) {

            if (!cupo.estaOcupado()) {
                libres++;
            }
        }

        System.out.println("Cupos libres: " + libres);

        System.out.println("Total recaudado: $" + totalRecaudado);
    }
}


// Clase principal
public class MainParqueadero {

    public static void main(String[] args) {

        Parqueadero parqueadero = new Parqueadero(2);

        // Crear vehiculos
        VehiculoParqueadero carro = new CarroParqueadero("ABC123");

        VehiculoParqueadero moto = new MotoParqueadero("DEF45G");

        // Ingresar vehiculos
        parqueadero.ingresarVehiculo(carro);
        parqueadero.ingresarVehiculo(moto);

        // Probar vehiculo repetido
        parqueadero.ingresarVehiculo(carro);

        // Probar parqueadero lleno
        parqueadero.ingresarVehiculo(new CarroParqueadero("GHI789"));

        // Probar horas invalidas
        try {

            parqueadero.retirarVehiculo("ABC123", 0);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        parqueadero.mostrarEstado();

        // Retirar vehiculos
        parqueadero.retirarVehiculo("ABC123", 3);
        parqueadero.retirarVehiculo("DEF45G", 2);

        // Probar vehiculo inexistente
        parqueadero.retirarVehiculo("ABC123", 1);

        parqueadero.mostrarEstado();
    }
}