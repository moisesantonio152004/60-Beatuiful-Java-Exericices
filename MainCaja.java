// Clase ProductoCaja
final class ProductoCaja {

    private final String nombre;
    private double precio;

    public ProductoCaja(String nombre, double precio) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        setPrecio(precio);
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Modificar precio
    public void setPrecio(double precio) {

        if (precio <= 0 || !Double.isFinite(precio)) {
            throw new IllegalArgumentException("Precio invalido");
        }

        this.precio = precio;
    }
}


// Clase CajaRegistradora
class CajaRegistradora {

    private double totalVenta;
    private double totalRecaudado;
    private int cantidadVentas;

    // Agregar productos a la venta
    public void agregarProducto(ProductoCaja producto, int cantidad) {

        if (producto == null || cantidad <= 0) {
            throw new IllegalArgumentException("Producto o cantidad invalida");
        }

        double subtotal = producto.getPrecio() * cantidad;

        if (!Double.isFinite(totalVenta + subtotal)) {
            throw new IllegalArgumentException("Total invalido");
        }

        totalVenta += subtotal;

        System.out.println(producto.getNombre() + " x " + cantidad
                + ": $" + subtotal);
    }

    public double getTotalVenta() {
        return totalVenta;
    }

    // Cobrar y calcular el cambio
    public double cobrar(double pago) {

        if (totalVenta == 0) {
            throw new IllegalArgumentException("No hay productos en la venta");
        }

        if (!Double.isFinite(pago) || pago < totalVenta) {
            throw new IllegalArgumentException("Pago insuficiente o invalido");
        }

        if (!Double.isFinite(totalRecaudado + totalVenta)) {
            throw new IllegalArgumentException("Recaudo invalido");
        }

        double cambio = pago - totalVenta;

        totalRecaudado += totalVenta;
        cantidadVentas++;
        totalVenta = 0;

        return cambio;
    }

    public double getTotalRecaudado() {
        return totalRecaudado;
    }

    public int getCantidadVentas() {
        return cantidadVentas;
    }
}


// Clase principal
public class MainCaja {

    public static void main(String[] args) {

        // Crear productos
        ProductoCaja pan = new ProductoCaja("Pan", 2000);
        ProductoCaja leche = new ProductoCaja("Leche", 5000);

        CajaRegistradora caja = new CajaRegistradora();

        // Primera venta
        caja.agregarProducto(pan, 2);
        caja.agregarProducto(leche, 1);

        System.out.println("Total venta: $" + caja.getTotalVenta());

        // Probar un pago insuficiente
        try {

            System.out.println("Cambio: $" + caja.cobrar(5000));

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Total pendiente: $" + caja.getTotalVenta());

        System.out.println("Cambio: $" + caja.cobrar(10000));

        // Segunda venta
        pan.setPrecio(2500);

        caja.agregarProducto(pan, 2);

        System.out.println("Cambio: $" + caja.cobrar(5000));

        // Probar una cantidad invalida
        try {

            caja.agregarProducto(leche, -2);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar un precio invalido
        try {

            pan.setPrecio(-1000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Precio actual del pan: $" + pan.getPrecio());

        System.out.println("Ventas realizadas: " + caja.getCantidadVentas());

        System.out.println("Total recaudado: $" + caja.getTotalRecaudado());
    }
}