// Interfaz Monetizable
interface Monetizable {

    double calcularRegalias(int reproducciones);
}


// Interfaz Reproducible
interface Reproducible {

    void reproducir();

    void pausar();
}


// Clase abstracta
abstract class ContenidoMultimedia implements Reproducible {

    private final String titulo;
    private final int duracionSegundos;
    private final int clasificacionEdad;
    private final String acceso;
    private int reproducciones;
    private boolean reproduciendo;

    public ContenidoMultimedia(String titulo, int duracionSegundos,
                               int clasificacionEdad, String acceso) {

        if (duracionSegundos <= 0) {
            throw new IllegalArgumentException("Duracion invalida");
        }

        this.titulo = titulo;
        this.duracionSegundos = duracionSegundos;
        this.clasificacionEdad = clasificacionEdad;
        this.acceso = acceso;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getReproducciones() {
        return reproducciones;
    }

    @Override
    public void reproducir() {

        if (!reproduciendo) {

            reproducciones++;
            reproduciendo = true;

            System.out.println("Reproduciendo: " + titulo);
        }
    }

    @Override
    public void pausar() {

        reproduciendo = false;

        System.out.println("Pausado: " + titulo);
    }

    public void mostrarDatos() {

        System.out.println("Titulo: " + titulo);
        System.out.println("Duracion: " + duracionSegundos + " segundos");
        System.out.println("Clasificacion: " + clasificacionEdad + "+");
        System.out.println("Acceso: " + acceso);
    }
}


// Clase PeliculaPPV
class PeliculaPPV extends ContenidoMultimedia implements Monetizable {

    public PeliculaPPV(String titulo, int duracion, int edad) {

        super(titulo, duracion, edad, "Pago por evento");
    }

    @Override
    public double calcularRegalias(int reproducciones) {

        return reproducciones * 2000.0;
    }
}


// Clase EpisodioSerie
class EpisodioSerie extends ContenidoMultimedia {

    public EpisodioSerie(String titulo, int duracion, int edad) {

        super(titulo, duracion, edad, "Premium");
    }
}


// Clase PodcastAudio
class PodcastAudio extends ContenidoMultimedia implements Monetizable {

    public PodcastAudio(String titulo, int duracion, int edad) {

        super(titulo, duracion, edad, "Libre");
    }

    @Override
    public double calcularRegalias(int reproducciones) {

        return reproducciones * 500.0;
    }
}


// Clase principal
public class MainStreaming {

    public static void main(String[] args) {

        // Vector de contenidos
        ContenidoMultimedia[] contenidos = {

            new PeliculaPPV("La aventura", 7200, 12),
            new EpisodioSerie("Capitulo 1", 2400, 16),
            new PodcastAudio("Tecnologia", 1800, 0)
        };

        // Simular reproducciones
        for (ContenidoMultimedia contenido : contenidos) {

            contenido.mostrarDatos();

            contenido.reproducir();
            contenido.pausar();

            contenido.reproducir();
            contenido.pausar();

            System.out.println("--------------------");
        }

        double total = 0;

        System.out.println("INFORME DE REGALIAS");

        // Recorrido polimorfico
        for (ContenidoMultimedia contenido : contenidos) {

            System.out.println("Titulo: " + contenido.getTitulo());

            System.out.println("Reproducciones: "
                    + contenido.getReproducciones());

            // Downcasting controlado
            if (contenido instanceof Monetizable monetizable) {

                double pago = monetizable.calcularRegalias(
                        contenido.getReproducciones());

                System.out.println("Regalias: $" + pago);

                total += pago;

            } else {

                System.out.println("No genera regalias");
            }
        }

        System.out.println("Total de regalias: $" + total);

        // Probar una duracion invalida
        try {

            ContenidoMultimedia invalido =
                    new PodcastAudio("Prueba", 0, 0);

            invalido.mostrarDatos();

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }
}