import java.util.ArrayList;

// Clase LibroGestion
final class LibroGestion {

    private final String isbn;
    private String titulo;
    private boolean prestado;

    // Constructor
    public LibroGestion(String isbn, String titulo) {

        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN invalido");
        }

        this.isbn = isbn;
        setTitulo(titulo);
    }

    // Modificar titulo
    public void setTitulo(String titulo) {

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Titulo invalido");
        }

        this.titulo = titulo;
    }

    // Prestar libro
    public void prestar() {

        if (prestado) {
            System.out.println("El libro ya esta prestado");
            return;
        }

        prestado = true;

        System.out.println("Prestamo realizado: " + titulo);
    }

    // Devolver libro
    public void devolver() {

        if (!prestado) {
            System.out.println("El libro no esta prestado");
            return;
        }

        prestado = false;

        System.out.println("Libro devuelto: " + titulo);
    }

    // Comparar libros por ISBN
    @Override
    public boolean equals(Object objeto) {

        if (objeto instanceof LibroGestion libro) {
            return isbn.equals(libro.isbn);
        }

        return false;
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }

    @Override
    public String toString() {

        String estado = "Disponible";

        if (prestado) {
            estado = "Prestado";
        }

        return isbn + " - " + titulo + " - " + estado;
    }
}


// Clase GestionBiblioteca
class GestionBiblioteca {

    private final ArrayList<LibroGestion> libros = new ArrayList<>();

    // Agregar libros
    public void agregarLibro(LibroGestion libro) {

        if (libro == null) {
            throw new IllegalArgumentException("Libro invalido");
        }

        if (libros.contains(libro)) {
            System.out.println("El libro ya esta registrado");
            return;
        }

        libros.add(libro);
    }

    // Mostrar libros
    public void listarLibros() {

        for (LibroGestion libro : libros) {

            System.out.println(libro);
        }
    }
}


// Clase principal
public class MainGestionBiblioteca {

    public static void main(String[] args) {

        GestionBiblioteca biblioteca = new GestionBiblioteca();

        // Crear libros
        LibroGestion libro1 = new LibroGestion("001", "Java basico");

        LibroGestion libro2 = new LibroGestion("002", "Matematicas");

        LibroGestion repetido = new LibroGestion("001", "Java");

        // Comparar libros
        System.out.println("Mismo ISBN: " + libro1.equals(repetido));

        System.out.println("Distinto ISBN: " + libro1.equals(libro2));

        // Agregar libros
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);

        // Probar libro repetido
        biblioteca.agregarLibro(repetido);

        // Prestar libro
        libro1.prestar();

        // Intentar prestar nuevamente
        libro1.prestar();

        biblioteca.listarLibros();

        // Devolver libro
        libro1.devolver();

        // Intentar devolver nuevamente
        libro1.devolver();

        // Probar titulo invalido
        try {

            libro1.setTitulo("");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        biblioteca.listarLibros();
    }
}