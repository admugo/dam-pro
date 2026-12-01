package juego.mision01;

/**
 * Clase relacionada con el botin.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class Botin {

    /**
     * Constructor por defecto.
     */
    private Botin() {
    }

    /**
     * Funcion que realiza la suma del botin.
     *
     * @param valoresBotin int[] array de los valores del botin
     * @param umbralRareza int el umbral de rareza
     * @return long con la suma de los valores
     * @throws IllegalArgumentException si el array es nulo
     */
    public static long sumarBotinDeElite(int[] valoresBotin, int umbralRareza) {
        if (valoresBotin == null) {
            throw new IllegalArgumentException();
        }
        if (valoresBotin.length == 0L) {
            return 0L;
        }

        long suma = 0L;
        for (int valor : valoresBotin) {
            if (valor > umbralRareza) {
                suma += valor;
            }
        }


        return suma;
    }

}
