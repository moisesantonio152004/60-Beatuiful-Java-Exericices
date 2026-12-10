// Clase AspiranteBeca
final class AspiranteBeca {

    private final String nombre;
    private double promedio;
    private double ingresos;

    public AspiranteBeca(String nombre, double promedio, double ingresos) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        setPromedio(promedio);
        setIngresos(ingresos);
    }

    public String getNombre() {
        return nombre;
    }

    public double getPromedio() {
        return promedio;
    }

    public double getIngresos() {
        return ingresos;
    }

    // Modificar promedio
    public void setPromedio(double promedio) {

        if (!(promedio >= 0 && promedio <= 5)) {
            throw new IllegalArgumentException("Promedio invalido");
        }

        this.promedio = promedio;
    }

    // Modificar ingresos
    public void setIngresos(double ingresos) {

        if (ingresos < 0 || !Double.isFinite(ingresos)) {
            throw new IllegalArgumentException("Ingresos invalidos");
        }

        this.ingresos = ingresos;
    }
}


// Clase padre
abstract class BecaEducativa {

    private final String nombre;

    public BecaEducativa(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract boolean cumpleCriterios(AspiranteBeca aspirante);
}


// Beca por rendimiento academico
class BecaAcademica extends BecaEducativa {

    public BecaAcademica() {
        super("Beca academica");
    }

    @Override
    public boolean cumpleCriterios(AspiranteBeca aspirante) {

        return aspirante.getPromedio() >= 4.5;
    }
}


// Beca por necesidad economica
class BecaEconomica extends BecaEducativa {

    public BecaEconomica() {
        super("Beca economica");
    }

    @Override
    public boolean cumpleCriterios(AspiranteBeca aspirante) {

        return aspirante.getPromedio() >= 3.5
                && aspirante.getIngresos() <= 1500000;
    }
}


// Clase GestorBecas
class GestorBecas {

    private final BecaEducativa[] becas = {
        new BecaAcademica(), new BecaEconomica()
    };

    // Evaluar aspirantes
    public void evaluar(AspiranteBeca aspirante) {

        if (aspirante == null) {
            throw new IllegalArgumentException("Aspirante invalido");
        }

        System.out.println("Aspirante: " + aspirante.getNombre());

        for (BecaEducativa beca : becas) {

            if (beca.cumpleCriterios(aspirante)) {

                System.out.println(beca.getNombre() + ": Aprobada");

            } else {

                System.out.println(beca.getNombre() + ": No aprobada");
            }
        }
    }
}


// Clase principal
public class MainBecas {

    public static void main(String[] args) {

        GestorBecas gestor = new GestorBecas();

        // Crear aspirantes
        AspiranteBeca aspirante1 =
                new AspiranteBeca("Carlos", 4.8, 2000000);

        AspiranteBeca aspirante2 =
                new AspiranteBeca("Ana", 3.8, 900000);

        // Evaluar aspirantes
        gestor.evaluar(aspirante1);
        gestor.evaluar(aspirante2);

        // Probar promedio invalido
        try {

            aspirante1.setPromedio(6);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar ingresos invalidos
        try {

            aspirante2.setIngresos(-50000);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que los datos no cambiaron
        System.out.println("Promedio conservado: "
                + aspirante1.getPromedio());

        System.out.println("Ingresos conservados: "
                + aspirante2.getIngresos());
    }
}