// Clase TermostatoInvernadero
final class TermostatoInvernadero {

    private final String nombre;
    private double temperaturaActual;
    private double temperaturaDeseada;
    private boolean calefaccion;
    private boolean ventilacion;

    // Constructor parametrizado
    public TermostatoInvernadero(String nombre, double actual, double deseada) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        setTemperaturaActual(actual);
        setTemperaturaDeseada(deseada);
    }

    // Modificar temperatura actual
    public void setTemperaturaActual(double temperatura) {

        if (!(temperatura >= -10 && temperatura <= 60)) {
            throw new IllegalArgumentException("Temperatura actual invalida");
        }

        temperaturaActual = temperatura;
        actualizarEstado();
    }

    // Modificar temperatura deseada
    public void setTemperaturaDeseada(double temperatura) {

        if (!(temperatura >= 15 && temperatura <= 35)) {
            throw new IllegalArgumentException("Temperatura deseada invalida");
        }

        temperaturaDeseada = temperatura;
        actualizarEstado();
    }

    // Control automatico
    private void actualizarEstado() {

        calefaccion = temperaturaActual < temperaturaDeseada;
        ventilacion = temperaturaActual > temperaturaDeseada;
    }

    // Mostrar informacion
    public void mostrarEstado() {

        System.out.println("Invernadero: " + nombre);

        System.out.println("Temperatura actual: " + temperaturaActual + " C");

        System.out.println("Temperatura deseada: " + temperaturaDeseada + " C");

        System.out.println("Calefaccion: " + calefaccion);

        System.out.println("Ventilacion: " + ventilacion);

        System.out.println("--------------------");
    }
}


// Clase principal
public class MainTermostato {

    public static void main(String[] args) {

        // Crear dos termostatos
        TermostatoInvernadero t1 =
                new TermostatoInvernadero("A", 20, 25);

        TermostatoInvernadero t2 =
                new TermostatoInvernadero("B", 30, 25);

        t1.mostrarEstado();
        t2.mostrarEstado();

        // Alcanzar la temperatura deseada
        t1.setTemperaturaActual(25);

        // Probar una temperatura invalida
        try {

            t1.setTemperaturaDeseada(80);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar el estado final
        t1.mostrarEstado();
    }
}