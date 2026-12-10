import java.io.PrintWriter;
import java.io.StringWriter;

// Excepcion producto no encontrado
class ProductoNoEncontradoException extends Exception {

    private static final long serialVersionUID = 1L;

    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}


// Excepcion stock insuficiente
class StockInsuficienteException extends Exception {

    private static final long serialVersionUID = 1L;

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}


// Clase Producto
class Producto {

    private final String codigo;
    private final String nombre;
    private int stock;
    private final double precio;

    public Producto(String codigo, String nombre, int stock, double precio) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void descontarStock(int cantidad) {
        stock -= cantidad;
    }
}


// Clase Inventario
class Inventario {

    private final Producto[] productos;

    public Inventario(Producto[] productos) {
        this.productos = productos;
    }

    // Despachar un producto
    public void despacharProducto(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        for (Producto producto : productos) {

            if (producto.getCodigo().equals(codigo)) {

                if (cantidad > producto.getStock()) {

                    int faltante = cantidad - producto.getStock();

                    throw new StockInsuficienteException(
                            "Stock insuficiente. Faltan " + faltante + " unidades");
                }

                producto.descontarStock(cantidad);

                System.out.println("Producto: " + producto.getNombre());

                System.out.println("Cantidad despachada: " + cantidad);

                System.out.println("Total: $" + producto.getPrecio() * cantidad);

                System.out.println("Stock restante: " + producto.getStock());

                return;
            }
        }

        throw new ProductoNoEncontradoException(
                "Producto no encontrado: " + codigo);
    }
}


// Clase principal
public class MainInventario {

    // Procesar solicitudes
    private static void procesarSolicitud(Inventario inventario,
                                          String codigo, int cantidad) {

        StringWriter memoria = new StringWriter();
        PrintWriter registro = new PrintWriter(memoria);

        // Bloques try-catch-finally anidados
        try {

            try {

                inventario.despacharProducto(codigo, cantidad);

                registro.println("Despacho realizado correctamente");

            } catch (ProductoNoEncontradoException | StockInsuficienteException e) {

                registro.println("Error: " + e.getMessage());
            }

        } catch (IllegalArgumentException e) {

            registro.println("Error: " + e.getMessage());

        } finally {

            registro.println("Operación finalizada en almacén");

            registro.close();

            System.out.print(memoria.toString());

            System.out.println("--------------------");
        }
    }

    public static void main(String[] args) {

        // Arreglo de productos
        Producto[] productos = {

            new Producto("001", "Aceite", 10, 25000),
            new Producto("002", "Bujia", 5, 15000)
        };

        Inventario inventario = new Inventario(productos);

        // Despacho correcto
        procesarSolicitud(inventario, "001", 3);

        // Stock insuficiente
        procesarSolicitud(inventario, "002", 8);

        // Producto no encontrado
        procesarSolicitud(inventario, "003", 2);

        // Cantidad invalida
        procesarSolicitud(inventario, "001", -2);

        // Despachar todo el stock disponible
        procesarSolicitud(inventario, "002", 5);
    }
}