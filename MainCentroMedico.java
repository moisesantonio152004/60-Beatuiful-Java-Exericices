import java.util.ArrayList;

// Clase PacienteCentro
final class PacienteCentro {

    private final String documento;
    private final String nombre;
    private int edad;

    // Constructor
    public PacienteCentro(String documento, String nombre, int edad) {

        if (documento == null || documento.isBlank()
                || nombre == null || nombre.isBlank()) {

            throw new IllegalArgumentException("Datos invalidos");
        }

        this.documento = documento;
        this.nombre = nombre;
        setEdad(edad);
    }

    public String getDocumento() {
        return documento;
    }

    public int getEdad() {
        return edad;
    }

    // Modificar edad con validacion
    public void setEdad(int edad) {

        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Edad invalida");
        }

        this.edad = edad;
    }

    // Mostrar informacion del paciente
    public void mostrarDatos() {

        System.out.println(documento + " - " + nombre
                + " - " + edad + " anios");
    }
}


// Clase CentroMedico
class CentroMedico {

    private final String nombre;
    private final ArrayList<PacienteCentro> pacientes = new ArrayList<>();

    public CentroMedico(String nombre) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre del centro invalido");
        }

        this.nombre = nombre;
    }

    // Registrar pacientes
    public void registrarPaciente(PacienteCentro paciente) {

        if (paciente == null) {
            throw new IllegalArgumentException("Paciente invalido");
        }

        for (PacienteCentro actual : pacientes) {

            if (actual.getDocumento().equals(paciente.getDocumento())) {

                throw new IllegalArgumentException("Paciente ya registrado");
            }
        }

        pacientes.add(paciente);
    }

    // Mostrar pacientes registrados
    public void listarPacientes() {

        System.out.println("Centro medico: " + nombre);

        for (PacienteCentro paciente : pacientes) {

            paciente.mostrarDatos();
        }

        System.out.println("Total de pacientes: " + pacientes.size());
    }
}


// Clase principal
public class MainCentroMedico {

    public static void main(String[] args) {

        CentroMedico centro = new CentroMedico("Salud Integral");

        // Crear pacientes
        PacienteCentro paciente1 =
                new PacienteCentro("001", "Carlos", 25);

        PacienteCentro paciente2 =
                new PacienteCentro("002", "Ana", 30);

        // Registrar pacientes
        centro.registrarPaciente(paciente1);
        centro.registrarPaciente(paciente2);

        // Modificar edad
        paciente1.setEdad(26);

        // Probar una edad invalida
        try {

            paciente1.setEdad(-5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Edad actual: " + paciente1.getEdad());

        // Probar un paciente repetido
        try {

            centro.registrarPaciente(paciente1);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar pacientes
        centro.listarPacientes();
    }
}