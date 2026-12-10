import java.util.ArrayList;

// Clase abstracta
abstract class FiguraGeometrica {

    private final String color;

    public FiguraGeometrica(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract double calcularArea();

    public abstract double calcularPerimetro();
}


// Interfaz
interface Redimensionable {

    void escalar(double factor);
}


// Clase Circulo
class Circulo extends FiguraGeometrica implements Redimensionable {

    private double radio;

    public Circulo(String color, double radio) {
        super(color);
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public void escalar(double factor) {

        if (factor > 0 && Double.isFinite(factor)) {
            radio = radio * factor;
        }
    }
}


// Clase Rectangulo
class Rectangulo extends FiguraGeometrica implements Redimensionable {

    private double base;
    private double altura;

    public Rectangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    @Override
    public void escalar(double factor) {

        if (factor > 0 && Double.isFinite(factor)) {
            base = base * factor;
            altura = altura * factor;
        }
    }
}


// Clase Triangulo
class Triangulo extends FiguraGeometrica implements Redimensionable {

    private double ladoA;
    private double ladoB;
    private double ladoC;

    public Triangulo(String color, double ladoA, double ladoB, double ladoC) {

        super(color);

        if (!esValido(ladoA, ladoB, ladoC)) {
            throw new IllegalArgumentException("Triangulo invalido");
        }

        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    // Validar que el triangulo sea escaleno
    public static boolean esValido(double a, double b, double c) {

        return a > 0 && b > 0 && c > 0
                && a + b > c && a + c > b && b + c > a
                && a != b && a != c && b != c;
    }

    @Override
    public double calcularArea() {

        // Formula de Heron
        double s = calcularPerimetro() / 2;

        return Math.sqrt(s * (s - ladoA) * (s - ladoB) * (s - ladoC));
    }

    @Override
    public double calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    }

    @Override
    public void escalar(double factor) {

        if (factor > 0 && Double.isFinite(factor)) {
            ladoA = ladoA * factor;
            ladoB = ladoB * factor;
            ladoC = ladoC * factor;
        }
    }
}


// Clase principal
public class MainFiguras {

    public static void main(String[] args) {

        // Lista de figuras
        ArrayList<FiguraGeometrica> figuras = new ArrayList<>();

        figuras.add(new Circulo("Rojo", 5));
        figuras.add(new Rectangulo("Azul", 6, 4));

        // Validar antes de crear el triangulo
        if (Triangulo.esValido(3, 4, 5)) {

            figuras.add(new Triangulo("Verde", 3, 4, 5));
        }

        // Recorrer la lista
        for (FiguraGeometrica figura : figuras) {

            System.out.println("Figura: " + figura.getClass().getSimpleName());

            System.out.println("Color: " + figura.getColor());

            System.out.printf("Area: %.2f%n", figura.calcularArea());

            System.out.printf("Perimetro: %.2f%n", figura.calcularPerimetro());

            // Escalar la figura
            if (figura instanceof Redimensionable redimensionable) {

                redimensionable.escalar(2);

                System.out.printf("Area escalada: %.2f%n",
                        figura.calcularArea());

                System.out.printf("Perimetro escalado: %.2f%n",
                        figura.calcularPerimetro());

                // Probar un factor invalido
                redimensionable.escalar(0);

                System.out.printf("Area despues de escala invalida: %.2f%n",
                        figura.calcularArea());
            }

            System.out.println("--------------------");
        }

        // Probar un triangulo invalido
        if (!Triangulo.esValido(2, 3, 6)) {

            System.out.println("Los lados no forman un triangulo valido");
        }
    }
}