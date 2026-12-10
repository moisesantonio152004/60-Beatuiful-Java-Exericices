// Excepcion personalizada
class MicroprocesadorException extends Exception {

    private static final long serialVersionUID = 1L;

    public MicroprocesadorException(String mensaje) {
        super(mensaje);
    }
}


// Clase padre
abstract class InstruccionMicro {

    private final int valor;

    public InstruccionMicro(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}


// Clase instruccion de suma
final class SumaMicro extends InstruccionMicro {

    public SumaMicro(int valor) {
        super(valor);
    }
}


// Clase instruccion de division
final class DivisionMicro extends InstruccionMicro {

    public DivisionMicro(int valor) {
        super(valor);
    }
}


// Clase Microprocesador
final class Microprocesador {

    private int registro;

    public Microprocesador(int registro)
            throws MicroprocesadorException {

        setRegistro(registro);
    }

    public int getRegistro() {
        return registro;
    }

    // Modificar registro
    public void setRegistro(int valor)
            throws MicroprocesadorException {

        if (valor < 0 || valor > 255) {

            throw new MicroprocesadorException(
                    "Valor fuera de los 8 bits");
        }

        registro = valor;
    }

    // Ejecutar instrucciones
    public void ejecutar(InstruccionMicro instruccion)
            throws MicroprocesadorException {

        if (instruccion == null) {
            throw new MicroprocesadorException("Instruccion invalida");
        }

        int valor = instruccion.getValor();

        if (valor < 0 || valor > 255) {
            throw new MicroprocesadorException("Operando invalido");
        }

        switch (instruccion) {

            case SumaMicro suma -> {

                System.out.println("Sumar: " + suma.getValor());

                setRegistro(registro + valor);
            }

            case DivisionMicro division -> {

                System.out.println("Dividir entre: " + division.getValor());

                if (valor == 0) {
                    throw new MicroprocesadorException(
                            "Division entre cero");
                }

                setRegistro(registro / valor);
            }

            default -> throw new MicroprocesadorException(
                    "Instruccion desconocida");
        }
    }
}


// Clase principal
public class MainMicroprocesador {

    public static void main(String[] args) {

        try {

            Microprocesador cpu = new Microprocesador(100);

            System.out.println("Registro inicial: " + cpu.getRegistro());

            // Vector de instrucciones
            InstruccionMicro[] instrucciones = {

                new SumaMicro(50),
                new DivisionMicro(2),
                new SumaMicro(200),
                new DivisionMicro(0)
            };

            for (InstruccionMicro instruccion : instrucciones) {

                try {

                    cpu.ejecutar(instruccion);

                } catch (MicroprocesadorException e) {

                    System.out.println("Error: " + e.getMessage());
                }

                System.out.println("Registro: " + cpu.getRegistro());
            }

        } catch (MicroprocesadorException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}