import java.util.ArrayList;

// Clase Participante
final class ParticipanteSubasta {

    private final String nombre;

    public ParticipanteSubasta(String nombre) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}


// Clase Oferta
final class OfertaSubasta {

    private final ParticipanteSubasta participante;
    private final double monto;

    public OfertaSubasta(ParticipanteSubasta participante, double monto) {

        if (participante == null || !Double.isFinite(monto) || monto <= 0) {
            throw new IllegalArgumentException("Oferta invalida");
        }

        this.participante = participante;
        this.monto = monto;
    }

    public ParticipanteSubasta getParticipante() {
        return participante;
    }

    public double getMonto() {
        return monto;
    }
}


// Clase Subasta
final class SubastaEnLinea {

    private final String producto;
    private double precioActual;
    private boolean abierta = true;

    private final ArrayList<OfertaSubasta> ofertas = new ArrayList<>();

    // Constructor parametrizado
    public SubastaEnLinea(String producto, double precioInicial) {

        if (producto == null || producto.isBlank()) {
            throw new IllegalArgumentException("Producto invalido");
        }

        if (!Double.isFinite(precioInicial) || precioInicial <= 0) {
            throw new IllegalArgumentException("Precio inicial invalido");
        }

        this.producto = producto;
        this.precioActual = precioInicial;
    }

    // Registrar una oferta
    public void realizarOferta(OfertaSubasta oferta) {

        if (!abierta) {
            System.out.println("La subasta esta cerrada");
            return;
        }

        if (oferta == null || oferta.getMonto() <= precioActual) {

            System.out.println("La oferta debe superar el precio actual");
            return;
        }

        ofertas.add(oferta);

        precioActual = oferta.getMonto();

        System.out.println(oferta.getParticipante().getNombre()
                + " ofrece: $" + precioActual);
    }

    // Mostrar las ofertas aceptadas
    public void mostrarOfertas() {

        System.out.println("Producto: " + producto);

        for (OfertaSubasta oferta : ofertas) {

            System.out.println(oferta.getParticipante().getNombre()
                    + ": $" + oferta.getMonto());
        }

        System.out.println("Precio actual: $" + precioActual);
    }

    // Cerrar la subasta
    public void cerrarSubasta() {

        if (!abierta) {
            System.out.println("La subasta ya esta cerrada");
            return;
        }

        abierta = false;

        if (ofertas.isEmpty()) {
            System.out.println("Subasta cerrada sin ofertas");
            return;
        }

        OfertaSubasta ganadora = ofertas.get(ofertas.size() - 1);

        System.out.println("Ganador: " 
                + ganadora.getParticipante().getNombre());

        System.out.println("Precio final: $" + ganadora.getMonto());
    }
}


// Clase principal
public class MainSubastas {

    public static void main(String[] args) {

        // Crear participantes
        ParticipanteSubasta p1 = new ParticipanteSubasta("Carlos");

        ParticipanteSubasta p2 = new ParticipanteSubasta("Ana");

        // Crear subasta
        SubastaEnLinea subasta =
                new SubastaEnLinea("Computador", 500000);

        // Realizar ofertas
        subasta.realizarOferta(new OfertaSubasta(p1, 550000));

        subasta.realizarOferta(new OfertaSubasta(p2, 600000));

        // Probar una oferta menor al precio actual
        subasta.realizarOferta(new OfertaSubasta(p1, 580000));

        // Probar una oferta negativa
        try {

            subasta.realizarOferta(new OfertaSubasta(p1, -10000));

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar ofertas
        subasta.mostrarOfertas();

        // Cerrar subasta
        subasta.cerrarSubasta();

        // Intentar ofertar despues del cierre
        subasta.realizarOferta(new OfertaSubasta(p1, 700000));
    }
}