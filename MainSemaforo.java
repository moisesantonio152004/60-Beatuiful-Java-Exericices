// Clase SemaforoVial
final class SemaforoVial {

    // Constantes
    public static final String ROJO = "Rojo";
    public static final String VERDE = "Verde";
    public static final String AMARILLO = "Amarillo";

    private String estado = ROJO;
    private int cantidadVehiculos;

    // Constructor parametrizado
    public SemaforoVial(int cantidadVehiculos) {
        setCantidadVehiculos(cantidadVehiculos);
    }

    // Modificar cantidad de vehiculos
    public void setCantidadVehiculos(int cantidadVehiculos) {

        if (cantidadVehiculos < 0 || cantidadVehiculos > 100) {
            throw new IllegalArgumentException(
                    "Cantidad de vehiculos invalida");
        }

        this.cantidadVehiculos = cantidadVehiculos;
    }

    // Cambiar estado del semaforo
    public void cambiarEstado() {

        switch (estado) {

            case ROJO -> estado = VERDE;

            case VERDE -> estado = AMARILLO;

            case AMARILLO -> estado = ROJO;

            default -> throw new IllegalStateException("Estado invalido");
        }
    }

    // Calcular duracion de cada estado
    public int calcularDuracion() {

        return switch (estado) {

            case VERDE -> cantidadVehiculos >= 10 ? 60 : 30;

            case AMARILLO -> 5;

            case ROJO -> 30;

            default -> throw new IllegalStateException("Estado invalido");
        };
    }

    // Mostrar informacion
    public void mostrarEstado() {

        System.out.println("Estado: " + estado);

        System.out.println("Vehiculos: " + cantidadVehiculos);

        System.out.println("Duracion: " + calcularDuracion() + " segundos");

        System.out.println("--------------------");
    }
}


// Clase principal
public class MainSemaforo {

    public static void main(String[] args) {

        // Crear semaforo
        SemaforoVial semaforo = new SemaforoVial(5);

        semaforo.mostrarEstado();

        // Cambiar a verde
        semaforo.cambiarEstado();
        semaforo.mostrarEstado();

        // Cambiar a amarillo
        semaforo.cambiarEstado();
        semaforo.mostrarEstado();

        // Regresar a rojo
        semaforo.cambiarEstado();

        // Aumentar cantidad de vehiculos
        semaforo.setCantidadVehiculos(20);

        // Cambiar a verde
        semaforo.cambiarEstado();
        semaforo.mostrarEstado();

        // Probar una cantidad invalida
        try {

            semaforo.setCantidadVehiculos(-5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que los datos no cambiaron
        semaforo.mostrarEstado();
    }
}