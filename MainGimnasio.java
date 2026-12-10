import java.util.ArrayList;

// Clase Membresia
final class MembresiaGimnasio {

    private int diasRestantes;

    public MembresiaGimnasio(int dias) {
        renovar(dias);
    }

    // Renovar membresia
    public void renovar(int dias) {

        if (dias < 1 || dias > 365) {
            throw new IllegalArgumentException("Cantidad de dias invalida");
        }

        diasRestantes = dias;
    }

    public int getDiasRestantes() {
        return diasRestantes;
    }

    public void pasarDia() {

        if (diasRestantes > 0) {
            diasRestantes--;
        }
    }
}


// Clase padre
abstract class MiembroGimnasio {

    private final String nombre;
    private final MembresiaGimnasio membresia;

    public MiembroGimnasio(String nombre, int dias) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        membresia = new MembresiaGimnasio(dias);
    }

    // Renovar membresia
    public void renovarMembresia(int dias) {
        membresia.renovar(dias);
    }

    public void pasarDia() {
        membresia.pasarDia();
    }

    // Ingresar al gimnasio
    public void ingresar() {

        if (membresia.getDiasRestantes() == 0) {

            System.out.println(nombre + ": Membresia vencida");
            return;
        }

        System.out.println(nombre + ": Ingreso permitido");
    }

    public abstract double calcularMensualidad();

    // Mostrar informacion
    public void mostrarDatos() {

        System.out.println("Nombre: " + nombre);

        System.out.println("Dias restantes: "
                + membresia.getDiasRestantes());

        System.out.println("Mensualidad: $" + calcularMensualidad());
    }
}


// Miembro basico
class MiembroBasicoGimnasio extends MiembroGimnasio {

    public MiembroBasicoGimnasio(String nombre, int dias) {
        super(nombre, dias);
    }

    @Override
    public double calcularMensualidad() {
        return 60000;
    }
}


// Miembro premium
class MiembroPremiumGimnasio extends MiembroGimnasio {

    public MiembroPremiumGimnasio(String nombre, int dias) {
        super(nombre, dias);
    }

    @Override
    public double calcularMensualidad() {
        return 100000;
    }
}


// Clase GestorGimnasio
class GestorGimnasio {

    private final ArrayList<MiembroGimnasio> miembros = new ArrayList<>();

    // Agregar miembros
    public void agregarMiembro(MiembroGimnasio miembro) {

        if (miembro == null || miembros.contains(miembro)) {
            throw new IllegalArgumentException("Miembro invalido o repetido");
        }

        miembros.add(miembro);
    }

    // Mostrar miembros
    public void listarMiembros() {

        for (MiembroGimnasio miembro : miembros) {

            miembro.mostrarDatos();

            System.out.println("--------------------");
        }
    }
}


// Clase principal
public class MainGimnasio {

    public static void main(String[] args) {

        GestorGimnasio gimnasio = new GestorGimnasio();

        // Crear miembros
        MiembroGimnasio basico =
                new MiembroBasicoGimnasio("Carlos", 1);

        MiembroGimnasio premium =
                new MiembroPremiumGimnasio("Ana", 30);

        // Registrar miembros
        gimnasio.agregarMiembro(basico);
        gimnasio.agregarMiembro(premium);

        // Probar ingreso
        basico.ingresar();

        // Simular vencimiento
        basico.pasarDia();
        basico.ingresar();

        // Renovar membresia
        basico.renovarMembresia(30);
        basico.ingresar();

        // Probar una renovacion invalida
        try {

            basico.renovarMembresia(-5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar miembros registrados
        gimnasio.listarMiembros();
    }
}