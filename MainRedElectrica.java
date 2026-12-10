// Clase padre
abstract class EquipoElectricoRed {

    private final String nombre;
    private double potencia;

    public EquipoElectricoRed(String nombre, double potencia) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
        setPotencia(potencia);
    }

    public String getNombre() {
        return nombre;
    }

    public double getPotencia() {
        return potencia;
    }

    // Modificar potencia
    public final void setPotencia(double potencia) {

        if (!(potencia >= 0 && potencia <= 10000)) {
            throw new IllegalArgumentException("Potencia invalida");
        }

        this.potencia = potencia;
    }

    public abstract double calcularBalance();
}


// Clase PanelSolarRed
class PanelSolarRed extends EquipoElectricoRed {

    public PanelSolarRed(String nombre, double potencia) {
        super(nombre, potencia);
    }

    @Override
    public double calcularBalance() {
        return getPotencia();
    }
}


// Clase ConsumidorRed
class ConsumidorRed extends EquipoElectricoRed {

    public ConsumidorRed(String nombre, double potencia) {
        super(nombre, potencia);
    }

    // Reducir el consumo
    public void activarAhorro() {
        setPotencia(getPotencia() / 2);
    }

    @Override
    public double calcularBalance() {
        return -getPotencia();
    }
}


// Clase RedElectricaInteligente
class RedElectricaInteligente {

    private final EquipoElectricoRed[] equipos;

    public RedElectricaInteligente(EquipoElectricoRed[] equipos) {

        if (equipos == null || equipos.length == 0) {
            throw new IllegalArgumentException("Red sin equipos");
        }

        for (EquipoElectricoRed equipo : equipos) {

            if (equipo == null) {
                throw new IllegalArgumentException("Equipo invalido");
            }
        }

        this.equipos = equipos.clone();
    }

    // Activar ahorro mediante instanceof y downcasting
    public void activarAhorro() {

        for (EquipoElectricoRed equipo : equipos) {

            if (equipo instanceof ConsumidorRed consumidor) {

                consumidor.activarAhorro();

                System.out.println("Ahorro activado: "
                        + consumidor.getNombre());
            }
        }
    }

    // Mostrar balance de la red
    public void mostrarBalance() {

        double balance = 0;

        for (EquipoElectricoRed equipo : equipos) {

            System.out.println(equipo.getNombre() + ": "
                    + equipo.getPotencia() + " W");

            balance += equipo.calcularBalance();
        }

        System.out.println("Balance: " + balance + " W");

        if (balance < 0) {

            System.out.println("Energia insuficiente");

        } else {

            System.out.println("Potencia disponible suficiente");
        }
    }
}


// Clase principal
public class MainRedElectrica {

    public static void main(String[] args) {

        // Crear equipos
        EquipoElectricoRed panel =
                new PanelSolarRed("Panel solar", 1000);

        EquipoElectricoRed casa =
                new ConsumidorRed("Casa", 800);

        EquipoElectricoRed negocio =
                new ConsumidorRed("Negocio", 600);

        // Vector de equipos
        EquipoElectricoRed[] equipos = {panel, casa, negocio};

        RedElectricaInteligente red =
                new RedElectricaInteligente(equipos);

        // Mostrar balance inicial
        red.mostrarBalance();

        // Activar ahorro
        red.activarAhorro();

        // Probar una potencia invalida
        try {

            casa.setPotencia(-100);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Mostrar balance final
        red.mostrarBalance();
    }
}