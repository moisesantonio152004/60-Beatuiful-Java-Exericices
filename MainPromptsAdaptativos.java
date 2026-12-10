// Interfaz
interface EstrategiaAdaptativa {

    String adaptar(String instruccion, String contexto);
}


// Estrategia para generar codigo
class AdaptacionCodigo implements EstrategiaAdaptativa {

    @Override
    public String adaptar(String instruccion, String contexto) {

        return instruccion + ". Contexto: " + contexto
                + ". Usa Java y explica el codigo con ejemplos.";
    }
}


// Estrategia para generar texto
class AdaptacionTexto implements EstrategiaAdaptativa {

    @Override
    public String adaptar(String instruccion, String contexto) {

        return instruccion + ". Contexto: " + contexto
                + ". Responde de forma clara y breve.";
    }
}


// Clase PromptAdaptativo
final class PromptAdaptativo {

    private String instruccion;
    private String contexto;
    private double temperatura;

    // Constructor
    public PromptAdaptativo(String instruccion, String contexto,
                            double temperatura) {

        setInstruccion(instruccion);
        setContexto(contexto);
        setTemperatura(temperatura);
    }

    // Getters
    public String getInstruccion() {
        return instruccion;
    }

    public String getContexto() {
        return contexto;
    }

    public double getTemperatura() {
        return temperatura;
    }

    // Setters con validaciones
    public void setInstruccion(String instruccion) {

        if (instruccion == null || instruccion.isBlank()) {
            throw new IllegalArgumentException("Instruccion invalida");
        }

        this.instruccion = instruccion;
    }

    public void setContexto(String contexto) {

        if (contexto == null || contexto.isBlank()) {
            throw new IllegalArgumentException("Contexto invalido");
        }

        this.contexto = contexto;
    }

    public void setTemperatura(double temperatura) {

        if (!(temperatura >= 0 && temperatura <= 1)) {
            throw new IllegalArgumentException("Temperatura invalida");
        }

        this.temperatura = temperatura;
    }
}


// Clase FrameworkPrompts
final class FrameworkPrompts {

    private EstrategiaAdaptativa estrategia;

    public FrameworkPrompts(EstrategiaAdaptativa estrategia) {
        cambiarEstrategia(estrategia);
    }

    // Cambiar estrategia
    public void cambiarEstrategia(EstrategiaAdaptativa estrategia) {

        if (estrategia == null) {
            throw new IllegalArgumentException("Estrategia invalida");
        }

        this.estrategia = estrategia;
    }

    // Adaptar el prompt
    public String adaptarPrompt(PromptAdaptativo prompt) {

        return estrategia.adaptar(prompt.getInstruccion(),
                prompt.getContexto());
    }
}


// Clase principal
public class MainPromptsAdaptativos {

    public static void main(String[] args) {

        PromptAdaptativo prompt = new PromptAdaptativo(
                "Explica la herencia",
                "Programacion orientada a objetos", 0.5);

        FrameworkPrompts framework =
                new FrameworkPrompts(new AdaptacionCodigo());

        // Adaptar prompt para codigo
        System.out.println("Prompt de codigo: "
                + framework.adaptarPrompt(prompt));

        // Cambiar estrategia
        framework.cambiarEstrategia(new AdaptacionTexto());

        prompt.setInstruccion("Resume la herencia");

        System.out.println("Prompt de texto: "
                + framework.adaptarPrompt(prompt));

        // Cambiar temperatura
        prompt.setTemperatura(0.3);

        // Probar temperatura invalida
        try {

            prompt.setTemperatura(1.5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Temperatura actual: "
                + prompt.getTemperatura());

        // Probar instruccion invalida
        try {

            prompt.setInstruccion("");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Instruccion actual: "
                + prompt.getInstruccion());
    }
}