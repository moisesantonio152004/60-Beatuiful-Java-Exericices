import java.util.ArrayList;

// Excepcion personalizada
class VueloException extends Exception {

    private static final long serialVersionUID = 1L;

    public VueloException(String mensaje) {
        super(mensaje);
    }
}


// Clase PasajeroVuelo
final class PasajeroVuelo {

    private final String documento;
    private final String nombre;

    public PasajeroVuelo(String documento, String nombre) {

        if (documento == null || documento.isBlank()
                || nombre == null || nombre.isBlank()) {

            throw new IllegalArgumentException("Datos del pasajero invalidos");
        }

        this.documento = documento;
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }
}


// Clase VueloControl
final class VueloControl {

    private final String codigo;
    private final String destino;
    private final int capacidad;
    private final ArrayList<PasajeroVuelo> pasajeros = new ArrayList<>();

    // Constructor parametrizado
    public VueloControl(String codigo, String destino, int capacidad) {

        if (codigo == null || codigo.isBlank()
                || destino == null || destino.isBlank()) {

            throw new IllegalArgumentException("Datos del vuelo invalidos");
        }

        if (capacidad < 1 || capacidad > 300) {
            throw new IllegalArgumentException("Capacidad invalida");
        }

        this.codigo = codigo;
        this.destino = destino;
        this.capacidad = capacidad;
    }

    // Reservar un cupo
    public void reservar(PasajeroVuelo pasajero) throws VueloException {

        if (pasajero == null) {
            throw new VueloException("Pasajero invalido");
        }

        for (PasajeroVuelo actual : pasajeros) {

            if (actual.getDocumento().equals(pasajero.getDocumento())) {

                throw new VueloException("El pasajero ya tiene reserva");
            }
        }

        if (pasajeros.size() == capacidad) {

            throw new VueloException("No hay cupos disponibles");
        }

        pasajeros.add(pasajero);

        System.out.println("Reserva realizada: " + pasajero.getNombre());
    }

    // Cancelar una reserva
    public void cancelarReserva(String documento) throws VueloException {

        for (int i = 0; i < pasajeros.size(); i++) {

            PasajeroVuelo pasajero = pasajeros.get(i);

            if (pasajero.getDocumento().equals(documento)) {

                pasajeros.remove(i);

                System.out.println("Reserva cancelada: " + pasajero.getNombre());

                return;
            }
        }

        throw new VueloException("Reserva no encontrada");
    }

    // Mostrar informacion del vuelo
    public void mostrarDatos() {

        System.out.println("Vuelo: " + codigo + " - Destino: " + destino);

        System.out.println("Cupos disponibles: "
                + (capacidad - pasajeros.size()));

        for (PasajeroVuelo pasajero : pasajeros) {

            System.out.println("Pasajero: " + pasajero.getNombre());
        }
    }
}


// Clase principal
public class MainVuelos {

    public static void main(String[] args) {

        // Crear vuelo
        VueloControl vuelo = new VueloControl("AV101", "Bogota", 2);

        // Crear pasajeros
        PasajeroVuelo p1 = new PasajeroVuelo("001", "Carlos");
        PasajeroVuelo p2 = new PasajeroVuelo("002", "Ana");
        PasajeroVuelo p3 = new PasajeroVuelo("003", "Moises");

        // Realizar reservas
        try {

            vuelo.reservar(p1);
            vuelo.reservar(p2);

            // Probar reserva repetida
            vuelo.reservar(p1);

        } catch (VueloException e) {

            System.out.println(e.getMessage());
        }

        // Probar vuelo lleno
        try {

            vuelo.reservar(p3);

        } catch (VueloException e) {

            System.out.println(e.getMessage());
        }

        // Cancelar y realizar otra reserva
        try {

            vuelo.cancelarReserva("001");

            vuelo.reservar(p3);

            // Probar reserva inexistente
            vuelo.cancelarReserva("001");

        } catch (VueloException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar estado final
        vuelo.mostrarDatos();
    }
}