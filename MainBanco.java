// Excepciones personalizadas

class SaldoInsuficienteException extends Exception {

    private static final long serialVersionUID = 1L;

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

class SobregiroExcedidoException extends Exception {

    private static final long serialVersionUID = 1L;

    public SobregiroExcedidoException(String mensaje) {
        super(mensaje);
    }
}


// Clase abstracta

abstract class CuentaBancaria {

    private final String numeroCuenta;
    private double saldo;
    private final String titular;

    public CuentaBancaria(String numeroCuenta, double saldo, String titular) {

        if (saldo < 0 || !Double.isFinite(saldo)) {
            throw new IllegalArgumentException("Saldo inicial invalido");
        }

        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void mostrarDatos() {
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }

    protected void validarMonto(double monto) {

        if (monto <= 0 || !Double.isFinite(monto)) {
            throw new IllegalArgumentException("Monto invalido");
        }
    }

    public abstract void retirar(double monto)
            throws SaldoInsuficienteException, SobregiroExcedidoException;

    public abstract void procesarInteresComision()
            throws SobregiroExcedidoException;
}


// Cuenta de ahorro

class CuentaAhorro extends CuentaBancaria {

    private final double tasaInteres;

    public CuentaAhorro(String numero, double saldo,
                        String titular, double tasaInteres) {

        super(numero, saldo, titular);
        this.tasaInteres = tasaInteres;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {

        validarMonto(monto);

        double total = monto + 2000;

        if (total > getSaldo()) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }

        setSaldo(getSaldo() - total);
    }

    @Override
    public void procesarInteresComision() {

        setSaldo(getSaldo() + getSaldo() * tasaInteres);
    }
}


// Cuenta corriente

class CuentaCorriente extends CuentaBancaria {

    private final double limiteSobregiro;

    public CuentaCorriente(String numero, double saldo,
                           String titular, double limiteSobregiro) {

        super(numero, saldo, titular);

        if (limiteSobregiro < 0 || !Double.isFinite(limiteSobregiro)) {
            throw new IllegalArgumentException("Limite invalido");
        }

        this.limiteSobregiro = limiteSobregiro;
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    @Override
    public void retirar(double monto) throws SobregiroExcedidoException {

        validarMonto(monto);

        double nuevoSaldo = getSaldo() - monto;

        if (nuevoSaldo < -limiteSobregiro) {
            throw new SobregiroExcedidoException("Sobregiro excedido");
        }

        setSaldo(nuevoSaldo);
    }

    @Override
    public void procesarInteresComision() throws SobregiroExcedidoException {

        if (getSaldo() < 0) {

            double comision = -getSaldo() * 0.02;

            retirar(comision);
        }
    }
}


// Cuenta de inversion

class CuentaInversion extends CuentaBancaria {

    private int dias = 0;
    private final int permanenciaMinima = 30;
    private final double volatilidad = 0.03;

    public CuentaInversion(String numero, double saldo, String titular) {

        super(numero, saldo, titular);
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {

        validarMonto(monto);

        double total = monto;

        if (dias < permanenciaMinima) {
            total = monto + monto * 0.05;
        }

        if (total > getSaldo()) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }

        setSaldo(getSaldo() - total);
    }

    @Override
    public void procesarInteresComision() {

        double cambio = (Math.random() * 2 - 1) * volatilidad;

        setSaldo(getSaldo() + getSaldo() * cambio);

        dias++;
    }
}


// Clase principal

public class MainBanco {

    // Metodo para realizar retiros

    private static void retirarDinero(CuentaBancaria cuenta, double monto) {

        System.out.println("Saldo anterior: " + cuenta.getSaldo());

        try {

            cuenta.retirar(monto);

            System.out.println("Retiro realizado");

        } catch (SaldoInsuficienteException | SobregiroExcedidoException
                | IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Saldo final: " + cuenta.getSaldo());
    }

    // Procesar todas las cuentas

    private static void procesarCuentas(CuentaBancaria[] cuentas) {

        for (CuentaBancaria cuenta : cuentas) {

            try {

                cuenta.procesarInteresComision();

            } catch (SobregiroExcedidoException e) {

                System.out.println(e.getMessage());
            }

            cuenta.mostrarDatos();
        }
    }

    public static void main(String[] args) {

        // Upcasting

        CuentaBancaria ahorro =
                new CuentaAhorro("001", 500000, "Moises", 0.01);

        CuentaBancaria corriente =
                new CuentaCorriente("002", 300000, "Carlos", 200000);

        CuentaBancaria inversion =
                new CuentaInversion("003", 1000000, "Andres");

        // Vector de cuentas

        CuentaBancaria[] cuentas = {ahorro, corriente, inversion};

        // Retiros

        retirarDinero(ahorro, 100000);
        retirarDinero(corriente, 400000);
        retirarDinero(inversion, 200000);

        // Probar las excepciones

        retirarDinero(ahorro, 900000);
        retirarDinero(corriente, 500000);

        // Probar saldo inicial negativo

        try {

            CuentaBancaria invalida =
                    new CuentaAhorro("004", -50000, "Pedro", 0.01);

            invalida.mostrarDatos();

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Polimorfismo

        procesarCuentas(cuentas);

        // Downcasting con instanceof

        if (corriente instanceof CuentaCorriente cc) {

            System.out.println("Limite de sobregiro: "
                    + cc.getLimiteSobregiro());
        }
    }
}