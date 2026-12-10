import java.util.ArrayList;

// Clase CancionMusica
final class CancionMusica {

    private final String titulo;
    private final int duracion;

    public CancionMusica(String titulo, int duracion) {

        if (titulo == null || titulo.isBlank() || duracion <= 0) {
            throw new IllegalArgumentException("Datos de cancion invalidos");
        }

        this.titulo = titulo;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracion() {
        return duracion;
    }
}


// Clase ReproductorMusica
final class ReproductorMusica {

    private final ArrayList<CancionMusica> canciones = new ArrayList<>();
    private int volumen;
    private int posicion = -1;
    private boolean reproduciendo;

    // Constructor
    public ReproductorMusica(int volumen) {
        setVolumen(volumen);
    }

    // Modificar volumen
    public void setVolumen(int volumen) {

        if (volumen < 0 || volumen > 100) {
            throw new IllegalArgumentException("Volumen invalido");
        }

        this.volumen = volumen;
    }

    public int getVolumen() {
        return volumen;
    }

    // Agregar canciones
    public void agregarCancion(CancionMusica cancion) {

        if (cancion == null) {
            throw new IllegalArgumentException("Cancion invalida");
        }

        canciones.add(cancion);
    }

    // Mostrar canciones
    public void listarCanciones() {

        for (int i = 0; i < canciones.size(); i++) {

            CancionMusica cancion = canciones.get(i);

            System.out.println((i + 1) + ". " + cancion.getTitulo()
                    + " - " + cancion.getDuracion() + " segundos");
        }
    }

    // Reproducir cancion
    public void reproducir(int numero) {

        if (numero < 1 || numero > canciones.size()) {
            throw new IllegalArgumentException("Cancion no encontrada");
        }

        posicion = numero - 1;
        reproduciendo = true;

        System.out.println("Reproduciendo: " 
                + canciones.get(posicion).getTitulo());
    }

    // Pausar cancion
    public void pausar() {

        if (!reproduciendo) {
            System.out.println("No hay una cancion reproduciendose");
            return;
        }

        reproduciendo = false;

        System.out.println("Cancion pausada");
    }

    // Pasar a la siguiente cancion
    public void siguiente() {

        if (posicion + 1 >= canciones.size()) {
            System.out.println("No hay mas canciones");
            return;
        }

        reproducir(posicion + 2);
    }
}


// Clase principal
public class MainReproductor {

    public static void main(String[] args) {

        ReproductorMusica reproductor = new ReproductorMusica(50);

        // Agregar canciones
        reproductor.agregarCancion(new CancionMusica("Cancion 1", 180));
        reproductor.agregarCancion(new CancionMusica("Cancion 2", 240));

        // Mostrar lista
        reproductor.listarCanciones();

        // Reproducir y pausar
        reproductor.reproducir(1);
        reproductor.pausar();

        // Siguiente cancion
        reproductor.siguiente();

        // Modificar volumen
        reproductor.setVolumen(80);

        // Probar volumen invalido
        try {

            reproductor.setVolumen(120);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Volumen actual: " + reproductor.getVolumen());

        // Probar una cancion inexistente
        try {

            reproductor.reproducir(3);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        reproductor.siguiente();
    }
}