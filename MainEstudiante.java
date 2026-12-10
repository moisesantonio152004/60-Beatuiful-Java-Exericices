// Clase Estudiante
final class Estudiante {

    private final String codigo;
    private final String nombre;
    private final String carrera;
    private final double[] notas = {-1, -1, -1, -1};
    private final double[] pesos = {0.20, 0.20, 0.30, 0.30};

    // Constructor con datos basicos
    public Estudiante(String codigo, String nombre, String carrera) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    // Constructor con notas iniciales
    public Estudiante(String codigo, String nombre,
                      String carrera, double[] notasIniciales) {

        this(codigo, nombre, carrera);

        if (notasIniciales.length != 4) {
            throw new IllegalArgumentException("Deben ser 4 notas");
        }

        for (int i = 0; i < notas.length; i++) {
            asignarNota(i, notasIniciales[i]);
        }
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    // Asignar y validar una nota
    public void asignarNota(int posicion, double nota) {

        if (posicion < 0 || posicion >= notas.length) {
            throw new IllegalArgumentException("Posicion invalida");
        }

        if (!(nota >= 0 && nota <= 5)) {
            throw new IllegalArgumentException("Nota invalida");
        }

        notas[posicion] = nota;
    }

    // Calcular promedio ponderado
    public double calcularPromedio() {

        double suma = 0;
        double totalPesos = 0;

        for (int i = 0; i < notas.length; i++) {

            if (notas[i] != -1) {
                suma += notas[i] * pesos[i];
                totalPesos += pesos[i];
            }
        }

        if (totalPesos == 0) {
            return 0;
        }

        return suma / totalPesos;
    }

    // Obtener estado academico
    public String obtenerEstado() {

        double promedio = calcularPromedio();

        if (promedio >= 4.5) {
            return "Promocion";

        } else if (promedio >= 3.0) {
            return "Aprobado";

        } else {
            return "Deficiente";
        }
    }

    // Mostrar las notas
    public void mostrarNotas() {

        for (int i = 0; i < notas.length; i++) {

            if (notas[i] == -1) {
                System.out.println("Nota " + (i + 1) + ": Pendiente");

            } else {
                System.out.println("Nota " + (i + 1) + ": " + notas[i]);
            }
        }
    }
}


// Clase principal
public class MainEstudiante {

    public static void main(String[] args) {

        // Estudiante sin notas iniciales
        Estudiante estudiante1 = new Estudiante("001", "Moises", "ADSO");

        estudiante1.asignarNota(0, 4.0);
        estudiante1.asignarNota(1, 3.5);

        // Estudiantes con notas iniciales
        Estudiante estudiante2 = new Estudiante("002", "Carlos", "ADSO",
                new double[]{5.0, 4.5, 4.8, 4.7});

        Estudiante estudiante3 = new Estudiante("003", "Ana", "ADSO",
                new double[]{2.0, 0.0, 2.5, 3.0});

        // Probar una nota invalida
        try {

            estudiante1.asignarNota(0, 6.0);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Vector de estudiantes
        Estudiante[] estudiantes = {estudiante1, estudiante2, estudiante3};

        // Mostrar boletin academico
        for (Estudiante estudiante : estudiantes) {

            System.out.println("Codigo: " + estudiante.getCodigo());
            System.out.println("Nombre: " + estudiante.getNombre());
            System.out.println("Carrera: " + estudiante.getCarrera());

            estudiante.mostrarNotas();

            System.out.printf("Promedio: %.2f%n",
                    estudiante.calcularPromedio());

            System.out.println("Estado: " + estudiante.obtenerEstado());

            System.out.println("--------------------");
        }
    }
}