import java.util.ArrayList;

// Excepcion personalizada
class BibliotecaException extends Exception {

    private static final long serialVersionUID = 1L;

    public BibliotecaException(String mensaje) {
        super(mensaje);
    }
}


// Clase LectorBiblioteca
class LectorBiblioteca {

    private final String nombre;

    public LectorBiblioteca(String nombre) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}


// Clase LibroDigital
class LibroDigital {

    private final int codigo;
    private final String titulo;
    private LectorBiblioteca lector;

    public LibroDigital(int codigo, String titulo) {

        if (codigo <= 0 || titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Datos del libro invalidos");
        }

        this.codigo = codigo;
        this.titulo = titulo;
    }

    public int getCodigo() {
        return codigo;
    }

    // Prestar libro
    public void prestar(LectorBiblioteca lector) throws BibliotecaException {

        if (lector == null) {
            throw new BibliotecaException("Lector invalido");
        }

        if (this.lector != null) {
            throw new BibliotecaException("El libro ya esta prestado");
        }

        this.lector = lector;

        System.out.println("Libro prestado: " + titulo);
    }

    // Devolver libro
    public void devolver(LectorBiblioteca lector) throws BibliotecaException {

        if (this.lector == null) {
            throw new BibliotecaException("El libro no esta prestado");
        }

        if (this.lector != lector) {
            throw new BibliotecaException("El lector no tiene este libro");
        }

        this.lector = null;

        System.out.println("Libro devuelto: " + titulo);
    }

    // Mostrar informacion
    public void mostrarDatos() {

        if (lector == null) {

            System.out.println(titulo + " - Disponible");

        } else {

            System.out.println(titulo + " - Prestado a " + lector.getNombre());
        }
    }
}


// Clase BibliotecaDigital
class BibliotecaDigital {

    private final ArrayList<LibroDigital> libros = new ArrayList<>();

    // Agregar libros
    public void agregarLibro(LibroDigital libro) throws BibliotecaException {

        if (libro == null) {
            throw new BibliotecaException("Libro invalido");
        }

        for (LibroDigital actual : libros) {

            if (actual.getCodigo() == libro.getCodigo()) {
                throw new BibliotecaException("Codigo repetido");
            }
        }

        libros.add(libro);
    }

    // Buscar libro por codigo
    private LibroDigital buscarLibro(int codigo) throws BibliotecaException {

        for (LibroDigital libro : libros) {

            if (libro.getCodigo() == codigo) {
                return libro;
            }
        }

        throw new BibliotecaException("Libro no encontrado");
    }

    // Realizar prestamo
    public void prestarLibro(int codigo, LectorBiblioteca lector)
            throws BibliotecaException {

        buscarLibro(codigo).prestar(lector);
    }

    // Realizar devolucion
    public void devolverLibro(int codigo, LectorBiblioteca lector)
            throws BibliotecaException {

        buscarLibro(codigo).devolver(lector);
    }

    // Mostrar todos los libros
    public void listarLibros() {

        for (LibroDigital libro : libros) {
            libro.mostrarDatos();
        }
    }
}


// Clase principal
public class MainBiblioteca {

    public static void main(String[] args) {

        BibliotecaDigital biblioteca = new BibliotecaDigital();

        LectorBiblioteca lector1 = new LectorBiblioteca("Moises");
        LectorBiblioteca lector2 = new LectorBiblioteca("Carlos");

        try {

            // Agregar libros
            biblioteca.agregarLibro(new LibroDigital(1, "Java basico"));
            biblioteca.agregarLibro(new LibroDigital(2, "El principito"));

            // Prestar un libro
            biblioteca.prestarLibro(1, lector1);

            // Intentar prestar un libro ocupado
            try {

                biblioteca.prestarLibro(1, lector2);

            } catch (BibliotecaException e) {

                System.out.println(e.getMessage());
            }

            biblioteca.listarLibros();

            // Devolver libro
            biblioteca.devolverLibro(1, lector1);

            biblioteca.listarLibros();

            // Intentar prestar un libro que no existe
            biblioteca.prestarLibro(3, lector2);

        } catch (BibliotecaException e) {

            System.out.println(e.getMessage());
        }
    }
}