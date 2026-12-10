// Excepcion personalizada
class ColisionInminenteException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ColisionInminenteException(String mensaje) {
        super(mensaje);
    }
}


// Clase abstracta
abstract class EntidadVial {

    private double x;
    private double y;
    private boolean frenado;

    public EntidadVial(double x, double y) {

        if (!dentroDelMapa(x, y)) {
            throw new IllegalArgumentException("Posicion fuera del mapa");
        }

        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public boolean estaFrenado() {
        return frenado;
    }

    // Validar los limites del mapa
    private static boolean dentroDelMapa(double x, double y) {

        return x >= 0 && x <= 100 && y >= 0 && y <= 100;
    }

    // Mover una entidad
    protected void mover(double dx, double dy) {

        if (!frenado && dentroDelMapa(x + dx, y + dy)) {

            x += dx;
            y += dy;
        }
    }

    // Calcular distancia entre dos entidades
    public double distancia(EntidadVial otra) {

        double dx = x - otra.x;
        double dy = y - otra.y;

        return Math.sqrt(dx * dx + dy * dy);
    }

    public void activarFrenoEmergencia() {
        frenado = true;
    }

    public abstract void avanzarStep();
}


// Clase SemaforoInteligente
class SemaforoInteligente extends EntidadVial {

    private boolean verde = true;
    private int pasos;

    public SemaforoInteligente(double x, double y) {
        super(x, y);
    }

    public boolean estaVerde() {
        return verde && !estaFrenado();
    }

    @Override
    public void avanzarStep() {

        if (!estaFrenado()) {

            pasos++;

            // Cambiar de color cada 5 pasos
            if (pasos % 5 == 0) {
                verde = !verde;
            }
        }
    }
}


// Clase VehiculoAutonomo
class VehiculoAutonomo extends EntidadVial {

    private final double velocidad;
    private final SemaforoInteligente semaforo;

    public VehiculoAutonomo(double x, double y, double velocidad,
                            SemaforoInteligente semaforo) {

        super(x, y);

        if (!(velocidad > 0) || !Double.isFinite(velocidad)) {
            throw new IllegalArgumentException("Velocidad invalida");
        }

        this.velocidad = velocidad;
        this.semaforo = semaforo;
    }

    // Sensor de proximidad
    public boolean sensorProximidad(EntidadVial otra) {

        return distancia(otra) < 1.5;
    }

    @Override
    public void avanzarStep() {

        // Detenerse si el semaforo esta en rojo
        if (!semaforo.estaVerde() && getX() < semaforo.getX()
                && getX() + velocidad >= semaforo.getX()) {

            return;
        }

        mover(velocidad, 0);
    }
}


// Clase Peaton
class Peaton extends EntidadVial {

    public Peaton(double x, double y) {
        super(x, y);
    }

    @Override
    public void avanzarStep() {

        mover(0, 1);
    }
}


// Clase SimuladorInterseccion
class SimuladorInterseccion {

    private final EntidadVial[] entidades;
    private final boolean[][] reportadas;
    private int incidencias;

    public SimuladorInterseccion(EntidadVial[] entidades) {

        this.entidades = entidades;

        reportadas = new boolean[entidades.length][entidades.length];
    }

    // Detectar posibles colisiones
    private void detectarColision(EntidadVial a, EntidadVial b) {

    if (a == null || b == null) {
        return;
    }

    boolean riesgo;

    if (a instanceof VehiculoAutonomo vehiculo) {

        riesgo = vehiculo.sensorProximidad(b);

    } else if (b instanceof VehiculoAutonomo vehiculo) {

        riesgo = vehiculo.sensorProximidad(a);

    } else {

        riesgo = a.distancia(b) < 1.5;
    }

    if (riesgo) {

        throw new ColisionInminenteException("Colision inminente");
    }
}

    // Revisar la distancia entre las entidades
    private void revisarEntidades(int paso) {

        for (int i = 0; i < entidades.length; i++) {

            for (int j = i + 1; j < entidades.length; j++) {

                if (!reportadas[i][j]) {

                    try {

                        detectarColision(entidades[i], entidades[j]);

                    } catch (ColisionInminenteException e) {

                        entidades[i].activarFrenoEmergencia();
                        entidades[j].activarFrenoEmergencia();

                        reportadas[i][j] = true;

                        incidencias++;

                        System.out.println("Paso " + paso + ": "
                                + e.getMessage());

                        System.out.println(
                                entidades[i].getClass().getSimpleName()
                                + " y "
                                + entidades[j].getClass().getSimpleName());

                        System.out.println("Freno de emergencia activado");
                    }
                }
            }
        }
    }

    // Ejecutar la simulacion
    public void simular() {

        revisarEntidades(0);

        for (int paso = 1; paso <= 50; paso++) {

            for (EntidadVial entidad : entidades) {

                entidad.avanzarStep();
            }

            revisarEntidades(paso);
        }

        System.out.println("Pasos realizados: 50");

        System.out.println("Total de incidencias: " + incidencias);

        // Mostrar posiciones finales
        for (EntidadVial entidad : entidades) {

            System.out.println(entidad.getClass().getSimpleName()
                    + ": (" + entidad.getX() + ", "
                    + entidad.getY() + ")");
        }
    }
}


// Clase principal
public class MainSimulacion {

    public static void main(String[] args) {

        SemaforoInteligente semaforo =
                new SemaforoInteligente(50, 60);

        // Arreglo de entidades
        EntidadVial[] entidades = {

            semaforo,
            new VehiculoAutonomo(45, 50, 1, semaforo),
            new Peaton(50, 45),
            new VehiculoAutonomo(98, 20, 1, semaforo)
        };

        SimuladorInterseccion simulador =
                new SimuladorInterseccion(entidades);

        simulador.simular();
    }
}