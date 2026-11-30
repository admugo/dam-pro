package mision04;

/**
 * Programa de prueba de la misión 4.
 * @author Alumno
 * @version 1.0
 */
public class Ejercicio4 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 04: proyecto preparado");

        Monedero monedero1 = new Monedero("Shadow");
        System.out.println("Inicial: " + monedero1.getMonedas());

        monedero1.ganarMonedas(50);
        System.out.println("Tras ganar: " + monedero1.getMonedas());

        monedero1.gastarMonedas(80);
        System.out.println("Tras comprar: " + monedero1.getMonedas());

        monedero1.gastarMonedas(200);
        monedero1.gastarMonedas(-50);
        System.out.println("Final: " + monedero1.getMonedas());

//        Monedero excepcion1 = new Monedero("");
//        Monedero excepcion2 = new Monedero("     ");


    }
}
