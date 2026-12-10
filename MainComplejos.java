final class NumeroComplejo {

    private final double real;
    private final double imaginario;

    public NumeroComplejo(double real, double imaginario) {
        this.real = real;
        this.imaginario = imaginario;
    }

    public NumeroComplejo(double real) {
        this(real, 0);
    }

    public NumeroComplejo() {
        this(0, 0);
    }

    public NumeroComplejo sumar(NumeroComplejo otro) {
        return new NumeroComplejo(real + otro.real,
                imaginario + otro.imaginario);
    }

    public NumeroComplejo restar(NumeroComplejo otro) {
        return new NumeroComplejo(real - otro.real,
                imaginario - otro.imaginario);
    }

    public NumeroComplejo multiplicar(NumeroComplejo otro) {
        double r = real * otro.real - imaginario * otro.imaginario;
        double i = real * otro.imaginario + imaginario * otro.real;

        return new NumeroComplejo(r, i);
    }

    public double calcularModulo() {
        return Math.sqrt(real * real + imaginario * imaginario);
    }

    @Override
    public String toString() {

        if (imaginario < 0) {
            return real + " - " + Math.abs(imaginario) + "i";
        }

        return real + " + " + imaginario + "i";
    }
}

public class MainComplejos {

    public static void main(String[] args) {

        NumeroComplejo n1 = new NumeroComplejo(3, 4);
        NumeroComplejo n2 = new NumeroComplejo(2, -1);
        NumeroComplejo n3 = new NumeroComplejo(5);
        NumeroComplejo n4 = new NumeroComplejo();

        System.out.println("Numero 1: " + n1);
        System.out.println("Numero 2: " + n2);
        System.out.println("Numero 3: " + n3);
        System.out.println("Numero 4: " + n4);

        System.out.println("Suma: " + n1.sumar(n2));
        System.out.println("Resta: " + n1.restar(n2));
        System.out.println("Multiplicacion: " + n1.multiplicar(n2));
        System.out.println("Modulo: " + n1.calcularModulo());

        System.out.println("Operaciones encadenadas: "
                + n1.sumar(n2).multiplicar(n3));

        // Verificar que los numeros originales no cambiaron
        System.out.println("Numero 1 original: " + n1);
        System.out.println("Numero 2 original: " + n2);
    }
}