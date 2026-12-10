// Clase PromptRecomendacion
final class PromptRecomendacion {

    private String tema;
    private int formato;

    // Constructor parametrizado
    public PromptRecomendacion(String tema, int formato) {
        setTema(tema);
        setFormato(formato);
    }

    public String getTema() {
        return tema;
    }

    public int getFormato() {
        return formato;
    }

    // Modificar tema
    public void setTema(String tema) {

        if (tema == null || tema.isBlank() || tema.length() > 200) {
            throw new IllegalArgumentException("Tema invalido");
        }

        this.tema = tema;
    }

    // 1 = Videos, 2 = Ejercicios
    public void setFormato(int formato) {

        if (formato < 1 || formato > 2) {
            throw new IllegalArgumentException("Formato invalido");
        }

        this.formato = formato;
    }
}


// Clase MotorRecomendacionIA
final class MotorRecomendacionIA {

    private final PromptRecomendacion prompt;

    public MotorRecomendacionIA(PromptRecomendacion prompt) {

        if (prompt == null) {
            throw new IllegalArgumentException("Prompt invalido");
        }

        this.prompt = prompt;
    }

    // Generar prompt
    public String generarPrompt() {

        if (prompt.getFormato() == 1) {
            return "Recomienda videos sobre " + prompt.getTema();
        }

        return "Recomienda ejercicios sobre " + prompt.getTema();
    }

    // Generar recomendacion
    public String recomendar() {

        if (prompt.getFormato() == 1) {
            return "Mira un video introductorio sobre " + prompt.getTema();
        }

        return "Resuelve ejercicios basicos sobre " + prompt.getTema();
    }

    // Adaptar la recomendacion segun la calificacion
    public void registrarOpinion(int calificacion) {

        if (calificacion < 1 || calificacion > 5) {
            throw new IllegalArgumentException("Calificacion invalida");
        }

        if (calificacion <= 2) {

            if (prompt.getFormato() == 1) {
                prompt.setFormato(2);

            } else {
                prompt.setFormato(1);
            }

            System.out.println("Se cambio el formato de recomendacion");

        } else {

            System.out.println("Se mantiene el formato actual");
        }
    }
}


// Clase principal
public class MainRecomendacionIA {

    public static void main(String[] args) {

        PromptRecomendacion prompt = new PromptRecomendacion("Java", 1);

        MotorRecomendacionIA motor = new MotorRecomendacionIA(prompt);

        System.out.println("Prompt: " + motor.generarPrompt());

        System.out.println(motor.recomendar());

        // Adaptar despues de una opinion negativa
        motor.registrarOpinion(2);

        System.out.println("Prompt: " + motor.generarPrompt());

        System.out.println(motor.recomendar());

        // Mantener el formato si la opinion es buena
        motor.registrarOpinion(5);

        // Probar una calificacion invalida
        try {

            motor.registrarOpinion(6);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar un tema invalido
        try {

            prompt.setTema("");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar formato invalido
        try {

            prompt.setFormato(3);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Recomendacion final: " + motor.recomendar());
    }
}