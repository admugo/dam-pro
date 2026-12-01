package juego.mision02;

/**
 * Clase relacionada con la mochila.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class Mochila {
    /**
     * Constructor por defecto.
     */
    private Mochila() {
    }

    /**
     * Funcion que devuelve una copia de un array con los numeros negativos al fondo.
     *
     * @param mochila int[] array con valores que hay que ordenar
     * @return int[] array con los valores negativos al fondo
     * @throws IllegalArgumentException si el array es nulo
     */
    public static int[] moverMaldicionesAlFondo(int[] mochila) {
        if (mochila == null) {
            throw new IllegalArgumentException();
        }
        if (mochila.length == 0) {
            return new int[0];
        }

        int[] mochilaOrdenada = new int[mochila.length];

        int posicion = 0;
        for (int i = 0; i < mochila.length; i++) {
            if (mochila[i] >= 0) {
                mochilaOrdenada[posicion] = mochila[i];
                posicion++;
            }
        }
        for (int i = 0; i < mochila.length || posicion < mochila.length; i++) {
            if (mochila[i] < 0) {
                mochilaOrdenada[posicion] = mochila[i];
                posicion++;
            }
        }

        return mochilaOrdenada;
    }

}
