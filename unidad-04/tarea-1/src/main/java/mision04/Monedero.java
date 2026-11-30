package mision04;

import java.util.Objects;

/**
 * Representa un monedero del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Monedero {
    private String propietario;
    private int monedas;

    /**
     * Constructor por defecto
     */
    public Monedero(){

    }

    /**
     * Constructor de la clase.
     *
     * @param propietario String nombre del propietario
     * @throws IllegalArgumentException si el texto es nulo o vacio
     */
    public Monedero(String propietario) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException("El propietario no puede estar vacío");
        }
        this.propietario = propietario;
        monedas = 100;
    }

    /**
     * Funcion que suma una cantidad al numero total de monedas en el monedero.
     *
     * @param cantidad int cantidad de monedas a sumar
     * @throws IllegalArgumentException si la cantidad es negativa
     */
    public void ganarMonedas(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        monedas += cantidad;
    }

    /**
     * Funcion que suma una cantidad al numero total de monedas en el monedero.
     * Rechaza cantidades no positivas o superiores a monedas.
     *
     * @param cantidad int cantidad de monedas a restar
     */
    public void gastarMonedas(int cantidad) {
        if (cantidad > this.monedas) {
            System.out.println("Compra rechazada");
            return;
        }
        if (cantidad <= 0) {
            System.out.println("Cantidad no válida");
            return;
        }
        monedas -= cantidad;
    }

    public int getMonedas() {
        return monedas;
    }

    @Override
    public String toString() {
        return propietario + " | Monedas: " + monedas;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Monedero monedero = (Monedero) o;
        return Objects.equals(propietario, monedero.propietario);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(propietario);
    }
}
