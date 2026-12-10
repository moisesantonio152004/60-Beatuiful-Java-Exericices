// Clase PaquetePostal
final class PaquetePostal {

    private final String codigo;
    private String destino;
    private double peso;

    // Constructor parametrizado
    public PaquetePostal(String codigo, String destino, double peso) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Codigo invalido");
        }

        this.codigo = codigo;
        setDestino(destino);
        setPeso(peso);
    }

    // Modificar destino
    public void setDestino(String destino) {

        if (destino == null || destino.isBlank()) {
            throw new IllegalArgumentException("Destino invalido");
        }

        this.destino = destino;
    }

    // Modificar peso
    public void setPeso(double peso) {

        if (!(peso > 0 && peso <= 30)) {
            throw new IllegalArgumentException("Peso invalido");
        }

        this.peso = peso;
    }

    // Calcular costo del envio
    public double calcularCosto() {
        return peso * 5000;
    }

    // Mostrar informacion del paquete
    @Override
    public String toString() {

        return "Codigo: " + codigo + " | Destino: " + destino
                + " | Peso: " + peso + " kg | Costo: $" + calcularCosto();
    }
}


// Clase principal
public class MainPaquetes {

    public static void main(String[] args) {

        // Crear paquetes
        PaquetePostal paquete1 = new PaquetePostal("001", "Cartagena", 5);

        PaquetePostal paquete2 = new PaquetePostal("002", "Bogota", 10);

        // Mostrar paquetes
        System.out.println(paquete1);
        System.out.println(paquete2);

        // Modificar los datos
        paquete1.setPeso(8);
        paquete1.setDestino("Barranquilla");

        // Probar peso invalido
        try {

            paquete1.setPeso(40);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar destino invalido
        try {

            paquete1.setDestino("");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Comprobar que los datos validos se conservaron
        System.out.println("Paquete actualizado:");
        System.out.println(paquete1);
    }
}