import java.util.Random;

// Clase DadoElectronico
final class DadoElectronico {

    private final int caras;
    private int valor;
    private final Random aleatorio = new Random();

    // Constructor parametrizado
    public DadoElectronico(int caras) {

        if (caras < 2) {
            throw new IllegalArgumentException(
                    "El dado debe tener minimo 2 caras");
        }

        this.caras = caras;
        this.valor = 1;
    }

    // Getters
    public int getCaras() {
        return caras;
    }

    public int getValor() {
        return valor;
    }

    // Setter con validacion
    public void setValor(int valor) {

        if (valor < 1 || valor > caras) {
            throw new IllegalArgumentException(
                    "Valor fuera del rango del dado");
        }

        this.valor = valor;
    }

    // Lanzar el dado
    public void lanzar() {

        setValor(aleatorio.nextInt(caras) + 1);
    }

    // Comparar dos dados
    public boolean comparar(DadoElectronico otro) {

        return otro != null && valor == otro.getValor();
    }
}


// Clase principal
public class MainDado {

    public static void main(String[] args) {

        // Crear dos dados
        DadoElectronico dado1 = new DadoElectronico(6);
        DadoElectronico dado2 = new DadoElectronico(6);

        System.out.println("Caras: " + dado1.getCaras());

        // Lanzar los dados
        dado1.lanzar();
        dado2.lanzar();

        System.out.println("Dado 1: " + dado1.getValor());
        System.out.println("Dado 2: " + dado2.getValor());

        // Comparar los dados
        if (dado1.comparar(dado2)) {

            System.out.println("Los dados tienen el mismo valor");

        } else {

            System.out.println("Los dados tienen valores diferentes");
        }

        // Cambiar el valor del dado
        dado1.setValor(4);

        // Probar un valor invalido
        try {

            dado1.setValor(8);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que el valor anterior no cambio
        System.out.println("Valor actual del dado 1: " + dado1.getValor());

        // Probar un dado invalido
        try {

            DadoElectronico invalido = new DadoElectronico(1);

            System.out.println(invalido.getCaras());

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }
}