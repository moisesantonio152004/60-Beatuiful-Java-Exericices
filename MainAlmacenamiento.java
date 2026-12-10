import java.util.ArrayList;

// Excepcion personalizada
class AlmacenamientoException extends Exception {

    private static final long serialVersionUID = 1L;

    public AlmacenamientoException(String mensaje) {
        super(mensaje);
    }
}


// Clase ArchivoNube
final class ArchivoNube {

    private final String nombre;
    private final String contenido;

    public ArchivoNube(String nombre, String contenido) {

        if (nombre == null || nombre.isBlank()
                || contenido == null || contenido.isEmpty()) {

            throw new IllegalArgumentException("Archivo invalido");
        }

        this.nombre = nombre;
        this.contenido = contenido;
    }

    public String getNombre() {
        return nombre;
    }

    public String getContenido() {
        return contenido;
    }
}


// Clase NodoNube
final class NodoNube {

    private final int capacidad;
    private boolean disponible = true;

    private final ArrayList<ArchivoNube> archivos = new ArrayList<>();

    public NodoNube(int capacidad) {

        if (capacidad < 1 || capacidad > 100) {
            throw new IllegalArgumentException("Capacidad invalida");
        }

        this.capacidad = capacidad;
    }

    // Cambiar estado del nodo
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Validar espacio disponible
    public void validarEspacio(ArchivoNube archivo)
            throws AlmacenamientoException {

        if (!disponible) {
            throw new AlmacenamientoException("Nodo no disponible");
        }

        for (ArchivoNube actual : archivos) {

            if (actual.getNombre().equals(archivo.getNombre())) {
                throw new AlmacenamientoException("Archivo repetido");
            }
        }

        if (archivos.size() >= capacidad) {
            throw new AlmacenamientoException("Nodo lleno");
        }
    }

    // Guardar archivo
    public void guardar(ArchivoNube archivo)
            throws AlmacenamientoException {

        if (archivo == null) {
            throw new AlmacenamientoException("Archivo invalido");
        }

        validarEspacio(archivo);

        archivos.add(new ArchivoNube(archivo.getNombre(),
                archivo.getContenido()));
    }

    // Leer archivo
    public String leer(String nombre) throws AlmacenamientoException {

        if (!disponible) {
            throw new AlmacenamientoException("Nodo no disponible");
        }

        for (ArchivoNube archivo : archivos) {

            if (archivo.getNombre().equals(nombre)) {
                return archivo.getContenido();
            }
        }

        throw new AlmacenamientoException("Archivo no encontrado");
    }
}


// Clase AlmacenamientoDistribuido
final class AlmacenamientoDistribuido {

    private final NodoNube principal;
    private final NodoNube respaldo;

    public AlmacenamientoDistribuido(int capacidad) {

        principal = new NodoNube(capacidad);
        respaldo = new NodoNube(capacidad);
    }

    // Guardar y replicar archivo
    public void guardarArchivo(ArchivoNube archivo)
            throws AlmacenamientoException {

        if (archivo == null) {
            throw new AlmacenamientoException("Archivo invalido");
        }

        principal.validarEspacio(archivo);
        respaldo.validarEspacio(archivo);

        principal.guardar(archivo);
        respaldo.guardar(archivo);

        System.out.println("Archivo replicado: " + archivo.getNombre());
    }

    // Recuperar archivo
    public String recuperarArchivo(String nombre)
            throws AlmacenamientoException {

        try {

            return principal.leer(nombre);

        } catch (AlmacenamientoException e) {

            System.out.println("Consultando nodo de respaldo: "
                    + e.getMessage());

            return respaldo.leer(nombre);
        }
    }

    // Cambiar disponibilidad del nodo principal
    public void cambiarEstadoPrincipal(boolean disponible) {

        principal.setDisponible(disponible);
    }
}


// Clase principal
public class MainAlmacenamiento {

    public static void main(String[] args) {

        AlmacenamientoDistribuido sistema =
                new AlmacenamientoDistribuido(2);

        try {

            // Guardar archivos
            sistema.guardarArchivo(
                    new ArchivoNube("tarea.txt", "Hola Java"));

            sistema.guardarArchivo(
                    new ArchivoNube("notas.txt", "POO"));

            System.out.println("Contenido: "
                    + sistema.recuperarArchivo("tarea.txt"));

            // Simular fallo del nodo principal
            sistema.cambiarEstadoPrincipal(false);

            System.out.println("Contenido: "
                    + sistema.recuperarArchivo("tarea.txt"));

        } catch (AlmacenamientoException e) {

            System.out.println(e.getMessage());
        }

        // Activar nuevamente el nodo principal
        sistema.cambiarEstadoPrincipal(true);

        // Probar almacenamiento lleno
        try {

            sistema.guardarArchivo(
                    new ArchivoNube("otro.txt", "Datos"));

        } catch (AlmacenamientoException e) {

            System.out.println(e.getMessage());
        }

        // Probar archivo inexistente
        try {

            System.out.println(sistema.recuperarArchivo("otro.txt"));

        } catch (AlmacenamientoException e) {

            System.out.println(e.getMessage());
        }
    }
}