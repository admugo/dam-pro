package mision04;

/**
 * Programa de prueba de la misión 4.
 *
 * @author admugo
 * @version 1.0.1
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

        System.out.println(monedero1);

        Monedero monedero2 = new Monedero("Shadow");
        Monedero monedero3 = new Monedero("Ghost");

        System.out.println("Misma referencia: " + (monedero1 == monedero2));
        System.out.println("Misma identidad: " + monedero1.equals(monedero2));
        System.out.println("Identidad diferente: " + monedero1.equals(monedero3));
        System.out.println("Comparación con null: " + monedero1.equals(null));
        System.out.println("Comparación con otro tipo: " + monedero1.equals("Shadow"));
        System.out.println("Mismo hash: " + (monedero1.hashCode() == monedero2.hashCode()));

    }
}
