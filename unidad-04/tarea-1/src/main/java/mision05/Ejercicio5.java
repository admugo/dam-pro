package mision05;

/**
 * Programa de prueba de la misión 5.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Ejercicio5 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 05: proyecto preparado");

        PerfilJugador perfil1 = new PerfilJugador("Shadow");
        perfil1.mostrarPerfil();

        perfil1.subirNivel();
        perfil1.ganarExperiencia(40);
        perfil1.ganarExperiencia(60);
        perfil1.subirNivel();
        perfil1.ganarExperiencia(-10);
        perfil1.mostrarPerfil();

        // PerfilJugador excepcion1 = new PerfilJugador("");
        // PerfilJugador excepcion2 = new PerfilJugador("      ");

        System.out.println(perfil1);

        PerfilJugador perfil2 = new PerfilJugador("Shadow");
        PerfilJugador perfil3 = new PerfilJugador("Ghost");

        System.out.println("Misma referencia: " + (perfil1 == perfil2));
        System.out.println("Misma referencia: " + perfil1.equals(perfil2));
        System.out.println("Identidad diferente: " + perfil1.equals(perfil3));
        System.out.println("Comparación con null: " + perfil1.equals(null));
        System.out.println("Comparación con otro tipo: " + perfil1.equals("Shadow"));
        System.out.println("Mismo hash: " + (perfil1.hashCode() == perfil2.hashCode()));
    }
}
