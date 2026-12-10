final class RelojDigital {

    private int hora;
    private int minuto;
    private int segundo;
    private boolean modo24Horas;

    // Constructor por defecto
    public RelojDigital() {
        this(0, 0, 0, true);
    }

    // Constructor con parametros
    public RelojDigital(int hora, int minuto, int segundo, boolean modo24Horas) {
        setHora(hora);
        setMinuto(minuto);
        setSegundo(segundo);
        this.modo24Horas = modo24Horas;
    }

    // Getters
    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public int getSegundo() {
        return segundo;
    }

    public boolean isModo24Horas() {
        return modo24Horas;
    }

    // Setters
    public void setHora(int hora) {
        if (hora < 0 || hora > 23) {
            throw new IllegalArgumentException("Hora invalida");
        }
        this.hora = hora;
    }

    public void setMinuto(int minuto) {
        if (minuto < 0 || minuto > 59) {
            throw new IllegalArgumentException("Minuto invalido");
        }
        this.minuto = minuto;
    }

    public void setSegundo(int segundo) {
        if (segundo < 0 || segundo > 59) {
            throw new IllegalArgumentException("Segundo invalido");
        }
        this.segundo = segundo;
    }

    public void setModo24Horas(boolean modo24Horas) {
        this.modo24Horas = modo24Horas;
    }

    // Avanzar un segundo
    public void avanzarSegundo() {

        segundo++;

        if (segundo == 60) {
            segundo = 0;
            minuto++;
        }

        if (minuto == 60) {
            minuto = 0;
            hora++;
        }

        if (hora == 24) {
            hora = 0;
        }
    }

    // Mostrar la hora
    public String obtenerHoraFormateada() {

        if (isModo24Horas()) {
            return String.format("%02d:%02d:%02d", hora, minuto, segundo);
        }

        String periodo = "AM";
        int hora12 = hora;

        if (hora >= 12) {
            periodo = "PM";
        }

        if (hora > 12) {
            hora12 = hora - 12;
        }

        if (hora == 0) {
            hora12 = 12;
        }

        return String.format("%02d:%02d:%02d %s",
                hora12, minuto, segundo, periodo);
    }
}


// Clase principal
public class MainReloj {

    public static void main(String[] args) {

        RelojDigital reloj1 = new RelojDigital();

        System.out.println("Hora inicial: " + reloj1.obtenerHoraFormateada());

        RelojDigital reloj2 = new RelojDigital(23, 59, 59, true);

        System.out.println("Antes: " + reloj2.obtenerHoraFormateada());

        reloj2.avanzarSegundo();

        System.out.println("Despues: " + reloj2.obtenerHoraFormateada());

        // Prueba del cambio de dia
        if (reloj2.getHora() != 0 || reloj2.getMinuto() != 0
                || reloj2.getSegundo() != 0) {

            throw new AssertionError("Error en el cambio de dia");
        }

        System.out.println("Prueba correcta");

        // Cambiar el formato de la hora
        reloj2.setModo24Horas(false);

        System.out.println("Formato 12 horas: "
                + reloj2.obtenerHoraFormateada());

        reloj2.setModo24Horas(true);

        System.out.println("Formato 24 horas: "
                + reloj2.obtenerHoraFormateada());

        // Comprobar que la hora no cambio
        if (reloj2.getHora() != 0 || reloj2.getMinuto() != 0
                || reloj2.getSegundo() != 0) {

            throw new AssertionError("El cambio de formato altero la hora");
        }

        // Probar una hora invalida
        try {

            RelojDigital invalido = new RelojDigital(25, 0, 0, true);

            System.out.println(invalido.obtenerHoraFormateada());

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}