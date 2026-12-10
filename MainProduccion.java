// Interfaz
interface ProductivaIndustrial {

    void producir(int unidades);
}


// Clase abstracta
abstract class MaquinaIndustrial implements ProductivaIndustrial {

    private final String nombre;
    private final int capacidad;
    private int unidadesProducidas;

    // Constructor parametrizado
    public MaquinaIndustrial(String nombre, int capacidad) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        if (capacidad < 1 || capacidad > 1000) {
            throw new IllegalArgumentException("Capacidad invalida");
        }

        this.nombre = nombre;
        this.capacidad = capacidad;
    }

    // Registrar produccion
    protected final void registrarProduccion(int unidades) {

        if (unidades <= 0 || unidades > capacidad - unidadesProducidas) {

            throw new IllegalArgumentException(
                    "Cantidad fuera de la capacidad");
        }

        unidadesProducidas += unidades;
    }

    // Mostrar informacion
    public void mostrarDatos() {

        System.out.println(nombre + ": " + unidadesProducidas
                + " de " + capacidad + " unidades");
    }

    @Override
    public abstract void producir(int unidades);
}


// Clase MaquinaEnsamble
class MaquinaEnsamble extends MaquinaIndustrial {

    public MaquinaEnsamble(String nombre, int capacidad) {
        super(nombre, capacidad);
    }

    @Override
    public void producir(int unidades) {

        registrarProduccion(unidades);

        System.out.println("Piezas ensambladas: " + unidades);
    }
}


// Clase MaquinaEmpaque
class MaquinaEmpaque extends MaquinaIndustrial {

    public MaquinaEmpaque(String nombre, int capacidad) {
        super(nombre, capacidad);
    }

    @Override
    public void producir(int unidades) {

        registrarProduccion(unidades);

        System.out.println("Productos empacados: " + unidades);
    }
}


// Clase principal
public class MainProduccion {

    public static void main(String[] args) {

        // Crear maquinas
        MaquinaIndustrial ensamble =
                new MaquinaEnsamble("Ensambladora", 100);

        MaquinaIndustrial empaque =
                new MaquinaEmpaque("Empacadora", 50);

        // Vector de maquinas
        ProductivaIndustrial[] maquinas = {ensamble, empaque};

        // Realizar produccion
        for (ProductivaIndustrial maquina : maquinas) {

            maquina.producir(30);
        }

        // Probar produccion superior a la capacidad
        try {

            empaque.producir(25);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar cantidad negativa
        try {

            ensamble.producir(-5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar estado final
        ensamble.mostrarDatos();
        empaque.mostrarDatos();
    }
}