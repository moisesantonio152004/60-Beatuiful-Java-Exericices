import java.util.ArrayList;

// Interfaz
interface CalificableEducativa {

    double calcularNota();
}


// Clase abstracta
abstract class EvaluacionEducativa implements CalificableEducativa {

    private final String titulo;

    public EvaluacionEducativa(String titulo) {

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Titulo invalido");
        }

        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public abstract double calcularNota();
}


// Clase ExamenEducativo
final class ExamenEducativo extends EvaluacionEducativa {

    private final int totalPreguntas;
    private int aciertos;

    public ExamenEducativo(String titulo, int totalPreguntas, int aciertos) {

        super(titulo);

        if (totalPreguntas <= 0) {
            throw new IllegalArgumentException("Cantidad de preguntas invalida");
        }

        this.totalPreguntas = totalPreguntas;
        setAciertos(aciertos);
    }

    // Modificar aciertos
    public void setAciertos(int aciertos) {

        if (aciertos < 0 || aciertos > totalPreguntas) {
            throw new IllegalArgumentException("Cantidad de aciertos invalida");
        }

        this.aciertos = aciertos;
    }

    @Override
    public double calcularNota() {
        return aciertos * 5.0 / totalPreguntas;
    }
}


// Clase TrabajoEducativo
final class TrabajoEducativo extends EvaluacionEducativa {

    private double nota;

    public TrabajoEducativo(String titulo, double nota) {

        super(titulo);
        setNota(nota);
    }

    // Modificar nota
    public void setNota(double nota) {

        if (!(nota >= 0 && nota <= 5)) {
            throw new IllegalArgumentException("Nota invalida");
        }

        this.nota = nota;
    }

    @Override
    public double calcularNota() {
        return nota;
    }
}


// Clase PlataformaEvaluaciones
class PlataformaEvaluaciones {

    private final ArrayList<EvaluacionEducativa> evaluaciones = new ArrayList<>();

    // Agregar evaluaciones
    public void agregarEvaluacion(EvaluacionEducativa evaluacion) {

        if (evaluacion == null) {
            throw new IllegalArgumentException("Evaluacion invalida");
        }

        evaluaciones.add(evaluacion);
    }

    // Mostrar resultados
    public void mostrarResultados() {

        for (EvaluacionEducativa evaluacion : evaluaciones) {

            double nota = evaluacion.calcularNota();

            System.out.println(evaluacion.getTitulo() + ": " + nota);

            if (nota >= 3) {

                System.out.println("Aprobado");

            } else {

                System.out.println("Reprobado");
            }
        }
    }
}


// Clase principal
public class MainEvaluaciones {

    public static void main(String[] args) {

        PlataformaEvaluaciones plataforma = new PlataformaEvaluaciones();

        // Crear evaluaciones
        ExamenEducativo examen =
                new ExamenEducativo("Examen Java", 10, 6);

        TrabajoEducativo trabajo =
                new TrabajoEducativo("Trabajo POO", 2.5);

        // Agregar evaluaciones
        plataforma.agregarEvaluacion(examen);
        plataforma.agregarEvaluacion(trabajo);

        // Modificar calificaciones
        examen.setAciertos(8);
        trabajo.setNota(2.8);

        // Probar cantidad de aciertos invalida
        try {

            examen.setAciertos(12);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar nota invalida
        try {

            trabajo.setNota(6);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar resultados
        plataforma.mostrarResultados();
    }
}