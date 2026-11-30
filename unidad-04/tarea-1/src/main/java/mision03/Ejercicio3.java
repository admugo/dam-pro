package mision03;

/**
 * Programa de prueba de la misión 3.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Ejercicio3 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 03: proyecto preparado");

        Jugador jugador1 = new Jugador("Shadow");

        jugador1.mostrarVida();
        jugador1.recibirDanio(30);
        jugador1.mostrarVida();
        jugador1.recibirDanio(20);
        jugador1.mostrarVida();
        jugador1.curar(25);
        jugador1.mostrarVida();

        //Jugador excepcion1 = new Jugador("");
        //Jugador excepcion2 = new Jugador("      ");

        System.out.println(jugador1);
        Jugador jugador2 = new Jugador("Shadow");
        Jugador jugador3 = new Jugador("Ghost");

        System.out.println("Misma referencia: " + (jugador1 == jugador2));
        System.out.println("Misma identidad: " + jugador1.equals(jugador2));
        System.out.println("Identidad diferente: " + jugador1.equals(jugador3));
        System.out.println("Comparación con null: " + jugador1.equals(null));
        System.out.println("Comparación con otro tipo: " + jugador1.equals("Shadow"));
        System.out.println("Mismo hash: " + (jugador1.hashCode() == jugador2.hashCode()));

    }
}
