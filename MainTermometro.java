// Clase TermometroDigital
final class TermometroDigital {

    private double temperatura;

    // Constructor parametrizado
    public TermometroDigital(double temperatura) {
        setTemperatura(temperatura);
    }

    // Getter
    public double getTemperatura() {
        return temperatura;
    }

    // Setter con validacion
    public void setTemperatura(double temperatura) {

        if (!(temperatura >= -40 && temperatura <= 125)) {
            throw new IllegalArgumentException("Temperatura fuera del rango");
        }

        this.temperatura = temperatura;
    }

    // Aumentar temperatura
    public void aumentarTemperatura(double cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        setTemperatura(temperatura + cantidad);
    }

    // Disminuir temperatura
    public void disminuirTemperatura(double cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        setTemperatura(temperatura - cantidad);
    }
}


// Clase principal
public class MainTermometro {

    public static void main(String[] args) {

        TermometroDigital termometro = new TermometroDigital(25);

        System.out.println("Temperatura inicial: "
                + termometro.getTemperatura());

        // Aumentar temperatura
        termometro.aumentarTemperatura(5);

        System.out.println("Temperatura aumentada: "
                + termometro.getTemperatura());

        // Disminuir temperatura
        termometro.disminuirTemperatura(10);

        System.out.println("Temperatura disminuida: "
                + termometro.getTemperatura());

        // Probar temperatura invalida
        try {

            termometro.setTemperatura(150);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que la temperatura no cambio
        System.out.println("Temperatura actual: "
                + termometro.getTemperatura());

        // Probar los limites permitidos
        termometro.setTemperatura(-40);

        System.out.println("Limite minimo: "
                + termometro.getTemperatura());

        termometro.setTemperatura(125);

        System.out.println("Limite maximo: "
                + termometro.getTemperatura());

        // Probar constructor con temperatura invalida
        try {

            TermometroDigital invalido = new TermometroDigital(-50);

            System.out.println(invalido.getTemperatura());

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }
}