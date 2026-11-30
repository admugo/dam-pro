package mision06;

/**
 * Programa de prueba de la misión 6.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Ejercicio6 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Pocion pocion1 = new Pocion("Alpha", 3);
        System.out.println(pocion1);

        System.out.println(pocion1.beber());
        System.out.println(pocion1.beber());
        System.out.println(pocion1.beber());
        System.out.println(pocion1.beber());

        System.out.println(pocion1);

        // Pocion excepcion1 = new Pocion("Alpha", 0);
        // Pocion excepcion2 = new Pocion("Alpha", 6);
        // Pocion excepcion3 = new Pocion("      ", 2);

        Pocion pocion2 = new Pocion("Alpha", 2);
        Pocion pocion3 = new Pocion("Beta", 2);

        System.out.println("Misma referencia: " + (pocion1 == pocion2));
        System.out.println("Iguales: " + pocion1.equals(pocion2));
        System.out.println("Distintos: " + pocion1.equals(pocion3));
        System.out.println("Null: " + pocion1.equals(null));
        System.out.println("Otra clase: " + pocion1.equals("Alpha"));
        System.out.println("Mismo hash: " + (pocion1.hashCode() == pocion2.hashCode()));
    }
}