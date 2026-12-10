// Clase CuentaAhorroSimple
final class CuentaAhorroSimple {

    private final String titular;
    private double saldoActual;
    private final double tasaInteresMensual;

    // Constructor
    public CuentaAhorroSimple(String titular, double saldoActual,
                             double tasaInteresMensual) {

        if (!Double.isFinite(saldoActual) || saldoActual <= 0) {
            throw new IllegalArgumentException("Saldo inicial invalido");
        }

        if (!(tasaInteresMensual >= 0 && tasaInteresMensual <= 0.10)) {
            throw new IllegalArgumentException("Tasa de interes invalida");
        }

        this.titular = titular;
        this.saldoActual = saldoActual;
        this.tasaInteresMensual = tasaInteresMensual;
    }

    // Getters
    public String getTitular() {
        return titular;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    // Depositar dinero
    public void depositar(double monto) {

        if (!Double.isFinite(monto) || monto <= 0) {
            throw new IllegalArgumentException("Deposito invalido");
        }

        saldoActual += monto;
    }

    // Retirar dinero
    public void retirar(double monto) {

        if (!Double.isFinite(monto) || monto <= 0) {
            throw new IllegalArgumentException("Retiro invalido");
        }

        if (monto > saldoActual) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        saldoActual -= monto;
    }

    // Aplicar interes mensual
    public void aplicarInteresMensual() {

        saldoActual += saldoActual * tasaInteresMensual;
    }

    // Simular el ahorro durante varios meses
    public double simularMeses(int numeroMeses) {

        if (numeroMeses <= 0) {
            throw new IllegalArgumentException("Numero de meses invalido");
        }

        double saldoFuturo = saldoActual;

        for (int i = 0; i < numeroMeses; i++) {

            saldoFuturo += saldoFuturo * tasaInteresMensual;
        }

        return saldoFuturo;
    }
}


// Clase principal
public class MainAhorro {

    public static void main(String[] args) {

        CuentaAhorroSimple cuenta =
                new CuentaAhorroSimple("Moises", 1000000, 0.01);

        System.out.println("Titular: " + cuenta.getTitular());

        System.out.printf("Saldo inicial: $%.2f%n", cuenta.getSaldoActual());

        // Simulaciones
        System.out.printf("A 12 meses: $%.2f%n", cuenta.simularMeses(12));

        System.out.printf("A 24 meses: $%.2f%n", cuenta.simularMeses(24));

        System.out.printf("A 36 meses: $%.2f%n", cuenta.simularMeses(36));

        System.out.printf("Saldo despues de simular: $%.2f%n",
                cuenta.getSaldoActual());

        // Depositar, retirar y aplicar intereses
        cuenta.depositar(100000);
        cuenta.retirar(50000);
        cuenta.aplicarInteresMensual();

        System.out.printf("Saldo actualizado: $%.2f%n", cuenta.getSaldoActual());

        // Probar deposito negativo
        try {

            cuenta.depositar(-10000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar retiro negativo
        try {

            cuenta.retirar(-5000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar numero de meses invalido
        try {

            System.out.println(cuenta.simularMeses(0));

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }
}