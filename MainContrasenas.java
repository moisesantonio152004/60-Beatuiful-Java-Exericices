import java.security.SecureRandom;

// Clase GeneradorContrasenas
final class GeneradorContrasenas {

    private static final String CARACTERES =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%&*";

    private int longitud;
    private final SecureRandom aleatorio = new SecureRandom();

    // Constructor parametrizado
    public GeneradorContrasenas(int longitud) {
        setLongitud(longitud);
    }

    public int getLongitud() {
        return longitud;
    }

    // Modificar longitud con validacion
    public void setLongitud(int longitud) {

        if (longitud < 12 || longitud > 64) {
            throw new IllegalArgumentException("Longitud invalida");
        }

        this.longitud = longitud;
    }

    // Generar contraseña
    public String generarContrasena() {

        StringBuilder contrasena = new StringBuilder();

        for (int i = 0; i < longitud; i++) {

            int posicion = aleatorio.nextInt(CARACTERES.length());

            contrasena.append(CARACTERES.charAt(posicion));
        }

        return contrasena.toString();
    }
}


// Clase principal
public class MainContrasenas {

    public static void main(String[] args) {

        // Crear generador
        GeneradorContrasenas generador = new GeneradorContrasenas(16);

        // Generar contraseña
        String clave = generador.generarContrasena();

        System.out.println("Contrasena: " + clave);

        System.out.println("Longitud correcta: " + (clave.length() == 16));

        // Modificar longitud
        generador.setLongitud(20);

        System.out.println("Nueva contrasena: "
                + generador.generarContrasena());

        // Probar longitud invalida
        try {

            generador.setLongitud(5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que la longitud no cambio
        System.out.println("Longitud actual: " + generador.getLongitud());
    }
}