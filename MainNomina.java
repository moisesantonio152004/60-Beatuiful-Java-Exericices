// Clase padre
class Empleado {

    private final String cedula;
    private final String nombre;
    private final double salarioBase;

    public Empleado(String cedula, String nombre, double salarioBase) {

        this.cedula = cedula;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public double calcularSalarioNeto() {
        return salarioBase;
    }

    // Comparar empleados por cedula
    @Override
    public boolean equals(Object objeto) {

        if (objeto instanceof Empleado empleado) {
            return cedula.equals(empleado.cedula);
        }

        return false;
    }

    @Override
    public int hashCode() {
        return cedula.hashCode();
    }

    @Override
    public String toString() {
        return "Cedula: " + cedula + " | Nombre: " + nombre;
    }
}


// Clase EmpleadoPorHoras
class EmpleadoPorHoras extends Empleado {

    private final int horasTrabajadas;
    private final double tarifaHora;

    public EmpleadoPorHoras(String cedula, String nombre,
                            int horasTrabajadas, double tarifaHora) {

        super(cedula, nombre, 0);

        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
    }

    @Override
    public double calcularSalarioNeto() {

        double pagoSemanal;

        if (horasTrabajadas > 40) {

            int horasExtras = horasTrabajadas - 40;

            pagoSemanal = 40 * tarifaHora
                    + horasExtras * tarifaHora * 1.5;

        } else {

            pagoSemanal = horasTrabajadas * tarifaHora;
        }

        return pagoSemanal * 4;
    }

    @Override
    public String toString() {

        return super.toString() 
                + " | Horas semanales: " + horasTrabajadas
                + " | Tarifa por hora: " + tarifaHora;
    }
}


// Clase Gerente
class Gerente extends Empleado {

    private final double bonoGerencial;
    private final String departamento;

    public Gerente(String cedula, String nombre, double salarioBase,
                   double bonoGerencial, String departamento) {

        super(cedula, nombre, salarioBase);

        this.bonoGerencial = bonoGerencial;
        this.departamento = departamento;
    }

    @Override
    public double calcularSalarioNeto() {

        return super.calcularSalarioNeto() + bonoGerencial;
    }

    @Override
    public String toString() {

        return super.toString() 
                + " | Departamento: " + departamento
                + " | Bono: " + bonoGerencial;
    }
}


// Clase principal
public class MainNomina {

    public static void main(String[] args) {

        // Crear empleados
        Empleado empleado = new Empleado("001", "Moises", 1800000);

        Empleado porHoras = new EmpleadoPorHoras(
                "002", "Carlos", 45, 10000);

        Empleado gerente = new Gerente(
                "003", "Ana", 4000000, 500000, "Ventas");

        Empleado otro = new Empleado("001", "Moises", 2000000);

        // Comparar empleados
        System.out.println("Misma cedula: " + empleado.equals(otro));

        System.out.println("Distinta cedula: " + empleado.equals(gerente));

        // Vector de empleados
        Empleado[] empleados = {empleado, porHoras, gerente};

        double total = 0;

        // Calcular nomina
        for (Empleado persona : empleados) {

            double salario = persona.calcularSalarioNeto();

            System.out.println(persona);

            System.out.printf("Salario mensual: $%.2f%n", salario);

            System.out.println("--------------------");

            total += salario;
        }

        System.out.printf("Total nomina: $%.2f%n", total);
    }
}