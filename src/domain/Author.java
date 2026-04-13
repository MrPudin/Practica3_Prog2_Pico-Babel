package domain;

import utils.PackUtils;

import javax.swing.*;

public class Author {

    public static final int NAME_LIMIT = 20;

    public static final int SIZE =  8 +                 // id
                                    2 * NAME_LIMIT +    // name
                                    4 +                 // numBooks
                                    8 +                 // firsBookId
                                    8;                  // lastBookId

    private final long id;
    private final String name;

    private int  numBooks;
    private long firstBookId;
    private long lastBookId;

    /**
     *
     * @param id    Author ID
     * @param name  Author Name
     *
     * Constructora de la clase Author, cuando es recien creado.
     */
    public Author(long id, String name) {
        this(id, name, 0, -1L, -1L);
    }

    /**
     *
     * @param id            Author ID
     * @param name          Author Name
     * @param numBooks      Numero de Libros del Author
     * @param firstBookId   ID del primer libro que publico el autor
     * @param lastBookId    ID del ultimo libro que publico el autor
     *
     * Constructora de la clase Author
     */
    public Author(long id, String name, int numBooks, long firstBookId, long lastBookId) {
        this.id = id;
        this.name = name;
        this.numBooks = numBooks;
        this.firstBookId = firstBookId;
        this.lastBookId = lastBookId;
    }

    /**
     *
     * @param idBook    ID del libro que añadimos a la coleccion del Autor
     *
     * Miramos cuantos libros tiene el autor, si es el primero, idBook sera el primer y ultimo libro del Autor,
     * en caso contrario, solo se actualizara el ultimo
     * Augmentamos en uno la cantidad de libros del autor
     */
    public void addBookId(long idBook) {
        if (numBooks == 0) {
            firstBookId = idBook;
        }

        lastBookId = idBook;
        ++ numBooks;
    }

    /**
     *
     * @return Devolvemos "buffer", que es el array de Bytes que generamos con la informacion del Author
     */
    public byte[] toBytes() {
        byte[] buffer = new byte[SIZE];
        int offset = 0;

        PackUtils.packLong(id, buffer, offset);
        offset += Long.BYTES;

        PackUtils.packLimitedString(name, NAME_LIMIT, buffer, offset);
        offset += NAME_LIMIT * Character.BYTES;

        PackUtils.packInt(numBooks, buffer, offset);
        offset += Integer.BYTES;

        PackUtils.packLong(firstBookId, buffer, offset);
        offset += Long.BYTES;

        PackUtils.packLong(lastBookId, buffer, offset);

        return buffer;
    }

    /**
     *
     * @param record    Array de Bytes con la informacion del Author
     * @return          Devolvemos una nueva instancia de Author
     */
    public static Author fromBytes(byte[] record) {
        int offset = 0;

        long id = PackUtils.unpackLong(record, offset);
        offset += Long.BYTES;

        String name = PackUtils.unpackLimitedString(NAME_LIMIT, record, offset);
        offset += NAME_LIMIT * Character.BYTES;

        int numBooks = PackUtils.unpackInt(record, offset);
        offset += Integer.BYTES;

        long firstBookId = PackUtils.unpackLong(record, offset);
        offset += Long.BYTES;

        long lastBookId = PackUtils.unpackLong(record, offset);

        return new Author(id, name, numBooks, firstBookId, lastBookId);
    }

    /**
     *
     * @return Devolvemos el id de Author
     */
    public long getId() {
        return this.id;
    }

    /**
     *
     * @return Devolvemos el nombre de Author
     */
    public String getName() {
        return this.name;
    }

    /**
     *
     * @return Devolvemos el ID del ultimo libro publicado por el Author
     */
    public long getLastBookId() {
        return this.lastBookId;
    }

    /**
     *
     * @return Devolvemos el numero de libros que publico el Author
     */
    public int getNumBooks() {
        return this.numBooks;
    }

    /**
     *
     * @return Devolvemos el ID del primer libro publicado por el Author
     */
    public long getFirstBookId() {
        return this.firstBookId;
    }

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", numBooks=" + numBooks +
                ", firstBookId=" + firstBookId +
                ", lastBookId=" + lastBookId +
                '}';
    }
}
