// Clase TarjetaCredito
final class TarjetaCredito {

    private final String titular;
    private final double limiteCredito;
    private double deuda;

    // Constructor parametrizado
    public TarjetaCredito(String titular, double limiteCredito) {

        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("Titular invalido");
        }

        if (!(limiteCredito > 0 && limiteCredito <= 10000000)) {
            throw new IllegalArgumentException("Limite de credito invalido");
        }

        this.titular = titular;
        this.limiteCredito = limiteCredito;
    }

    public double getDeuda() {
        return deuda;
    }

    public double getCupoDisponible() {
        return limiteCredito - deuda;
    }

    // Realizar una compra
    public void comprar(double monto) {

        if (!Double.isFinite(monto) || monto <= 0) {
            throw new IllegalArgumentException("Monto de compra invalido");
        }

        if (monto > getCupoDisponible()) {
            throw new IllegalArgumentException("Cupo insuficiente");
        }

        deuda += monto;

        System.out.println("Compra realizada: $" + monto);
    }

    // Realizar un pago
    public void pagar(double monto) {

        if (!Double.isFinite(monto) || monto <= 0 || monto > deuda) {
            throw new IllegalArgumentException("Pago invalido");
        }

        deuda -= monto;

        System.out.println("Pago realizado: $" + monto);
    }

    // Mostrar informacion
    public void mostrarDatos() {

        System.out.println("Titular: " + titular);
        System.out.println("Limite: $" + limiteCredito);
        System.out.println("Deuda: $" + getDeuda());
        System.out.println("Cupo disponible: $" + getCupoDisponible());
    }
}


// Clase principal
public class MainTarjetaCredito {

    public static void main(String[] args) {

        // Crear tarjeta
        TarjetaCredito tarjeta = new TarjetaCredito("Moises", 1000000);

        // Realizar compra y pago
        tarjeta.comprar(300000);
        tarjeta.pagar(100000);

        // Probar una compra superior al cupo
        try {

            tarjeta.comprar(900000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar un pago negativo
        try {

            tarjeta.pagar(-50000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar un pago superior a la deuda
        try {

            tarjeta.pagar(300000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar estado final
        tarjeta.mostrarDatos();
    }
}