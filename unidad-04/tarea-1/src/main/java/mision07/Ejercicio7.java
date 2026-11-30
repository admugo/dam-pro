package mision07;

/**
 * Programa de prueba de la misión 7.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Ejercicio7 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 07: proyecto preparado");

        Armadura armadura1 = new Armadura("Alpha", 80);
        System.out.println(armadura1);

        System.out.println(armadura1.recibirGolpe());
        System.out.println(armadura1.recibirGolpe());
        System.out.println(armadura1);

        // Armadura excepcion1 = new Armadura("Alpha", -1);
        // Armadura excepcion2 = new Armadura("Alpha", 101);
        // Armadura excepcion3 = new Armadura("     ", 50);

        Armadura armadura2 = new Armadura("Alpha", 50);
        Armadura armadura3 = new Armadura("Beta", 50);

        System.out.println("Misma referencia: " + (armadura1 == armadura2));
        System.out.println("Iguales: " + armadura1.equals(armadura2));
        System.out.println("Distintos: " + armadura1.equals(armadura3));
        System.out.println("Null: " + armadura1.equals(null));
        System.out.println("Otra clase: " + armadura1.equals("Alpha"));
        System.out.println("Mismo hash: " + (armadura1.hashCode() == armadura2.hashCode()));
    }
}