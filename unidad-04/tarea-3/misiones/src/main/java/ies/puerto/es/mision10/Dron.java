package ies.puerto.es.mision10;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase Dron.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class Dron {
    private final String id;
    private final String alias;
    private int sector;
    private static int totalCreados;

    /**
     * Constructor por defecto con identificador generado.
     */
    public Dron() {
        this("D-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador del dron y valores iniciales por defecto.
     *
     * @param id String identificador del dron
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public Dron(String id) {
        this(id, "Dron", 0);
    }

    /**
     * Constructor con identificador y alias, iniciando en el sector 0.
     *
     * @param id String identificador del dron
     * @param alias String alias del dron
     * @throws IllegalArgumentException si el id o el alias son nulos o estan en blanco
     */
    public Dron(String id, String alias) {
        this(id, alias, 0);
    }

    /**
     * Constructor completo del dron.
     *
     * @param id String identificador del dron
     * @param alias String alias del dron
     * @param sector int sector inicial no negativo
     * @throws IllegalArgumentException si algun parametro no es valido
     */
    public Dron(String id, String alias, int sector) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (alias == null || alias.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.alias = alias.trim();

        if (sector < 0) {
            throw new IllegalArgumentException();
        }
        this.sector = sector;

        totalCreados++;
    }

    /**
     * Funcion que desplaza el dron a un sector destino valido.
     *
     * @param sectorDestino int sector objetivo no negativo
     * @throws IllegalArgumentException si el sector destino es negativo
     */
    public void moverA(int sectorDestino) {
        if (sectorDestino < 0) {
            throw new IllegalArgumentException();
        }
        sector = sectorDestino;
    }

    public int getSector() {
        return sector;
    }

    public static int getTotalCreados() {
        return totalCreados;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Dron dron = (Dron) otro;
        return Objects.equals(id, dron.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Dron{" +
                "id='" + id + '\'' +
                ", alias='" + alias + '\'' +
                ", sector=" + sector +
                '}';
    }
}