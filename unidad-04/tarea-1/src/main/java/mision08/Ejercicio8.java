package mision08;

/**
 * Programa de prueba de la misión 8.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Ejercicio8 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 08: proyecto preparado");

        Cofre cofre1 = new Cofre("Alpha", 50);
        System.out.println(cofre1);

        System.out.println(cofre1.abrir());
        System.out.println(cofre1.abrir());
        System.out.println(cofre1);

        // Cofre excepcion1 = new Cofre("Alpha", 0);
        // Cofre excepcion2 = new Cofre("     ", 50);

        Cofre cofre2 = new Cofre("Alpha", 20);
        Cofre cofre3 = new Cofre("Beta", 20);

        System.out.println("Misma referencia: " + (cofre1 == cofre2));
        System.out.println("Iguales: " + cofre1.equals(cofre2));
        System.out.println("Distintos: " + cofre1.equals(cofre3));
        System.out.println("Null: " + cofre1.equals(null));
        System.out.println("Otra clase: " + cofre1.equals("Alpha"));
        System.out.println("Mismo hash: " + (cofre1.hashCode() == cofre2.hashCode()));
    }
}