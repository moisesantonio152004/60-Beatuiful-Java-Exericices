import java.util.ArrayList;

// Interfaz de descuentos
interface DescuentoEstrategia {

    double aplicarDescuento(double precioBase);
}


// Descuento cliente regular
class DescuentoRegular implements DescuentoEstrategia {

    @Override
    public double aplicarDescuento(double precioBase) {
        return precioBase;
    }
}


// Descuento cliente VIP
class DescuentoVIP implements DescuentoEstrategia {

    @Override
    public double aplicarDescuento(double precioBase) {
        return precioBase - precioBase * 0.10;
    }
}


// Descuento cliente corporativo
class DescuentoCorporativo implements DescuentoEstrategia {

    @Override
    public double aplicarDescuento(double precioBase) {
        return precioBase - precioBase * 0.15;
    }
}


// Clase abstracta Producto
abstract class Producto {

    private final String codigo;
    private final double precio;
    private DescuentoEstrategia estrategia;

    public Producto(String codigo, double precio,
                    DescuentoEstrategia estrategia) {

        this.codigo = codigo;
        this.precio = precio;
        this.estrategia = estrategia;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPrecio() {
        return precio;
    }

    // Cambiar el descuento
    public void cambiarDescuento(DescuentoEstrategia estrategia) {
        this.estrategia = estrategia;
    }

    protected double aplicarDescuento(double valor) {
        return estrategia.aplicarDescuento(valor);
    }

    public abstract double calcularPrecioFinal();
}


// Clase ProductoElectronico
class ProductoElectronico extends Producto {

    private final boolean garantiaExtendida;

    public ProductoElectronico(String codigo, double precio,
            DescuentoEstrategia estrategia, boolean garantiaExtendida) {

        super(codigo, precio, estrategia);
        this.garantiaExtendida = garantiaExtendida;
    }

    @Override
    public double calcularPrecioFinal() {

        double total = aplicarDescuento(getPrecio());

        if (garantiaExtendida) {
            total += 50000;
        }

        return total;
    }
}


// Clase ProductoRopa
class ProductoRopa extends Producto {

    public ProductoRopa(String codigo, double precio,
                       DescuentoEstrategia estrategia) {

        super(codigo, precio, estrategia);
    }

    @Override
    public double calcularPrecioFinal() {

        double precio = getPrecio() * 0.90;

        return aplicarDescuento(precio);
    }
}


// Clase ProductoAlimento
class ProductoAlimento extends Producto {

    private final boolean cercaVencimiento;

    public ProductoAlimento(String codigo, double precio,
            DescuentoEstrategia estrategia, boolean cercaVencimiento) {

        super(codigo, precio, estrategia);
        this.cercaVencimiento = cercaVencimiento;
    }

    @Override
    public double calcularPrecioFinal() {

        double precio = getPrecio();

        if (cercaVencimiento) {
            precio -= precio * 0.20;
        }

        return aplicarDescuento(precio);
    }
}


// Clase CarritoCompra
class CarritoCompra {

    private final ArrayList<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    // Calcular total del carrito
    public double calcularTotal() {

        double total = 0;

        for (Producto producto : productos) {
            total += producto.calcularPrecioFinal();
        }

        // Descuento adicional del 5%
        if (total > 500000) {
            total -= total * 0.05;
        }

        return total;
    }

    public void mostrarProductos() {

        for (Producto producto : productos) {

            System.out.println("Producto: " + producto.getCodigo());

            System.out.printf("Precio final: $%.2f%n",
                    producto.calcularPrecioFinal());
        }
    }
}


// Clase principal
public class MainCarrito {

    public static void main(String[] args) {

        // Crear productos
        Producto electronico = new ProductoElectronico(
                "001", 500000, new DescuentoRegular(), true);

        Producto ropa = new ProductoRopa(
                "002", 100000, new DescuentoRegular());

        Producto alimento = new ProductoAlimento(
                "003", 50000, new DescuentoRegular(), true);

        // Crear carrito
        CarritoCompra carrito = new CarritoCompra();

        carrito.agregarProducto(electronico);
        carrito.agregarProducto(ropa);
        carrito.agregarProducto(alimento);

        // Cliente regular
        System.out.println("CLIENTE REGULAR");

        carrito.mostrarProductos();

        System.out.printf("Total carrito: $%.2f%n",
                carrito.calcularTotal());

        // Cambiar descuento a VIP
        electronico.cambiarDescuento(new DescuentoVIP());
        ropa.cambiarDescuento(new DescuentoVIP());
        alimento.cambiarDescuento(new DescuentoVIP());

        System.out.println("CLIENTE VIP");

        carrito.mostrarProductos();

        System.out.printf("Total carrito: $%.2f%n",
                carrito.calcularTotal());

        // Cambiar descuento a corporativo
        electronico.cambiarDescuento(new DescuentoCorporativo());
        ropa.cambiarDescuento(new DescuentoCorporativo());
        alimento.cambiarDescuento(new DescuentoCorporativo());

        System.out.println("CLIENTE CORPORATIVO");

        carrito.mostrarProductos();

        System.out.printf("Total carrito: $%.2f%n",
                carrito.calcularTotal());
    }
}