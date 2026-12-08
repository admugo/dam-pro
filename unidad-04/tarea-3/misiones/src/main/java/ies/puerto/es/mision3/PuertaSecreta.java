package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase PuertaSecreta.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class PuertaSecreta {
    private final String id;
    private final String codigo;
    private boolean abierta;

    /**
     * Constructor por defecto con identificador generado.
     */
    public PuertaSecreta() {
        this("P-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador de la puerta y valores iniciales por defecto.
     *
     * @param id String identificador de la puerta
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public PuertaSecreta(String id) {
        this(id, "0000", false);
    }

    /**
     * Constructor con identificador y codigo de acceso, inicialmente cerrada.
     *
     * @param id String identificador de la puerta
     * @param codigo String codigo de cuatro digitos
     * @throws IllegalArgumentException si el id o el codigo no son validos
     */
    public PuertaSecreta(String id, String codigo) {
        this(id, codigo, false);
    }

    /**
     * Constructor completo de la puerta secreta.
     *
     * @param id String identificador de la puerta
     * @param codigo String codigo de cuatro digitos
     * @param abierta boolean estado inicial de apertura
     * @throws IllegalArgumentException si el id es nulo/vacio o el codigo no tiene cuatro digitos
     */
    public PuertaSecreta(String id, String codigo, boolean abierta) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (codigo == null || !codigo.trim().matches("\\d{4}")) {
            throw new IllegalArgumentException();
        }
        this.codigo = codigo.trim();

        this.abierta = abierta;
    }

    /**
     * Funcion que intenta abrir la puerta comprobando si el codigo coincide.
     *
     * @param intento String codigo introducido
     * @return boolean true si el codigo es correcto y se abre, false en caso contrario
     */
    public boolean intentarAbrir(String intento) {
        if (intento != null && codigo.equals(intento.trim())) {
            abierta = true;
            return true;
        }
        return false;
    }

    /**
     * Funcion que cierra la puerta.
     */
    public void cerrar() {
        abierta = false;
    }

    public boolean estaAbierta() {
        return abierta;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PuertaSecreta that = (PuertaSecreta) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "PuertaSecreta{" +
                "id='" + id + '\'' +
                ", abierta=" + abierta +
                '}';
    }
}