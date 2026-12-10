// Interfaz de ataque
interface AtacanteRPG {

    void atacar(PersonajeRPG objetivo);
}


// Clase padre
abstract class PersonajeRPG implements AtacanteRPG {

    private final String nombre;
    private int vida;
    private int x;
    private int y;

    public PersonajeRPG(String nombre, int vida) {

        if (nombre == null || nombre.isBlank() || vida < 1 || vida > 100) {
            throw new IllegalArgumentException("Datos del personaje invalidos");
        }

        this.nombre = nombre;
        this.vida = vida;
    }

    public String getNombre() {
        return nombre;
    }

    // Mover personaje
    public void mover(int x, int y) {

        if (x < 0 || x > 10 || y < 0 || y > 10) {
            System.out.println("Posicion fuera del mapa");
            return;
        }

        if (vida == 0) {
            System.out.println("El personaje esta derrotado");
            return;
        }

        this.x = x;
        this.y = y;
    }

    // Recibir daño
    public void recibirDanio(int danio) {

        if (danio <= 0) {
            throw new IllegalArgumentException("Danio invalido");
        }

        vida -= danio;

        if (vida < 0) {
            vida = 0;
        }
    }

    // Realizar ataque
    protected void realizarAtaque(PersonajeRPG objetivo, int danio) {

        if (vida == 0 || objetivo == null || objetivo == this
                || objetivo.vida == 0) {

            System.out.println("No se puede realizar el ataque");
            return;
        }

        objetivo.recibirDanio(danio);

        System.out.println(nombre + " ataca a " + objetivo.getNombre()
                + " y causa " + danio + " de danio");
    }

    public void mostrarDatos() {

        System.out.println(nombre + " | Vida: " + vida
                + " | Posicion: (" + x + ", " + y + ")");
    }
}


// Clase Guerrero
class GuerreroRPG extends PersonajeRPG {

    public GuerreroRPG(String nombre, int vida) {
        super(nombre, vida);
    }

    @Override
    public void atacar(PersonajeRPG objetivo) {

        realizarAtaque(objetivo, 20);
    }
}


// Clase Mago
class MagoRPG extends PersonajeRPG {

    public MagoRPG(String nombre, int vida) {
        super(nombre, vida);
    }

    @Override
    public void atacar(PersonajeRPG objetivo) {

        realizarAtaque(objetivo, 30);
    }
}


// Clase principal
public class MainRPG {

    public static void main(String[] args) {

        // Crear personajes
        PersonajeRPG guerrero = new GuerreroRPG("Guerrero", 100);

        PersonajeRPG mago = new MagoRPG("Mago", 100);

        // Mover personajes
        guerrero.mover(2, 3);
        mago.mover(4, 3);

        // Polimorfismo mediante la interfaz
        AtacanteRPG[] atacantes = {guerrero, mago};

        atacantes[0].atacar(mago);
        atacantes[1].atacar(guerrero);

        guerrero.mostrarDatos();
        mago.mostrarDatos();

        // Probar una posicion invalida
        guerrero.mover(15, 3);

        guerrero.mostrarDatos();

        // Probar un daño invalido
        try {

            mago.recibirDanio(-5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        mago.mostrarDatos();

        // Comprobar que la vida no sea negativa
        mago.recibirDanio(100);

        mago.mostrarDatos();

        // Intentar atacar estando derrotado
        mago.atacar(guerrero);
    }
}