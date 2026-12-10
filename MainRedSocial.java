import java.time.LocalDateTime;

// Clase Usuario
class Usuario {

    private final String username;
    private final String email;
    private final Publicacion[] arrayPublicaciones = new Publicacion[100];
    private int cantidadPublicaciones;

    public Usuario(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    // Publicar texto
    public Publicacion publicar(String texto) {

        if (texto.length() > 280) {
            throw new IllegalArgumentException("Maximo 280 caracteres");
        }

        return crearPublicacion(texto, "Texto");
    }

    // Publicar imagen
    public Publicacion publicarImagen(String imagen) {
        return crearPublicacion(imagen, "Imagen");
    }

    private Publicacion crearPublicacion(String contenido, String tipo) {

        if (cantidadPublicaciones == arrayPublicaciones.length) {
            throw new IllegalStateException("No hay espacio para publicaciones");
        }

        Publicacion publicacion = new Publicacion(contenido, tipo);

        arrayPublicaciones[cantidadPublicaciones] = publicacion;
        cantidadPublicaciones++;

        return publicacion;
    }

    public void mostrarPublicaciones() {

        System.out.println("Usuario: " + username + " | Email: " + email);

        for (int i = 0; i < cantidadPublicaciones; i++) {
            arrayPublicaciones[i].mostrarDatos();
        }
    }
}


// Clase Publicacion
class Publicacion {

    private static int contadorId;
    private final int id;
    private final String contenido;
    private final String tipo;
    private final LocalDateTime timestamp;
    private int contadorLikes;
    private int contadorMeEncanta;

    private final Comentario[] arrayComentarios = new Comentario[100];
    private final String[] usuariosReaccionaron = new String[100];

    private int cantidadComentarios;
    private int cantidadReacciones;

    public Publicacion(String contenido, String tipo) {

        contadorId++;

        this.id = contadorId;
        this.contenido = contenido;
        this.tipo = tipo;
        this.timestamp = LocalDateTime.now();
    }

    // Agregar reaccion
    public void reaccionar(Usuario usuario, String reaccion) {

        if (usuario == null || reaccion == null) {
            System.out.println("Reaccion invalida");
            return;
        }

        for (int i = 0; i < cantidadReacciones; i++) {

            if (usuariosReaccionaron[i].equals(usuario.getUsername())) {

                System.out.println("El usuario ya reacciono a esta publicacion");
                return;
            }
        }

        if (cantidadReacciones == usuariosReaccionaron.length) {

            System.out.println("Limite de reacciones alcanzado");
            return;
        }

        switch (reaccion) {

            case "Me gusta" -> contadorLikes++;

            case "Me encanta" -> contadorMeEncanta++;

            default -> {
                System.out.println("Reaccion invalida");
                return;
            }
        }

        usuariosReaccionaron[cantidadReacciones] = usuario.getUsername();
        cantidadReacciones++;
    }

    // Agregar comentario
    public void agregarComentario(Usuario autor, String texto) {

        if (cantidadComentarios == arrayComentarios.length) {

            System.out.println("Limite de comentarios alcanzado");
            return;
        }

        arrayComentarios[cantidadComentarios] = new Comentario(autor, texto);
        cantidadComentarios++;
    }

    // Mostrar publicacion
    public void mostrarDatos() {

        System.out.println("Publicacion: " + id);
        System.out.println(tipo + ": " + contenido);
        System.out.println("Fecha: " + timestamp);
        System.out.println("Me gusta: " + contadorLikes);
        System.out.println("Me encanta: " + contadorMeEncanta);
        System.out.println("Comentarios:");

        for (int i = 0; i < cantidadComentarios; i++) {

            arrayComentarios[i].mostrarComentario();
        }

        System.out.println("--------------------");
    }
}


// Clase Comentario
class Comentario {

    private final Usuario autor;
    private final String textoComentario;

    public Comentario(Usuario autor, String textoComentario) {

        this.autor = autor;
        this.textoComentario = textoComentario;
    }

    public void mostrarComentario() {

        System.out.println(autor.getUsername() + ": " + textoComentario);
    }
}


// Clase principal
public class MainRedSocial {

    public static void main(String[] args) {

        // Crear usuarios
        Usuario usuario1 = new Usuario("Moises", "moises@example.com");

        Usuario usuario2 = new Usuario("Carlos", "carlos@example.com");

        Usuario usuario3 = new Usuario("Ana", "ana@example.com");

        // Crear publicaciones
        Publicacion p1 = usuario1.publicar("Estoy aprendiendo Java");

        Publicacion p2 = usuario2.publicarImagen("foto.jpg");

        // Agregar reacciones
        p1.reaccionar(usuario2, "Me gusta");
        p1.reaccionar(usuario3, "Me encanta");

        // Probar reaccion repetida
        p1.reaccionar(usuario2, "Me encanta");

        // Agregar comentarios
        p1.agregarComentario(usuario2, "Muy bien");

        p1.agregarComentario(usuario3, "Sigue aprendiendo");

        p2.reaccionar(usuario1, "Me gusta");

        p2.agregarComentario(usuario3, "Buena foto");

        // Probar limite de caracteres
        try {

            usuario3.publicar("a".repeat(281)).mostrarDatos();

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar publicaciones
        usuario1.mostrarPublicaciones();
        usuario2.mostrarPublicaciones();
        usuario3.mostrarPublicaciones();
    }
}