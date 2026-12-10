import java.util.Locale;

// Excepcion personalizada
class PromptConfigurationException extends Exception {

    private static final long serialVersionUID = 1L;

    public PromptConfigurationException(String mensaje) {
        super(mensaje);
    }
}


// Clase Prompt
class Prompt {

    private final String instruccion;
    private final String contexto;
    private final String ejemplosZeroFewShot;
    private final double temperatura;

    public Prompt(String instruccion, String contexto,
                  String ejemplosZeroFewShot, double temperatura)
            throws PromptConfigurationException {

        if (temperatura < 0 || temperatura > 1
                || Double.isNaN(temperatura)) {

            throw new PromptConfigurationException("Temperatura invalida");
        }

        this.instruccion = instruccion;
        this.contexto = contexto;
        this.ejemplosZeroFewShot = ejemplosZeroFewShot;
        this.temperatura = temperatura;
    }

    public String getInstruccion() {
        return instruccion;
    }

    public String getContexto() {
        return contexto;
    }

    public String getEjemplosZeroFewShot() {
        return ejemplosZeroFewShot;
    }

    public double getTemperatura() {
        return temperatura;
    }
}


// Interfaz
interface EvaluadorPrompt {

    double evaluarCalidad(Prompt prompt);
}


// Evaluador de codigo Java
class EvaluadorCodigoJava implements EvaluadorPrompt {

    @Override
    public double evaluarCalidad(Prompt prompt) {

        String texto = prompt.getInstruccion().toLowerCase(Locale.ROOT);

        double puntos = 100;

        if (!texto.contains("poo")) {
            puntos -= 20;
        }

        if (!texto.contains("clase")) {
            puntos -= 20;
        }

        if (!texto.contains("excepciones")) {
            puntos -= 20;
        }

        if (!texto.contains("firma")) {
            puntos -= 20;
        }

        if (!texto.contains("tipo")) {
            puntos -= 20;
        }

        return puntos;
    }
}


// Evaluador de analisis de texto
class EvaluadorAnalisisTexto implements EvaluadorPrompt {

    @Override
    public double evaluarCalidad(Prompt prompt) {

        String contexto = prompt.getContexto().toLowerCase(Locale.ROOT);

        double puntos = 0;

        if (!prompt.getInstruccion().trim().isEmpty()) {
            puntos += 25;
        }

        if (!contexto.trim().isEmpty()) {
            puntos += 25;
        }

        if (contexto.contains("restricciones")) {
            puntos += 25;
        }

        if (contexto.contains("formato") || contexto.contains("limite")) {
            puntos += 25;
        }

        return puntos;
    }
}


// Evaluador de clasificacion
class EvaluadorClasificacion implements EvaluadorPrompt {

    @Override
    public double evaluarCalidad(Prompt prompt) {

        String texto = prompt.getInstruccion().toLowerCase(Locale.ROOT);

        double puntos = 0;

        if (texto.contains("clasifica")) {
            puntos += 25;
        }

        if (texto.contains("categorias")) {
            puntos += 25;
        }

        if (!prompt.getContexto().trim().isEmpty()) {
            puntos += 25;
        }

        if (!prompt.getEjemplosZeroFewShot().trim().isEmpty()) {
            puntos += 25;
        }

        return puntos;
    }
}


// Clase AgenteAdaptativo
class AgenteAdaptativo {

    private EvaluadorPrompt evaluador;

    public AgenteAdaptativo(EvaluadorPrompt evaluador) {
        this.evaluador = evaluador;
    }

    public void cambiarEstrategia(EvaluadorPrompt evaluador) {
        this.evaluador = evaluador;
    }

    public double evaluar(Prompt prompt) {
        return evaluador.evaluarCalidad(prompt);
    }
}


// Clase principal
public class MainPrompts {

    public static void main(String[] args) {

        try {

            AgenteAdaptativo agente =
                    new AgenteAdaptativo(new EvaluadorCodigoJava());

            // Prompt inicial
            Prompt inicial = new Prompt(
                    "Crea una clase con POO",
                    "Sistema bancario",
                    "",
                    0.7);

            System.out.println("Prompt inicial: " + agente.evaluar(inicial));

            // Prompt mejorado
            Prompt mejorado = new Prompt(
                    "Crea una clase con POO, excepciones, firmas y tipos de datos: void retirar(double monto)",
                    "Sistema bancario",
                    "Ejemplo: retirar 5000",
                    0.3);

            System.out.println("Prompt mejorado: " + agente.evaluar(mejorado));

            System.out.println("Temperatura: " + mejorado.getTemperatura());

            // Cambiar estrategia a analisis de texto
            agente.cambiarEstrategia(new EvaluadorAnalisisTexto());

            Prompt analisis = new Prompt(
                    "Analiza el texto",
                    "Restricciones: maximo 100 palabras. Formato: resumen",
                    "",
                    0.5);

            System.out.println("Analisis de texto: " + agente.evaluar(analisis));

            // Cambiar estrategia a clasificacion
            agente.cambiarEstrategia(new EvaluadorClasificacion());

            Prompt clasificacion = new Prompt(
                    "Clasifica en categorias positivo y negativo",
                    "Comentarios de clientes",
                    "Buen servicio: positivo",
                    0.2);

            System.out.println("Clasificacion: " + agente.evaluar(clasificacion));

            // Probar temperatura invalida
            Prompt invalido = new Prompt(
                    "Genera codigo",
                    "Java",
                    "",
                    1.5);

            System.out.println(invalido.getTemperatura());

        } catch (PromptConfigurationException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}