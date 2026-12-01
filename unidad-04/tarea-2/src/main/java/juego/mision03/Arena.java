package juego.mision03;

/**
 * Clase relacionada con la arena.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class Arena {

    /**
     * Costructor por defecto.
     */
    private Arena() {
    }

    /**
     * Funcion que cuenta la cantidad de valores dentro de un rango
     *
     * @param niveles String con los valores separados por comas
     * @param nivelMinimo int valor minimo
     * @param nivelMaximo int valor maximo
     * @return int cantidad de valores dentro del rango
     * @throws IllegalArgumentException si niveles es null o vacio, o el nivel minimo
     * del rango es mayor al maximo
     */
    public static int contarRivalesEnRango(String niveles, int nivelMinimo, int nivelMaximo) {
        if (niveles == null || niveles.isBlank()) {
            throw new IllegalArgumentException();
        }

        if (nivelMaximo < nivelMinimo) {
            throw new IllegalArgumentException();
        }

        int rivales = 0;

        niveles = niveles.replace(" ", "");
        String[] arrayNiveles = niveles.split(",");

        for (int i = 0; i < arrayNiveles.length; i++) {
            if (arrayNiveles[i] == null || arrayNiveles[i].isBlank()) {
                throw new IllegalArgumentException();
            }
            int valor = Integer.parseInt(arrayNiveles[i]);
            if (valor >= nivelMinimo && valor <= nivelMaximo) {
                rivales++;
            }
        }

        return rivales;

    }

}
