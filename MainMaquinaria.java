// Clase padre
abstract class MaquinariaAlquiler {

    private final String nombre;
    private double precioDia;
    private boolean alquilada;

    // Constructor
    public MaquinariaAlquiler(String nombre, double precioDia) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        setPrecioDia(precioDia);
    }

    // Modificar precio
    public final void setPrecioDia(double precioDia) {

        if (!Double.isFinite(precioDia) || precioDia <= 0) {
            throw new IllegalArgumentException("Precio invalido");
        }

        this.precioDia = precioDia;
    }

    // Metodo protegido para las clases hijas
    protected double calcularBase(int dias) {

        if (dias < 1 || dias > 30) {
            throw new IllegalArgumentException("Cantidad de dias invalida");
        }

        return precioDia * dias;
    }

    public abstract double calcularAlquiler(int dias);

    // Alquilar maquinaria
    public void alquilar(int dias) {

        if (alquilada) {
            System.out.println("La maquina ya esta alquilada");
            return;
        }

        double total = calcularAlquiler(dias);

        if (!Double.isFinite(total)) {
            throw new IllegalArgumentException("Total invalido");
        }

        alquilada = true;

        System.out.println(nombre + " alquilada por " + dias + " dias");

        System.out.println("Total: $" + total);
    }

    // Devolver maquinaria
    public void devolver() {

        if (!alquilada) {
            System.out.println("La maquina no esta alquilada");
            return;
        }

        alquilada = false;

        System.out.println(nombre + " devuelta");
    }
}


// Clase Excavadora
class ExcavadoraAlquiler extends MaquinariaAlquiler {

    public ExcavadoraAlquiler(String nombre, double precioDia) {
        super(nombre, precioDia);
    }

    @Override
    public double calcularAlquiler(int dias) {
        return calcularBase(dias);
    }
}


// Clase Grua
class GruaAlquiler extends MaquinariaAlquiler {

    public GruaAlquiler(String nombre, double precioDia) {
        super(nombre, precioDia);
    }

    @Override
    public double calcularAlquiler(int dias) {
        return calcularBase(dias) + 50000;
    }
}


// Clase principal
public class MainMaquinaria {

    public static void main(String[] args) {

        // Crear maquinas
        MaquinariaAlquiler excavadora =
                new ExcavadoraAlquiler("Excavadora", 200000);

        MaquinariaAlquiler grua =
                new GruaAlquiler("Grua", 300000);

        // Alquilar maquinas
        excavadora.alquilar(3);
        grua.alquilar(2);

        // Intentar alquilar una maquina ocupada
        excavadora.alquilar(1);

        // Devolver maquina
        excavadora.devolver();

        // Intentar devolver nuevamente
        excavadora.devolver();

        // Modificar precio
        excavadora.setPrecioDia(180000);

        // Probar precio invalido
        try {

            excavadora.setPrecioDia(-10000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar cantidad de dias invalida
        try {

            excavadora.alquilar(0);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Alquilar nuevamente
        excavadora.alquilar(2);
    }
}