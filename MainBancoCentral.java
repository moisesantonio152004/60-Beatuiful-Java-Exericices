// Interfaz de politica monetaria
interface PoliticaMonetaria {

    double calcularTasa(double tasaActual);
}


// Politica expansiva
class PoliticaExpansiva implements PoliticaMonetaria {

    @Override
    public double calcularTasa(double tasaActual) {

        return tasaActual - 0.5;
    }
}


// Politica contractiva
class PoliticaContractiva implements PoliticaMonetaria {

    @Override
    public double calcularTasa(double tasaActual) {

        return tasaActual + 0.5;
    }
}


// Clase BancoCentralSimulado
final class BancoCentralSimulado {

    private double tasaInteres;

    // Constructor parametrizado
    public BancoCentralSimulado(double tasaInteres) {
        setTasaInteres(tasaInteres);
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    // Modificar tasa con validacion
    public void setTasaInteres(double tasaInteres) {

        if (!(tasaInteres >= 0 && tasaInteres <= 20)) {
            throw new IllegalArgumentException("Tasa de interes invalida");
        }

        this.tasaInteres = tasaInteres;
    }

    // Aplicar una politica monetaria
    public void aplicarPolitica(PoliticaMonetaria politica) {

        if (politica == null) {
            throw new IllegalArgumentException("Politica invalida");
        }

        double nuevaTasa = politica.calcularTasa(tasaInteres);

        setTasaInteres(nuevaTasa);
    }
}


// Clase principal
public class MainBancoCentral {

    public static void main(String[] args) {

        // Crear banco central
        BancoCentralSimulado banco = new BancoCentralSimulado(5);

        // Crear politicas monetarias
        PoliticaMonetaria expansiva = new PoliticaExpansiva();

        PoliticaMonetaria contractiva = new PoliticaContractiva();

        System.out.println("Tasa inicial: "
                + banco.getTasaInteres() + "%");

        // Aplicar politica expansiva
        banco.aplicarPolitica(expansiva);

        System.out.println("Politica expansiva: "
                + banco.getTasaInteres() + "%");

        // Aplicar politica contractiva
        banco.aplicarPolitica(contractiva);

        System.out.println("Politica contractiva: "
                + banco.getTasaInteres() + "%");

        // Probar una tasa invalida
        try {

            banco.setTasaInteres(-5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Tasa conservada: "
                + banco.getTasaInteres() + "%");

        // Probar el limite inferior
        banco.setTasaInteres(0);

        try {

            banco.aplicarPolitica(expansiva);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Tasa final: "
                + banco.getTasaInteres() + "%");
    }
}