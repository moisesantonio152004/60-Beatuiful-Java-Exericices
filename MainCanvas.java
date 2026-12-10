import java.util.ArrayList;

// Clase padre
abstract class ComponenteCanvas {

    private final String nombre;
    private int x;
    private int y;

    public ComponenteCanvas(String nombre, int x, int y) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        mover(x, y);
    }

    public String getNombre() {
        return nombre;
    }

    // Modificar posicion
    public final void mover(int x, int y) {

        if (x < 0 || x >= 100 || y < 0 || y >= 100) {
            throw new IllegalArgumentException("Posicion fuera del canvas");
        }

        this.x = x;
        this.y = y;
    }

    // Comprobar posicion del clic
    public boolean contiene(int x, int y) {
        return this.x == x && this.y == y;
    }

    public void dibujar() {

        System.out.println(nombre + " en (" + x + ", " + y + ")");
    }

    public abstract void recibirClic();
}


// Clase BotonCanvas
class BotonCanvas extends ComponenteCanvas {

    public BotonCanvas(String nombre, int x, int y) {
        super(nombre, x, y);
    }

    @Override
    public void recibirClic() {

        System.out.println("Boton presionado: " + getNombre());
    }
}


// Clase CasillaCanvas
class CasillaCanvas extends ComponenteCanvas {

    private boolean seleccionada;

    public CasillaCanvas(String nombre, int x, int y) {
        super(nombre, x, y);
    }

    @Override
    public void recibirClic() {

        seleccionada = !seleccionada;

        System.out.println(getNombre() 
                + " | Seleccionada: " + seleccionada);
    }
}


// Clase LienzoCanvas
class LienzoCanvas {

    private final ArrayList<ComponenteCanvas> componentes = new ArrayList<>();

    // Agregar componentes
    public void agregar(ComponenteCanvas componente) {

        if (componente == null || componentes.contains(componente)) {
            throw new IllegalArgumentException(
                    "Componente invalido o repetido");
        }

        componentes.add(componente);
    }

    // Mostrar componentes
    public void dibujar() {

        for (ComponenteCanvas componente : componentes) {

            componente.dibujar();
        }
    }

    // Simular evento de clic
    public void hacerClic(int x, int y) {

        if (x < 0 || x >= 100 || y < 0 || y >= 100) {
            throw new IllegalArgumentException("Clic fuera del canvas");
        }

        for (ComponenteCanvas componente : componentes) {

            if (componente.contiene(x, y)) {

                componente.recibirClic();
                return;
            }
        }

        System.out.println("No hay componentes en esa posicion");
    }
}


// Clase principal
public class MainCanvas {

    public static void main(String[] args) {

        LienzoCanvas canvas = new LienzoCanvas();

        // Crear componentes
        ComponenteCanvas boton = new BotonCanvas("Guardar", 10, 20);

        ComponenteCanvas casilla = new CasillaCanvas("Activar", 30, 40);

        // Agregar componentes
        canvas.agregar(boton);
        canvas.agregar(casilla);

        canvas.dibujar();

        // Simular eventos
        canvas.hacerClic(10, 20);
        canvas.hacerClic(30, 40);
        canvas.hacerClic(30, 40);

        // Clic en una posicion vacia
        canvas.hacerClic(0, 0);

        // Modificar posicion
        boton.mover(15, 25);

        // Probar una posicion invalida
        try {

            boton.mover(120, 20);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que la posicion correcta se conserva
        canvas.dibujar();

        canvas.hacerClic(15, 25);
    }
}