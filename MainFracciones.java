// Clase Fraccion
final class Fraccion {

    private int numerador;
    private int denominador;

    // Constructor parametrizado
    public Fraccion(int numerador, int denominador) {
        setValores(numerador, denominador);
    }

    // Metodo mutador con validacion
    public void setValores(int numerador, int denominador) {

        if (denominador == 0) {
            throw new IllegalArgumentException(
                    "El denominador no puede ser cero");
        }

        if (denominador < 0) {
            numerador = Math.negateExact(numerador);
            denominador = Math.negateExact(denominador);
        }

        this.numerador = numerador;
        this.denominador = denominador;
    }

    // Sumar fracciones
    public Fraccion sumar(Fraccion otra) {

        int a = Math.multiplyExact(numerador, otra.denominador);
        int b = Math.multiplyExact(otra.numerador, denominador);
        int d = Math.multiplyExact(denominador, otra.denominador);

        return new Fraccion(Math.addExact(a, b), d).simplificar();
    }

    // Sobrecarga del metodo sumar
    public Fraccion sumar(int entero) {

        return sumar(new Fraccion(entero, 1));
    }

    // Restar fracciones
    public Fraccion restar(Fraccion otra) {

        int a = Math.multiplyExact(numerador, otra.denominador);
        int b = Math.multiplyExact(otra.numerador, denominador);
        int d = Math.multiplyExact(denominador, otra.denominador);

        return new Fraccion(Math.subtractExact(a, b), d).simplificar();
    }

    // Multiplicar fracciones
    public Fraccion multiplicar(Fraccion otra) {

        int n = Math.multiplyExact(numerador, otra.numerador);
        int d = Math.multiplyExact(denominador, otra.denominador);

        return new Fraccion(n, d).simplificar();
    }

    // Dividir fracciones
    public Fraccion dividir(Fraccion otra) {

        if (otra.numerador == 0) {
            throw new IllegalArgumentException(
                    "No se puede dividir entre cero");
        }

        int n = Math.multiplyExact(numerador, otra.denominador);
        int d = Math.multiplyExact(denominador, otra.numerador);

        return new Fraccion(n, d).simplificar();
    }

    // Simplificar una fraccion
    public Fraccion simplificar() {

        int a = numerador;
        int b = denominador;

        while (b != 0) {

            int residuo = a % b;
            a = b;
            b = residuo;
        }

        int mcd = Math.abs(a);

        return new Fraccion(numerador / mcd, denominador / mcd);
    }

    @Override
    public String toString() {

        return numerador + "/" + denominador;
    }
}


// Clase principal
public class MainFracciones {

    public static void main(String[] args) {

        // Crear fracciones
        Fraccion f1 = new Fraccion(1, 2);
        Fraccion f2 = new Fraccion(3, 4);

        // Operaciones matematicas
        System.out.println("Suma: " + f1.sumar(f2));

        System.out.println("Resta: " + f1.restar(f2));

        System.out.println("Multiplicacion: " + f1.multiplicar(f2));

        System.out.println("Division: " + f1.dividir(f2));

        // Probar sobrecarga
        System.out.println("Suma con entero: " + f1.sumar(2));

        // Modificar y simplificar
        f1.setValores(2, 4);

        System.out.println("Simplificacion: " + f1.simplificar());

        // Probar denominador invalido
        try {

            f1.setValores(5, 0);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Fraccion actual: " + f1);

        // Probar division entre cero
        try {

            System.out.println(f1.dividir(new Fraccion(0, 1)));

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }
}