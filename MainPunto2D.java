// Clase Punto2D
final class Punto2D {

    private double x;
    private double y;

    // Constructor parametrizado
    public Punto2D(double x, double y) {
        setPosicion(x, y);
    }

    // Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Modificar posicion con validacion
    public void setPosicion(double x, double y) {

        if (!(x >= -1000 && x <= 1000 && y >= -1000 && y <= 1000)) {
            throw new IllegalArgumentException("Coordenadas fuera del rango");
        }

        this.x = x;
        this.y = y;
    }

    // Calcular distancia entre dos puntos
    public double calcularDistancia(Punto2D otro) {

        if (otro == null) {
            throw new IllegalArgumentException("Punto invalido");
        }

        double dx = x - otro.getX();
        double dy = y - otro.getY();

        return Math.sqrt(dx * dx + dy * dy);
    }
}


// Clase principal
public class MainPunto2D {

    public static void main(String[] args) {

        // Crear dos puntos
        Punto2D punto1 = new Punto2D(0, 0);
        Punto2D punto2 = new Punto2D(3, 4);

        // Calcular distancia
        System.out.println("Distancia inicial: "
                + punto1.calcularDistancia(punto2));

        // Modificar posicion
        punto2.setPosicion(6, 8);

        System.out.println("Nueva distancia: "
                + punto1.calcularDistancia(punto2));

        // Probar coordenadas invalidas
        try {

            punto2.setPosicion(1500, 2);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que la posicion no cambio
        System.out.println("Posicion actual: ("
                + punto2.getX() + ", " + punto2.getY() + ")");
    }
}