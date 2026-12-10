import java.util.ArrayList;

// Clase abstracta
abstract class ElementoVirtual {

    private final String nombre;
    private CarpetaVirtual padre;

    public ElementoVirtual(String nombre) {

        if (nombre == null || nombre.isBlank() || nombre.contains("/")) {
            throw new IllegalArgumentException("Nombre invalido");
        }

        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Asignar carpeta padre
    final void asignarPadre(CarpetaVirtual carpeta) {

        if (padre != null) {
            throw new IllegalArgumentException(
                    "El elemento ya pertenece a una carpeta");
        }

        ElementoVirtual actual = carpeta;

        while (actual != null) {

            if (actual == this) {
                throw new IllegalArgumentException(
                        "No se permiten carpetas circulares");
            }

            actual = actual.padre;
        }

        padre = carpeta;
    }

    public abstract long calcularTamano();

    public abstract void mostrar(String espacio);
}


// Clase ArchivoVirtual
final class ArchivoVirtual extends ElementoVirtual {

    private int tamano;

    public ArchivoVirtual(String nombre, int tamano) {

        super(nombre);
        setTamano(tamano);
    }

    // Modificar el tamano
    public void setTamano(int tamano) {

        if (tamano < 0) {
            throw new IllegalArgumentException("Tamano invalido");
        }

        this.tamano = tamano;
    }

    @Override
    public long calcularTamano() {
        return tamano;
    }

    @Override
    public void mostrar(String espacio) {

        System.out.println(espacio + getNombre()
                + " (" + tamano + " KB)");
    }
}


// Clase CarpetaVirtual
final class CarpetaVirtual extends ElementoVirtual {

    private final ArrayList<ElementoVirtual> elementos = new ArrayList<>();

    public CarpetaVirtual(String nombre) {
        super(nombre);
    }

    // Agregar archivos o carpetas
    public void agregar(ElementoVirtual elemento) {

        if (elemento == null) {
            throw new IllegalArgumentException("Elemento invalido");
        }

        for (ElementoVirtual actual : elementos) {

            if (actual.getNombre().equals(elemento.getNombre())) {

                throw new IllegalArgumentException(
                        "El nombre ya existe en la carpeta");
            }
        }

        elemento.asignarPadre(this);

        elementos.add(elemento);
    }

    // Calcular el tamano de la carpeta
    @Override
    public long calcularTamano() {

        long total = 0;

        for (ElementoVirtual elemento : elementos) {

            total += elemento.calcularTamano();
        }

        return total;
    }

    // Mostrar el contenido
    @Override
    public void mostrar(String espacio) {

        System.out.println(espacio + getNombre() + "/");

        for (ElementoVirtual elemento : elementos) {

            elemento.mostrar(espacio + "  ");
        }
    }
}


// Clase principal
public class MainArchivos {

    public static void main(String[] args) {

        // Crear carpetas y archivos
        CarpetaVirtual raiz = new CarpetaVirtual("Documentos");

        CarpetaVirtual trabajos = new CarpetaVirtual("Trabajos");

        ArchivoVirtual archivo = new ArchivoVirtual("Java.txt", 50);

        // Agregar elementos
        raiz.agregar(archivo);

        raiz.agregar(trabajos);

        trabajos.agregar(new ArchivoVirtual("Taller.pdf", 200));

        // Modificar el tamano del archivo
        archivo.setTamano(100);

        // Mostrar archivos y carpetas
        raiz.mostrar("");

        System.out.println("Tamano total: "
                + raiz.calcularTamano() + " KB");

        // Probar un tamano invalido
        try {

            archivo.setTamano(-20);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar una carpeta circular
        try {

            trabajos.agregar(raiz);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Probar un archivo repetido
        try {

            raiz.agregar(new ArchivoVirtual("Java.txt", 10));

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Tamano final: "
                + raiz.calcularTamano() + " KB");
    }
}