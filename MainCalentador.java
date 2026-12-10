// Clase CalentadorAgua
final class CalentadorAgua {

    private int temperatura;
    private boolean encendido;

    // Constructor parametrizado
    public CalentadorAgua(int temperatura) {
        setTemperatura(temperatura);
    }

    public int getTemperatura() {
        return temperatura;
    }

    // Modificar temperatura
    public void setTemperatura(int temperatura) {

        if (temperatura < 10 || temperatura > 60) {
            throw new IllegalArgumentException(
                    "Temperatura fuera del rango");
        }

        this.temperatura = temperatura;
    }

    // Encender calentador
    public void encender() {
        encendido = true;
    }

    // Apagar calentador
    public void apagar() {
        encendido = false;
    }

    // Calentar agua
    public void calentar(int grados) {

        if (!encendido) {
            throw new IllegalStateException(
                    "El calentador esta apagado");
        }

        if (grados <= 0 || grados > 60 - temperatura) {
            throw new IllegalArgumentException(
                    "Aumento de temperatura invalido");
        }

        setTemperatura(temperatura + grados);
    }

    // Mostrar informacion
    public void mostrarEstado() {

        System.out.println("Encendido: " + encendido);

        System.out.println("Temperatura: "
                + getTemperatura() + " C");
    }
}


// Clase principal
public class MainCalentador {

    public static void main(String[] args) {

        // Crear calentador
        CalentadorAgua calentador = new CalentadorAgua(20);

        // Encender y calentar
        calentador.encender();
        calentador.calentar(20);

        calentador.mostrarEstado();

        // Probar temperatura superior al limite
        try {

            calentador.calentar(30);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Apagar calentador
        calentador.apagar();

        // Intentar calentar estando apagado
        try {

            calentador.calentar(5);

        } catch (IllegalStateException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar estado final
        calentador.mostrarEstado();
    }
}