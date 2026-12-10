// Clase CronometroLap
final class CronometroLap {

    private final int[] vueltas;
    private int cantidadVueltas;
    private int tiempoTotal;
    private int ultimoRegistro;
    private boolean activo;

    // Constructor parametrizado
    public CronometroLap(int capacidad) {

        if (capacidad < 1 || capacidad > 100) {
            throw new IllegalArgumentException("Capacidad invalida");
        }

        vueltas = new int[capacidad];
    }

    // Iniciar cronometro
    public void iniciar() {
        activo = true;
    }

    // Detener cronometro
    public void detener() {
        activo = false;
    }

    // Aumentar el tiempo
    public void avanzarTiempo(int segundos) {

        if (!activo) {
            throw new IllegalStateException("Cronometro detenido");
        }

        if (segundos <= 0 || segundos > 86400 - tiempoTotal) {
            throw new IllegalArgumentException("Tiempo invalido");
        }

        tiempoTotal += segundos;
    }

    // Registrar una vuelta
    public void registrarVuelta() {

        if (!activo) {
            throw new IllegalStateException("Cronometro detenido");
        }

        if (cantidadVueltas == vueltas.length) {
            throw new IllegalStateException("Limite de vueltas alcanzado");
        }

        if (tiempoTotal == ultimoRegistro) {
            throw new IllegalStateException(
                    "La vuelta debe tener tiempo positivo");
        }

        vueltas[cantidadVueltas] = tiempoTotal - ultimoRegistro;

        cantidadVueltas++;

        ultimoRegistro = tiempoTotal;
    }

    // Mostrar las vueltas
    public void mostrarVueltas() {

        for (int i = 0; i < cantidadVueltas; i++) {

            System.out.println("Vuelta " + (i + 1) + ": "
                    + vueltas[i] + " segundos");
        }

        System.out.println("Tiempo total: " + tiempoTotal + " segundos");
    }
}


// Clase principal
public class MainCronometroLap {

    public static void main(String[] args) {

        CronometroLap cronometro = new CronometroLap(2);

        // Iniciar cronometro
        cronometro.iniciar();

        // Primera vuelta
        cronometro.avanzarTiempo(45);
        cronometro.registrarVuelta();

        // Segunda vuelta
        cronometro.avanzarTiempo(50);
        cronometro.registrarVuelta();

        // Probar tiempo invalido
        try {

            cronometro.avanzarTiempo(-10);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar limite de vueltas
        try {

            cronometro.registrarVuelta();

        } catch (IllegalStateException e) {

            System.out.println(e.getMessage());
        }

        // Detener cronometro
        cronometro.detener();

        // Intentar registrar una vuelta estando detenido
        try {

            cronometro.registrarVuelta();

        } catch (IllegalStateException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar resultados
        cronometro.mostrarVueltas();
    }
}