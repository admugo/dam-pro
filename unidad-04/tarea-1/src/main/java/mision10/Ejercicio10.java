package mision10;

/**
 * Programa de prueba de la misión 10.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Ejercicio10 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 10: proyecto preparado");

        Mision mision1 = new Mision("Alpha", 100);
        System.out.println(mision1);

        System.out.println(mision1.completar());
        System.out.println(mision1.completar());
        System.out.println(mision1);

        // Mision excepcion1 = new Mision("Alpha", 0);
        // Mision excepcion2 = new Mision("     ", 100);

        Mision mision2 = new Mision("Alpha", 50);
        Mision mision3 = new Mision("Beta", 50);

        System.out.println("Misma referencia: " + (mision1 == mision2));
        System.out.println("Iguales: " + mision1.equals(mision2));
        System.out.println("Distintos: " + mision1.equals(mision3));
        System.out.println("Null: " + mision1.equals(null));
        System.out.println("Otra clase: " + mision1.equals("Alpha"));
        System.out.println("Mismo hash: " + (mision1.hashCode() == mision2.hashCode()));
    }
}