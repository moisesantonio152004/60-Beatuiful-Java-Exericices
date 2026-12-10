import java.util.Locale;

// Interfaz
interface EstrategiaCalificacion {

    int calificar(PromptCalificable prompt);
}


// Clase PromptCalificable
final class PromptCalificable {

    private String instruccion;
    private String contexto;

    // Constructor
    public PromptCalificable(String instruccion, String contexto) {

        setInstruccion(instruccion);
        setContexto(contexto);
    }

    public String getInstruccion() {
        return instruccion;
    }

    public String getContexto() {
        return contexto;
    }

    // Setters con validacion
    public void setInstruccion(String instruccion) {

        if (instruccion == null || instruccion.isBlank()) {
            throw new IllegalArgumentException("Instruccion invalida");
        }

        this.instruccion = instruccion;
    }

    public void setContexto(String contexto) {

        if (contexto == null) {
            throw new IllegalArgumentException("Contexto invalido");
        }

        this.contexto = contexto;
    }
}


// Estrategia de calificacion por claridad
class CalificacionClaridad implements EstrategiaCalificacion {

    @Override
    public int calificar(PromptCalificable prompt) {

        int puntos = 0;

        if (prompt.getInstruccion().length() >= 20) {
            puntos += 50;
        }

        if (!prompt.getContexto().isBlank()) {
            puntos += 50;
        }

        return puntos;
    }
}


// Estrategia de calificacion POO
class CalificacionPOO implements EstrategiaCalificacion {

    @Override
    public int calificar(PromptCalificable prompt) {

        String texto = prompt.getInstruccion().toLowerCase(Locale.ROOT);

        int puntos = 0;

        if (texto.contains("clase")) {
            puntos += 25;
        }

        if (texto.contains("atributo")) {
            puntos += 25;
        }

        if (texto.contains("metodo")) {
            puntos += 25;
        }

        if (texto.contains("constructor")) {
            puntos += 25;
        }

        return puntos;
    }
}


// Clase CalificadorPromptsPOO
final class CalificadorPromptsPOO {

    private EstrategiaCalificacion estrategia;

    public CalificadorPromptsPOO(EstrategiaCalificacion estrategia) {
        cambiarEstrategia(estrategia);
    }

    // Cambiar estrategia
    public void cambiarEstrategia(EstrategiaCalificacion estrategia) {

        if (estrategia == null) {
            throw new IllegalArgumentException("Estrategia invalida");
        }

        this.estrategia = estrategia;
    }

    // Evaluar el prompt
    public int evaluar(PromptCalificable prompt) {

        if (prompt == null) {
            throw new IllegalArgumentException("Prompt invalido");
        }

        int nota = estrategia.calificar(prompt);

        if (nota < 0 || nota > 100) {
            throw new IllegalArgumentException("Calificacion invalida");
        }

        return nota;
    }
}


// Clase principal
public class MainCalificacionPrompts {

    public static void main(String[] args) {

        // Crear prompt
        PromptCalificable prompt =
                new PromptCalificable("Crea una clase", "");

        CalificadorPromptsPOO calificador =
                new CalificadorPromptsPOO(new CalificacionClaridad());

        System.out.println("Claridad inicial: "
                + calificador.evaluar(prompt));

        // Mejorar el prompt
        prompt.setContexto("Sistema bancario");

        prompt.setInstruccion(
                "Crea una clase con atributos, metodos y constructor");

        System.out.println("Claridad mejorada: "
                + calificador.evaluar(prompt));

        // Cambiar estrategia
        calificador.cambiarEstrategia(new CalificacionPOO());

        System.out.println("Calificacion POO: "
                + calificador.evaluar(prompt));

        // Probar instruccion invalida
        try {

            prompt.setInstruccion("");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar estrategia invalida
        try {

            calificador.cambiarEstrategia(null);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Calificacion final: "
                + calificador.evaluar(prompt));
    }
}