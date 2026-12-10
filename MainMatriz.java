// Clase MatrizMatematica2D
final class MatrizMatematica2D {

    private final double[][] datos;

    // Constructor parametrizado
    public MatrizMatematica2D(int filas, int columnas) {

        if (filas < 1 || filas > 100 || columnas < 1 || columnas > 100) {
            throw new IllegalArgumentException("Dimensiones invalidas");
        }

        datos = new double[filas][columnas];
    }

    // Validar posiciones
    private void validarPosicion(int fila, int columna) {

        if (fila < 0 || fila >= datos.length
                || columna < 0 || columna >= datos[0].length) {

            throw new IllegalArgumentException("Posicion invalida");
        }
    }

    // Modificar un valor
    public void asignarValor(int fila, int columna, double valor) {

        validarPosicion(fila, columna);

        if (!Double.isFinite(valor)) {
            throw new IllegalArgumentException("Valor invalido");
        }

        datos[fila][columna] = valor;
    }

    // Obtener un valor
    public double obtenerValor(int fila, int columna) {

        validarPosicion(fila, columna);

        return datos[fila][columna];
    }

    // Sumar dos matrices
    public MatrizMatematica2D sumar(MatrizMatematica2D otra) {

        if (otra == null || datos.length != otra.datos.length
                || datos[0].length != otra.datos[0].length) {

            throw new IllegalArgumentException(
                    "Las matrices deben tener las mismas dimensiones");
        }

        MatrizMatematica2D resultado =
                new MatrizMatematica2D(datos.length, datos[0].length);

        for (int i = 0; i < datos.length; i++) {

            for (int j = 0; j < datos[i].length; j++) {

                resultado.asignarValor(i, j,
                        datos[i][j] + otra.datos[i][j]);
            }
        }

        return resultado;
    }

    // Mostrar matriz
    public void mostrarMatriz() {

        for (double[] fila : datos) {

            for (double valor : fila) {

                System.out.print(valor + " ");
            }

            System.out.println();
        }
    }
}


// Clase principal
public class MainMatriz {

    public static void main(String[] args) {

        // Crear matrices
        MatrizMatematica2D matriz1 = new MatrizMatematica2D(2, 2);

        MatrizMatematica2D matriz2 = new MatrizMatematica2D(2, 2);

        // Llenar primera matriz
        matriz1.asignarValor(0, 0, 1);
        matriz1.asignarValor(0, 1, 2);
        matriz1.asignarValor(1, 0, 3);
        matriz1.asignarValor(1, 1, 4);

        // Llenar segunda matriz
        matriz2.asignarValor(0, 0, 5);
        matriz2.asignarValor(0, 1, 6);
        matriz2.asignarValor(1, 0, 7);
        matriz2.asignarValor(1, 1, 8);

        // Mostrar matrices
        System.out.println("Matriz 1:");
        matriz1.mostrarMatriz();

        System.out.println("Matriz 2:");
        matriz2.mostrarMatriz();

        // Sumar matrices
        System.out.println("Suma:");
        matriz1.sumar(matriz2).mostrarMatriz();

        // Probar una posicion invalida
        try {

            matriz1.asignarValor(3, 0, 10);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar matrices de diferentes dimensiones
        try {

            matriz1.sumar(new MatrizMatematica2D(3, 2)).mostrarMatriz();

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar dimensiones invalidas
        try {

            new MatrizMatematica2D(0, 2).mostrarMatriz();

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que el valor original no cambio
        System.out.println("Valor original: "
                + matriz1.obtenerValor(0, 0));
    }
}