package ies.puerto.es.mision8;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase SalaMultijugador.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class SalaMultijugador {
    private final String id;
    private final String codigo;
    private boolean ocupada;

    /**
     * Constructor por defecto con identificador generado.
     */
    public SalaMultijugador() {
        this("S-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador de la sala y valores iniciales por defecto.
     *
     * @param id String identificador de la sala
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public SalaMultijugador(String id) {
        this(id, "ABC123", false);
    }

    /**
     * Constructor con identificador y codigo de acceso, inicialmente libre.
     *
     * @param id String identificador de la sala
     * @param codigo String codigo alfanumerico de seis caracteres
     * @throws IllegalArgumentException si el id o el codigo no son validos
     */
    public SalaMultijugador(String id, String codigo) {
        this(id, codigo, false);
    }

    /**
     * Constructor completo de la sala multijugador.
     *
     * @param id String identificador de la sala
     * @param codigo String codigo alfanumerico de seis caracteres
     * @param ocupada boolean estado inicial de ocupacion
     * @throws IllegalArgumentException si el id es nulo/vacio o el codigo no es valido
     */
    public SalaMultijugador(String id, String codigo, boolean ocupada) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (!esCodigoValido(codigo)) {
            throw new IllegalArgumentException();
        }
        this.codigo = codigo;

        this.ocupada = ocupada;
    }

    /**
     * Funcion que comprueba si un codigo tiene exactamente seis caracteres de A-Z o 0-9.
     *
     * @param codigo String codigo a validar
     * @return boolean true si el codigo es valido, false si es nulo o no cumple el formato
     */
    public static boolean esCodigoValido(String codigo) {
        if (codigo == null) {
            return false;
        }
        return codigo.matches("[A-Z0-9]{6}");
    }

    /**
     * Funcion que permite entrar en la sala si el codigo coincide y la sala esta libre.
     *
     * @param intento String codigo introducido para acceder
     * @return boolean true si se entro en la sala, false en caso contrario
     */
    public boolean entrar(String intento) {
        if (ocupada || intento == null || !codigo.equals(intento)) {
            return false;
        }
        ocupada = true;
        return true;
    }

    public boolean estaOcupada() {
        return ocupada;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        SalaMultijugador sala = (SalaMultijugador) otro;
        return Objects.equals(id, sala.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "SalaMultijugador{" +
                "id='" + id + '\'' +
                ", ocupada=" + ocupada +
                '}';
    }
}