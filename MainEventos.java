import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

// Interfaz ActionListener
interface ActionListener {

    void actionPerformed(BotonEvent event);
}


// Clase BotonEvent
class BotonEvent {

    private final Object source;
    private final LocalDateTime timestamp;
    private final String comando;

    public BotonEvent(Object source, String comando) {

        this.source = source;
        this.comando = comando;
        this.timestamp = LocalDateTime.now();
    }

    public Object getSource() {
        return source;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getComando() {
        return comando;
    }
}


// Clase BotonVirtual
class BotonVirtual {

    private final ArrayList<ActionListener> oyentes = new ArrayList<>();

    // Agregar oyentes
    public void addActionListener(ActionListener oyente) {

        if (oyente != null) {
            oyentes.add(oyente);

        } else {
            System.out.println("No se puede agregar un oyente nulo");
        }
    }

    // Simular un clic
    public void hacerClic() {

        BotonEvent evento = new BotonEvent(this, "Guardar");

        for (ActionListener oyente : oyentes) {
            oyente.actionPerformed(evento);
        }
    }
}


// Clase CampoTextoVirtual
class CampoTextoVirtual {

    private final ArrayList<ActionListener> oyentes = new ArrayList<>();

    public void addActionListener(ActionListener oyente) {

        if (oyente != null) {
            oyentes.add(oyente);
        }
    }

    public void cambiarTexto(String texto) {

        BotonEvent evento = new BotonEvent(this, "Texto: " + texto);

        for (ActionListener oyente : oyentes) {
            oyente.actionPerformed(evento);
        }
    }
}


// Oyente para guardar datos
class GuardarDataListener implements ActionListener {

    @Override
    public void actionPerformed(BotonEvent event) {

        System.out.println("Guardando datos: " + event.getComando());
    }
}


// Oyente de auditoria
class AuditoriaListener implements ActionListener {

    @Override
    public void actionPerformed(BotonEvent event) {

        System.out.println("Auditoria: " + event.getComando());

        System.out.println("Fuente: "
                + event.getSource().getClass().getSimpleName());

        System.out.println("Fecha y hora: " + event.getTimestamp());
    }
}


// Clase principal
public class MainEventos {

    public static void main(String[] args) {

        BotonVirtual boton = new BotonVirtual();
        CampoTextoVirtual campo = new CampoTextoVirtual();

        // Registrar oyentes
        boton.addActionListener(new GuardarDataListener());
        boton.addActionListener(new AuditoriaListener());

        // Probar un oyente nulo
        boton.addActionListener(null);

        campo.addActionListener(new AuditoriaListener());

        // Menu interactivo
        try (Scanner entrada = new Scanner(System.in)) {

            String opcion;

            do {

                System.out.println("\n1. Hacer clic en Guardar");
                System.out.println("2. Escribir texto");
                System.out.println("0. Salir");

                System.out.print("Seleccione una opcion: ");
                opcion = entrada.nextLine();

                if (opcion.equals("1")) {

                    boton.hacerClic();

                } else if (opcion.equals("2")) {

                    System.out.print("Ingrese un texto: ");
                    campo.cambiarTexto(entrada.nextLine());

                } else if (!opcion.equals("0")) {

                    System.out.println("Opcion invalida");
                }

            } while (!opcion.equals("0"));
        }
    }
}