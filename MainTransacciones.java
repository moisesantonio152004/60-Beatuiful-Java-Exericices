// Excepcion personalizada
class TransaccionInvalidaException extends Exception {

    private static final long serialVersionUID = 1L;

    public TransaccionInvalidaException(String mensaje) {
        super(mensaje);
    }
}


// Clase GestorTransacciones
class GestorTransacciones {

    private double saldo;

    // Constructor
    public GestorTransacciones(double saldo) {

        if (!Double.isFinite(saldo) || saldo < 0) {
            throw new IllegalArgumentException("Saldo inicial invalido");
        }

        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    // Depositar dinero
    public void depositar(double monto) throws TransaccionInvalidaException {

        if (!Double.isFinite(monto) || monto <= 0) {
            throw new TransaccionInvalidaException("Monto invalido");
        }

        if (!Double.isFinite(saldo + monto)) {
            throw new TransaccionInvalidaException("Limite de saldo excedido");
        }

        saldo += monto;

        System.out.println("Deposito realizado: $" + monto);
    }

    // Retirar dinero
    public void retirar(double monto) throws TransaccionInvalidaException {

        if (!Double.isFinite(monto) || monto <= 0) {
            throw new TransaccionInvalidaException("Monto invalido");
        }

        if (monto > saldo) {
            throw new TransaccionInvalidaException("Saldo insuficiente");
        }

        saldo -= monto;

        System.out.println("Retiro realizado: $" + monto);
    }
}


// Clase principal
public class MainTransacciones {

    // Procesar transacciones
    private static void procesar(GestorTransacciones gestor,
                                 boolean deposito, double monto) {

        try {

            if (deposito) {
                gestor.depositar(monto);

            } else {
                gestor.retirar(monto);
            }

        } catch (TransaccionInvalidaException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            System.out.println("Saldo actual: $" + gestor.getSaldo());

            System.out.println("Transaccion finalizada");

            System.out.println("--------------------");
        }
    }

    public static void main(String[] args) {

        GestorTransacciones gestor = new GestorTransacciones(100000);

        System.out.println("Saldo inicial: $" + gestor.getSaldo());

        // Deposito correcto
        procesar(gestor, true, 50000);

        // Retiro correcto
        procesar(gestor, false, 30000);

        // Retiro con saldo insuficiente
        procesar(gestor, false, 200000);

        // Deposito negativo
        procesar(gestor, true, -10000);

        // Retiro invalido
        procesar(gestor, false, 0);
    }
}