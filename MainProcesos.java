// Clase ProcesoTransaccional
class ProcesoTransaccional {

    private final int idProceso;
    private final String nombreProceso;
    private static int contadorGlobalStatic = 0;

    // Constructor
    public ProcesoTransaccional(String nombreProceso) {

        contadorGlobalStatic++;

        this.idProceso = contadorGlobalStatic;
        this.nombreProceso = nombreProceso;
    }

    // Getters
    public int getIdProceso() {
        return idProceso;
    }

    public String getNombreProceso() {
        return nombreProceso;
    }

    // Metodo estatico
    public static int obtenerTotalProcesosCreados() {

        return contadorGlobalStatic;
    }
}


// Clase principal
public class MainProcesos {

    public static void main(String[] args) {

        // Crear procesos
        ProcesoTransaccional proceso1 =
                new ProcesoTransaccional("Compra");

        ProcesoTransaccional proceso2 =
                new ProcesoTransaccional("Venta");

        ProcesoTransaccional proceso3 =
                new ProcesoTransaccional("Transferencia");

        // Vector de procesos
        ProcesoTransaccional[] procesos = {
            proceso1, proceso2, proceso3
        };

        // Mostrar los procesos
        for (ProcesoTransaccional proceso : procesos) {

            System.out.println("ID: " + proceso.getIdProceso());

            System.out.println("Nombre: " + proceso.getNombreProceso());

            System.out.println("--------------------");
        }

        // Consultar el contador estatico
        int total = ProcesoTransaccional.obtenerTotalProcesosCreados();

        System.out.println("Total de procesos creados: " + total);

        // Verificar el contador
        if (total == 3) {

            System.out.println("Contador correcto");
        }
    }
}