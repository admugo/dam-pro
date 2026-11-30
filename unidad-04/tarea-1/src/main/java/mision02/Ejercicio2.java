package mision02;

/**
 * Programa de prueba de la misión 2.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Ejercicio2 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 02: proyecto preparado");

        Espada basica = new Espada("Espada básica", "Madera", 10);
        Espada guerrera = new Espada("Espada guerrera", "Hierro", 25);
        Espada legendaria = new Espada("Espada legendaria", "Diamante", 50);

        basica.mostrarInformacion();
        guerrera.mostrarInformacion();
        legendaria.mostrarInformacion();

        //Espada excepcion1 = new Espada("   ", "Madera", 10);
        //Espada excepcion2 = new Espada("Espada excepción 2", "    ", 10);
        //Espada excepcion3 = new Espada("Espada excepción 3", "Madera", -10);

        Espada basica2 = new Espada("Espada básica", "Madera", 10);
        System.out.println(basica2);

        System.out.println("Misma referencia: " + (basica == basica2));
        System.out.println("Misma identidad: " + basica.equals(basica2));
        System.out.println("Identidad diferente: " + basica.equals(guerrera));
        System.out.println("Comparación con null: " + basica.equals(null));
        System.out.println("Comparación con otro tipo: " + basica.equals("Espada básica"));
        System.out.println("Mismo hash: " + (basica.hashCode() == basica2.hashCode()));


    }
}
