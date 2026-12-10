import java.time.LocalDate;

// Clase Tarea
class Tarea {

    private final int id;
    private final String titulo;
    private final String descripcion;
    private final int prioridad;
    private String estado;
    private final LocalDate fechaLimite;

    public Tarea(int id, String titulo, String descripcion,
                 int prioridad, LocalDate fechaLimite) {

        if (prioridad < 1 || prioridad > 3) {
            throw new IllegalArgumentException("Prioridad invalida");
        }

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fechaLimite = fechaLimite;
        this.estado = "Pendiente";
    }

    public int getId() {
        return id;
    }

    public int getPrioridad() {
        return prioridad;
    }

    // Cambiar estado
    public void iniciar() {

        if (estado.equals("Pendiente")) {
            estado = "En proceso";
        }
    }

    public void completar() {
        estado = "Completada";
    }

    // Mostrar informacion de la tarea
    public void mostrarDatos() {

        String nivel = "Baja";

        if (prioridad == 1) {
            nivel = "Alta";

        } else if (prioridad == 2) {
            nivel = "Media";
        }

        System.out.println(id + " - " + titulo);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Prioridad: " + nivel);
        System.out.println("Estado: " + estado);
        System.out.println("Fecha limite: " + fechaLimite);

        if (!estado.equals("Completada")
                && fechaLimite.isBefore(LocalDate.now())) {

            System.out.println("Tarea vencida");
        }

        System.out.println("--------------------");
    }
}


// Clase Agenda
class Agenda {

    private final Tarea[] tareas = new Tarea[100];
    private int cantidad;

    // Agregar una tarea
    public void agregarTarea(Tarea tarea) {

        if (cantidad == tareas.length) {

            System.out.println("La agenda esta llena");
            return;
        }

        tareas[cantidad] = tarea;
        cantidad++;
    }

    // Iniciar una tarea
    public void iniciarTarea(int id) {

        for (int i = 0; i < cantidad; i++) {

            if (tareas[i].getId() == id) {

                tareas[i].iniciar();
                return;
            }
        }

        System.out.println("Tarea no encontrada");
    }

    // Completar una tarea
    public void completarTarea(int id) {

        for (int i = 0; i < cantidad; i++) {

            if (tareas[i].getId() == id) {

                tareas[i].completar();
                return;
            }
        }

        System.out.println("Tarea no encontrada");
    }

    // Listar todas las tareas
    public void listarTareas() {

        for (int i = 0; i < cantidad; i++) {

            tareas[i].mostrarDatos();
        }
    }

    // Filtrar tareas por prioridad
    public Tarea[] obtenerTareasPorPrioridad(int prioridad) {

        int coincidencias = 0;

        for (int i = 0; i < cantidad; i++) {

            if (tareas[i].getPrioridad() == prioridad) {
                coincidencias++;
            }
        }

        Tarea[] resultado = new Tarea[coincidencias];

        int posicion = 0;

        for (int i = 0; i < cantidad; i++) {

            if (tareas[i].getPrioridad() == prioridad) {

                resultado[posicion] = tareas[i];
                posicion++;
            }
        }

        return resultado;
    }
}


// Clase principal
public class MainAgenda {

    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        LocalDate hoy = LocalDate.now();

        // Agregar tareas
        agenda.agregarTarea(new Tarea(1, "Estudiar Java",
                "Repasar POO", 1, hoy.plusDays(2)));

        agenda.agregarTarea(new Tarea(2, "Hacer actividad",
                "Terminar el taller", 2, hoy.plusDays(3)));

        agenda.agregarTarea(new Tarea(3, "Organizar escritorio",
                "Ordenar archivos", 3, hoy.plusDays(5)));

        // Cambiar estados
        agenda.completarTarea(1);

        agenda.iniciarTarea(2);

        // Mostrar todas las tareas
        System.out.println("TODAS LAS TAREAS");

        agenda.listarTareas();

        // Filtrar por prioridad alta
        System.out.println("TAREAS DE PRIORIDAD ALTA");

        Tarea[] altas = agenda.obtenerTareasPorPrioridad(1);

        for (Tarea tarea : altas) {

            tarea.mostrarDatos();
        }
    }
}