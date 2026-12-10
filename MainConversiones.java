// Clase de utilidad
final class ConvertidorUnidades {

    // Constantes
    public static final double CERO_CELSIUS = -273.15;
    public static final double CERO_FAHRENHEIT = -459.67;
    public static final double METROS_POR_MILLA = 1609.344;
    public static final double METROS_POR_PIE = 0.3048;
    public static final double KILOS_POR_LIBRA = 0.45359237;

    // Constructor privado
    private ConvertidorUnidades() {
    }

    // Validar temperatura
    private static void validarTemperatura(double valor, double minimo) {

        if (!Double.isFinite(valor) || valor < minimo) {
            throw new IllegalArgumentException("Temperatura invalida");
        }
    }

    // Conversiones de temperatura
    public static double celsiusAFahrenheit(double c) {

        validarTemperatura(c, CERO_CELSIUS);

        return c * 9 / 5 + 32;
    }

    public static double fahrenheitACelsius(double f) {

        return fahrenheitAKelvin(f) + CERO_CELSIUS;
    }

    public static double celsiusAKelvin(double c) {

        validarTemperatura(c, CERO_CELSIUS);

        return c - CERO_CELSIUS;
    }

    public static double kelvinACelsius(double k) {

        validarTemperatura(k, 0);

        return k + CERO_CELSIUS;
    }

    public static double fahrenheitAKelvin(double f) {

        validarTemperatura(f, CERO_FAHRENHEIT);

        return (f - CERO_FAHRENHEIT) * 5 / 9;
    }

    public static double kelvinAFahrenheit(double k) {

        validarTemperatura(k, 0);

        return k * 9 / 5 + CERO_FAHRENHEIT;
    }

    // Conversiones de distancia
    public static double metrosAMillas(double m) {
        return m / METROS_POR_MILLA;
    }

    public static double millasAMetros(double mi) {
        return mi * METROS_POR_MILLA;
    }

    public static double metrosAPies(double m) {
        return m / METROS_POR_PIE;
    }

    public static double piesAMetros(double p) {
        return p * METROS_POR_PIE;
    }

    public static double millasAPies(double mi) {
        return metrosAPies(millasAMetros(mi));
    }

    public static double piesAMillas(double p) {
        return metrosAMillas(piesAMetros(p));
    }

    // Conversiones de masa
    public static double kilogramosALibras(double kg) {
        return kg / KILOS_POR_LIBRA;
    }

    public static double librasAKilogramos(double lb) {
        return lb * KILOS_POR_LIBRA;
    }
}


// Clase principal
public class MainConversiones {

    public static void main(String[] args) {

        System.out.println("TEMPERATURA");

        System.out.printf("25 C a F: %.2f%n",
                ConvertidorUnidades.celsiusAFahrenheit(25));

        System.out.printf("77 F a C: %.2f%n",
                ConvertidorUnidades.fahrenheitACelsius(77));

        System.out.printf("25 C a K: %.2f%n",
                ConvertidorUnidades.celsiusAKelvin(25));

        System.out.printf("298.15 K a C: %.2f%n",
                ConvertidorUnidades.kelvinACelsius(298.15));

        System.out.printf("77 F a K: %.2f%n",
                ConvertidorUnidades.fahrenheitAKelvin(77));

        System.out.printf("298.15 K a F: %.2f%n",
                ConvertidorUnidades.kelvinAFahrenheit(298.15));


        System.out.println("DISTANCIA");

        System.out.printf("1000 metros a millas: %.2f%n",
                ConvertidorUnidades.metrosAMillas(1000));

        System.out.printf("1 milla a metros: %.2f%n",
                ConvertidorUnidades.millasAMetros(1));

        System.out.printf("10 metros a pies: %.2f%n",
                ConvertidorUnidades.metrosAPies(10));

        System.out.printf("10 pies a metros: %.2f%n",
                ConvertidorUnidades.piesAMetros(10));

        System.out.printf("1 milla a pies: %.2f%n",
                ConvertidorUnidades.millasAPies(1));

        System.out.printf("5280 pies a millas: %.2f%n",
                ConvertidorUnidades.piesAMillas(5280));


        System.out.println("MASA");

        System.out.printf("10 kg a libras: %.2f%n",
                ConvertidorUnidades.kilogramosALibras(10));

        System.out.printf("10 libras a kg: %.2f%n",
                ConvertidorUnidades.librasAKilogramos(10));


        // Probar una temperatura invalida
        try {

            System.out.println(
                    ConvertidorUnidades.celsiusAKelvin(-300));

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}