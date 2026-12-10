// Clase PedidoCafeteria
final class PedidoCafeteria {

    private final String cliente;
    private double total;
    private int cantidadProductos;

    // Constructor
    public PedidoCafeteria(String cliente) {

        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.cliente = cliente;
    }

    // Constructor sobrecargado
    public PedidoCafeteria(String cliente, String producto,
                            double precio, int cantidad) {

        this(cliente);
        agregarProducto(producto, precio, cantidad);
    }

    // Agregar un producto
    public void agregarProducto(String producto, double precio) {

        agregarProducto(producto, precio, 1);
    }

    // Metodo sobrecargado
    public void agregarProducto(String producto, double precio, int cantidad) {

        if (producto == null || producto.isBlank()) {
            throw new IllegalArgumentException("Producto invalido");
        }

        if (!(precio > 0 && precio <= 1000000)) {
            throw new IllegalArgumentException("Precio invalido");
        }

        if (cantidad <= 0 || cantidad > 100 - cantidadProductos) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        total += precio * cantidad;

        cantidadProductos += cantidad;

        System.out.println(producto + " x " + cantidad
                + ": $" + precio * cantidad);
    }

    // Mostrar pedido
    public void mostrarPedido() {

        System.out.println("Cliente: " + cliente);
        System.out.println("Productos: " + cantidadProductos);
        System.out.println("Total: $" + total);
    }
}


// Clase principal
public class MainCafeteria {

    public static void main(String[] args) {

        // Crear primer pedido
        PedidoCafeteria pedido1 = new PedidoCafeteria("Moises");

        // Agregar productos
        pedido1.agregarProducto("Cafe", 3000);

        pedido1.agregarProducto("Pan", 2000, 2);

        // Probar cantidad invalida
        try {

            pedido1.agregarProducto("Jugo", 4000, -2);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar precio invalido
        try {

            pedido1.agregarProducto("Cafe", -3000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        pedido1.mostrarPedido();

        System.out.println("--------------------");

        // Utilizar el constructor sobrecargado
        PedidoCafeteria pedido2 =
                new PedidoCafeteria("Carlos", "Jugo", 4000, 2);

        pedido2.mostrarPedido();
    }
}