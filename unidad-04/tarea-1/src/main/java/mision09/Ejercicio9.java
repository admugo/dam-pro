package mision09;

/**
 * Programa de prueba de la misión 9.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Ejercicio9 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 09: proyecto preparado");

        Montura montura1 = new Montura("Alpha", 60);
        System.out.println(montura1);

        System.out.println(montura1.viajar());
        System.out.println(montura1.viajar());
        System.out.println(montura1.viajar());
        System.out.println(montura1);

        // Montura excepcion1 = new Montura("Alpha", -1);
        // Montura excepcion2 = new Montura("Alpha", 101);
        // Montura excepcion3 = new Montura("     ", 50);

        Montura montura2 = new Montura("Alpha", 40);
        Montura montura3 = new Montura("Beta", 40);

        System.out.println("Misma referencia: " + (montura1 == montura2));
        System.out.println("Iguales: " + montura1.equals(montura2));
        System.out.println("Distintos: " + montura1.equals(montura3));
        System.out.println("Null: " + montura1.equals(null));
        System.out.println("Otra clase: " + montura1.equals("Alpha"));
        System.out.println("Mismo hash: " + (montura1.hashCode() == montura2.hashCode()));
    }
}