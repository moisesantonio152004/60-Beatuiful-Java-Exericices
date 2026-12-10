import java.time.LocalDate;
import java.util.ArrayList;

// Clase Habitacion
class Habitacion {

    private final int numero;
    private final String tipo;
    private final double precioNoche;
    private boolean ocupada;

    public Habitacion(int numero, String tipo, double precioNoche) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioNoche = precioNoche;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }
}


// Clase Cliente
class Cliente {

    private final String dni;
    private final String nombre;
    private final String telefono;

    public Cliente(String dni, String nombre, String telefono) {
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }
}


// Clase Reserva
class Reserva {

    private final int codigoReserva;
    private final Cliente cliente;
    private final Habitacion habitacion;
    private final int noches;
    private final LocalDate fechaEntrada;

    public Reserva(int codigoReserva, Cliente cliente,
                   Habitacion habitacion, int noches,
                   LocalDate fechaEntrada) {

        this.codigoReserva = codigoReserva;
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.noches = noches;
        this.fechaEntrada = fechaEntrada;
    }

    // Calcular el precio de la reserva
    public double calcularTotal() {
        return habitacion.getPrecioNoche() * noches;
    }

    // Comprobar si las fechas coinciden
    public boolean coincide(int numero, LocalDate entrada,
                            LocalDate salida) {

        return habitacion.getNumero() == numero
                && entrada.isBefore(fechaEntrada.plusDays(noches))
                && salida.isAfter(fechaEntrada);
    }

    public void mostrarReserva() {

        System.out.println("Reserva: " + codigoReserva);
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Telefono: " + cliente.getTelefono());
        System.out.println("Habitacion: " + habitacion.getNumero()
                + " - " + habitacion.getTipo());

        System.out.println("Entrada: " + fechaEntrada);
        System.out.println("Salida: " + fechaEntrada.plusDays(noches));
        System.out.println("Total: $" + calcularTotal());
    }
}


// Clase Hotel
class Hotel {

    private final Habitacion[] habitaciones = new Habitacion[50];
    private final ArrayList<Cliente> clientes = new ArrayList<>();
    private final ArrayList<Reserva> reservas = new ArrayList<>();

    // Crear las 50 habitaciones
    public Hotel() {

        for (int i = 0; i < habitaciones.length; i++) {

            if (i < 30) {
                habitaciones[i] =
                        new Habitacion(i + 1, "Estandar", 100000);

            } else if (i < 45) {
                habitaciones[i] =
                        new Habitacion(i + 1, "Suite", 200000);

            } else {
                habitaciones[i] =
                        new Habitacion(i + 1, "Presidencial", 500000);
            }
        }
    }

    // Registrar clientes
    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    // Comprobar si existe una reserva
    private boolean hayReserva(int numero, LocalDate entrada,
                               LocalDate salida) {

        for (Reserva reserva : reservas) {

            if (reserva.coincide(numero, entrada, salida)) {
                return true;
            }
        }

        return false;
    }

    // Reservar desde la fecha actual
    public void reservarHabitacion(String dniCliente,
                                   int numeroHabitacion, int noches) {

        reservarHabitacion(dniCliente, numeroHabitacion,
                noches, LocalDate.now());
    }

    // Reservar para una fecha especifica
    public void reservarHabitacion(String dniCliente,
                                   int numeroHabitacion, int noches,
                                   LocalDate entrada) {

        if (numeroHabitacion < 1 || numeroHabitacion > 50
                || noches <= 0 || entrada == null
                || entrada.isBefore(LocalDate.now())) {

            System.out.println("Datos de reserva invalidos");
            return;
        }

        Cliente cliente = null;

        // Buscar el cliente
        for (Cliente c : clientes) {

            if (c.getDni().equals(dniCliente)) {
                cliente = c;
                break;
            }
        }

        if (cliente == null) {
            System.out.println("Cliente no encontrado");
            return;
        }

        Habitacion habitacion = habitaciones[numeroHabitacion - 1];

        // Validar habitacion presidencial
        if (habitacion.getTipo().equals("Presidencial") && noches < 3) {

            System.out.println(
                    "La habitacion presidencial requiere minimo 3 noches");
            return;
        }

        // Validar ocupacion
        if (hayReserva(numeroHabitacion, entrada,
                entrada.plusDays(noches))) {

            System.out.println("Habitacion ocupada en esas fechas");
            return;
        }

        // Crear la reserva
        Reserva reserva = new Reserva(reservas.size() + 1,
                cliente, habitacion, noches, entrada);

        reservas.add(reserva);

        LocalDate hoy = LocalDate.now();

        habitacion.setOcupada(
                hayReserva(numeroHabitacion, hoy, hoy.plusDays(1)));

        reserva.mostrarReserva();

        System.out.println("Ocupada hoy: " + habitacion.isOcupada());
    }

    // Calcular ingresos acumulados
    public double calcularIngresos() {

        double total = 0;

        for (Reserva reserva : reservas) {
            total += reserva.calcularTotal();
        }

        return total;
    }
}


// Clase principal
public class MainHotel {

    public static void main(String[] args) {

        Hotel hotel = new Hotel();

        // Registrar clientes
        hotel.registrarCliente(
                new Cliente("001", "Moises", "3001234567"));

        hotel.registrarCliente(
                new Cliente("002", "Carlos", "3007654321"));

        // Reserva exitosa
        hotel.reservarHabitacion("001", 1, 2);

        // Intentar reservar una habitacion ocupada
        hotel.reservarHabitacion("002", 1, 2);

        // Reserva presidencial invalida
        hotel.reservarHabitacion("002", 50, 2);

        // Reserva presidencial correcta
        hotel.reservarHabitacion("002", 50, 3);

        // Reservar una Suite
        hotel.reservarHabitacion("001", 31, 2);

        // Reservar la habitacion 1 en otra fecha
        hotel.reservarHabitacion("002", 1, 2,
                LocalDate.now().plusDays(2));

        // Mostrar ingresos
        System.out.println("Ingresos acumulados: $"
                + hotel.calcularIngresos());
    }
}