// Clase padre
abstract class RestauranteCadena {

    private final String nombre;
    private double precioPlato;

    public RestauranteCadena(String nombre, double precioPlato) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        setPrecioPlato(precioPlato);
    }

    public String getNombre() {
        return nombre;
    }

    // Modificar precio
    public final void setPrecioPlato(double precioPlato) {

        if (!(precioPlato > 0 && precioPlato <= 1000000)) {
            throw new IllegalArgumentException("Precio invalido");
        }

        this.precioPlato = precioPlato;
    }

    protected double calcularSubtotal(int cantidad) {

        if (cantidad < 1 || cantidad > 100) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        return precioPlato * cantidad;
    }

    public abstract double calcularPedido(int cantidad);
}


// Restaurante de comida rapida
class RestauranteRapido extends RestauranteCadena {

    public RestauranteRapido(String nombre, double precioPlato) {
        super(nombre, precioPlato);
    }

    @Override
    public double calcularPedido(int cantidad) {

        double total = calcularSubtotal(cantidad);

        return total - total * 0.10;
    }
}


// Restaurante gourmet
class RestauranteGourmet extends RestauranteCadena {

    public RestauranteGourmet(String nombre, double precioPlato) {
        super(nombre, precioPlato);
    }

    @Override
    public double calcularPedido(int cantidad) {

        double total = calcularSubtotal(cantidad);

        return total + total * 0.10;
    }
}


// Clase CadenaRestaurantes
class CadenaRestaurantes {

    private final RestauranteCadena[] restaurantes;
    private int cantidad;

    public CadenaRestaurantes(int capacidad) {

        if (capacidad < 1 || capacidad > 100) {
            throw new IllegalArgumentException("Capacidad invalida");
        }

        restaurantes = new RestauranteCadena[capacidad];
    }

    // Agregar restaurantes
    public void agregarRestaurante(RestauranteCadena restaurante) {

        if (restaurante == null) {
            throw new IllegalArgumentException("Restaurante invalido");
        }

        if (cantidad == restaurantes.length) {

            System.out.println("La cadena esta llena");
            return;
        }

        restaurantes[cantidad] = restaurante;
        cantidad++;
    }

    // Mostrar pedidos de cada restaurante
    public void mostrarPedidos(int platos) {

        for (int i = 0; i < cantidad; i++) {

            System.out.println(restaurantes[i].getNombre());

            System.out.printf("Total pedido: $%.2f%n",
                    restaurantes[i].calcularPedido(platos));
        }
    }
}


// Clase principal
public class MainRestaurantes {

    public static void main(String[] args) {

        CadenaRestaurantes cadena = new CadenaRestaurantes(2);

        // Crear restaurantes
        RestauranteCadena rapido =
                new RestauranteRapido("Comida Rapida", 15000);

        RestauranteCadena gourmet =
                new RestauranteGourmet("Gourmet", 30000);

        // Agregar restaurantes
        cadena.agregarRestaurante(rapido);
        cadena.agregarRestaurante(gourmet);

        // Modificar precio
        rapido.setPrecioPlato(20000);

        // Probar precio invalido
        try {

            rapido.setPrecioPlato(-5000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar pedidos
        cadena.mostrarPedidos(2);

        // Probar cantidad invalida
        try {

            cadena.mostrarPedidos(0);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar capacidad maxima
        cadena.agregarRestaurante(
                new RestauranteRapido("Otra sede", 18000));
    }
}