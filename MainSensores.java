// Clase SensorIoT
final class SensorIoT {

    private final String nombre;
    private double temperatura;
    private static int totalFallos;

    // Constructor parametrizado
    public SensorIoT(String nombre, double temperatura) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        setTemperatura(temperatura);
    }

    public String getNombre() {
        return nombre;
    }

    public double getTemperatura() {
        return temperatura;
    }

    // Modificar temperatura
    public void setTemperatura(double temperatura) {

        if (!(temperatura >= -40 && temperatura <= 125)) {

            totalFallos++;

            throw new IllegalArgumentException(
                    "Temperatura fuera del rango");
        }

        this.temperatura = temperatura;
    }

    // Metodo estatico
    public static int obtenerTotalFallos() {
        return totalFallos;
    }
}


// Clase MonitorSensores
class MonitorSensores {

    private final SensorIoT[] sensores;

    public MonitorSensores(SensorIoT[] sensores) {

        if (sensores == null || sensores.length == 0) {
            throw new IllegalArgumentException("No hay sensores");
        }

        for (SensorIoT sensor : sensores) {

            if (sensor == null) {
                throw new IllegalArgumentException("Sensor invalido");
            }
        }

        this.sensores = sensores.clone();
    }

    // Actualizar lecturas
    public void actualizarLecturas(double[] lecturas) {

        if (lecturas == null || lecturas.length != sensores.length) {
            throw new IllegalArgumentException("Cantidad de lecturas invalida");
        }

        for (int i = 0; i < sensores.length; i++) {

            SensorIoT sensor = sensores[i];

            try {

                sensor.setTemperatura(lecturas[i]);

                System.out.println(sensor.getNombre()
                        + ": Lectura correcta");

            } catch (IllegalArgumentException e) {

                System.out.println(sensor.getNombre()
                        + ": " + e.getMessage());

                System.out.println("Se conserva la lectura anterior");
            }
        }
    }

    // Mostrar lecturas de los sensores
    public void mostrarLecturas() {

        for (SensorIoT sensor : sensores) {

            System.out.println(sensor.getNombre() + ": "
                    + sensor.getTemperatura() + " C");
        }

        System.out.println("Total de fallos: "
                + SensorIoT.obtenerTotalFallos());
    }
}


// Clase principal
public class MainSensores {

    public static void main(String[] args) {

        // Crear sensores
        SensorIoT[] sensores = {

            new SensorIoT("Sensor 1", 25),
            new SensorIoT("Sensor 2", 30),
            new SensorIoT("Sensor 3", 20)
        };

        MonitorSensores monitor = new MonitorSensores(sensores);

        // Primera prueba
        System.out.println("Primera lectura:");

        monitor.actualizarLecturas(new double[]{28, 150, 22});

        monitor.mostrarLecturas();

        // Segunda prueba
        System.out.println("Segunda lectura:");

        monitor.actualizarLecturas(new double[]{29, 32, -50});

        monitor.mostrarLecturas();
    }
}