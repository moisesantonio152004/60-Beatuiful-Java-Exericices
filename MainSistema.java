import java.util.ArrayList;

// Excepcion personalizada
class MemoriaInsuficienteException extends Exception {

    private static final long serialVersionUID = 1L;

    public MemoriaInsuficienteException(String mensaje) {
        super(mensaje);
    }
}


// Clase abstracta Proceso
abstract class Proceso {

    private final int pid;
    private final String nombre;
    private int memoriaRequeridaMB;
    private final int prioridad;

    public Proceso(int pid, String nombre, int memoriaRequeridaMB,
                   int prioridad) {

        if (memoriaRequeridaMB <= 0 || prioridad <= 0) {
            throw new IllegalArgumentException("Datos del proceso invalidos");
        }

        this.pid = pid;
        this.nombre = nombre;
        this.memoriaRequeridaMB = memoriaRequeridaMB;
        this.prioridad = prioridad;
    }

    public int getPid() {
        return pid;
    }

    public String getNombre() {
        return nombre;
    }

    public int getMemoriaRequeridaMB() {
        return memoriaRequeridaMB;
    }

    protected void setMemoriaRequeridaMB(int memoria) {
        memoriaRequeridaMB = memoria;
    }

    public void ejecutarCPU() {
        System.out.println(nombre + ": " + prioridad + " ms de CPU");
    }

    public abstract boolean puedeTerminar();
}


// Clase ProcesoSistema
final class ProcesoSistema extends Proceso {

    private final boolean accesoKernel = true;

    public ProcesoSistema(int pid, String nombre, int memoria, int prioridad) {
        super(pid, nombre, memoria, prioridad);
    }

    @Override
    public boolean puedeTerminar() {
        return !accesoKernel;
    }
}


// Clase ProcesoUsuario
final class ProcesoUsuario extends Proceso {

    public ProcesoUsuario(int pid, String nombre, int memoria, int prioridad) {
        super(pid, nombre, memoria, prioridad);
    }

    public void aumentarMemoria(int cantidad) {
        setMemoriaRequeridaMB(getMemoriaRequeridaMB() + cantidad);
    }

    @Override
    public boolean puedeTerminar() {
        return true;
    }
}


// Clase GestorMemoria
class GestorMemoria {

    private final int limiteRAM = 8192;
    private final ArrayList<Proceso> procesos = new ArrayList<>();

    // Calcular memoria utilizada
    public int memoriaUsada() {

        int total = 0;

        for (Proceso proceso : procesos) {
            total += proceso.getMemoriaRequeridaMB();
        }

        return total;
    }

    // Cargar un proceso
    public void cargarProceso(Proceso proceso)
            throws MemoriaInsuficienteException {

        if (proceso.getMemoriaRequeridaMB() > limiteRAM - memoriaUsada()) {

            throw new MemoriaInsuficienteException(
                    "No hay RAM para " + proceso.getNombre());
        }

        procesos.add(proceso);

        System.out.println("Proceso cargado: " + proceso.getNombre());
    }

    // Ampliar memoria de un proceso de usuario
    public void ampliarMemoria(int pid, int cantidad)
            throws MemoriaInsuficienteException {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        for (Proceso proceso : procesos) {

            if (proceso.getPid() == pid) {

                if (proceso instanceof ProcesoUsuario usuario) {

                    if (cantidad > limiteRAM - memoriaUsada()) {

                        throw new MemoriaInsuficienteException(
                                "No hay RAM para ampliar el proceso");
                    }

                    usuario.aumentarMemoria(cantidad);

                    System.out.println("Memoria ampliada: "
                            + proceso.getNombre());

                } else {

                    System.out.println("La memoria del sistema es fija");
                }

                return;
            }
        }

        System.out.println("Proceso no encontrado");
    }

    // Terminar un proceso
    public void terminarProceso(int pid) {

        for (int i = 0; i < procesos.size(); i++) {

            Proceso proceso = procesos.get(i);

            if (proceso.getPid() == pid) {

                if (proceso.puedeTerminar()) {

                    procesos.remove(i);

                    System.out.println("Proceso terminado: "
                            + proceso.getNombre());

                } else {

                    System.out.println(
                            "No se puede terminar un proceso del sistema");
                }

                return;
            }
        }

        System.out.println("Proceso no encontrado");
    }

    // Simular tiempo de CPU
    public void simularCPU() {

        for (Proceso proceso : procesos) {
            proceso.ejecutarCPU();
        }
    }

    // Mostrar memoria
    public void mostrarMemoria() {

        System.out.println("RAM usada: " + memoriaUsada() + " MB");

        System.out.println("RAM libre: "
                + (limiteRAM - memoriaUsada()) + " MB");
    }
}


// Clase principal
public class MainSistema {

    public static void main(String[] args) {

        GestorMemoria gestor = new GestorMemoria();

        // Upcasting
        Proceso sistema = new ProcesoSistema(1, "Kernel", 2048, 5);

        Proceso usuario = new ProcesoUsuario(2, "Navegador", 1024, 2);

        try {

            gestor.cargarProceso(sistema);
            gestor.cargarProceso(usuario);

            // Probar memoria dinamica y fija
            gestor.ampliarMemoria(2, 1024);
            gestor.ampliarMemoria(1, 512);

            // Cargar procesos hasta agotar la memoria
            for (int i = 3; i <= 10; i++) {

                Proceso proceso = new ProcesoUsuario(
                        i, "Proceso " + i, 2048, 1);

                gestor.cargarProceso(proceso);
            }

        } catch (MemoriaInsuficienteException e) {

            System.out.println("Error: " + e.getMessage());
        }

        gestor.mostrarMemoria();

        // Simular CPU
        gestor.simularCPU();

        // Intentar terminar un proceso del sistema
        gestor.terminarProceso(1);

        // Terminar un proceso de usuario
        gestor.terminarProceso(2);

        gestor.mostrarMemoria();
    }
}