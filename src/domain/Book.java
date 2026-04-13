package domain;

import utils.PackUtils;

public class Book {

    public static final int TITLE_LIMIT = 20;

    public static final int SIZE =  8 +                 // id
                                    2 * TITLE_LIMIT +   // tittle
                                    8 +                 // authorId
                                    8;                  // nextBookId

    private final long id;
    private final String title;
    private final long authorId;

    private long nextBookId;

    /**
     *
     * @param id        ID del book
     * @param title     Titulo del book
     * @param authorId  ID del autor de Book
     *
     * Constructora cuando el libro no tiene ninguno despues de el segun el Autor
     */
    public Book(long id, String title, long authorId) {
        this(id, title, authorId, -1L);
    }

    /**
     *
     * @param id            ID del book
     * @param title         Titulo del book
     * @param authorId      ID del autor de Book
     * @param nextBookId    ID del siguiente libro en la lista de libros del Author
     *
     * Constructora de la clase Book, cuando la lista es mayor y el libro no es el ultimo de la lista de libros del Autor
     */
    public Book(long id, String title, long authorId, long nextBookId) {
        this.id = id;
        this.title = title;
        this.authorId = authorId;
        this.nextBookId = nextBookId;
    }

    /**
     *
     * @return devuelve "buffer", que es el array de Bytes que generamos con la informacion del Author
     */
    public byte[] toBytes() {
        byte[] buffer = new byte[SIZE];
        int offset = 0;

        PackUtils.packLong(id, buffer, offset);
        offset += Long.BYTES;

        PackUtils.packLimitedString(title, TITLE_LIMIT, buffer, offset);
        offset += TITLE_LIMIT * Character.BYTES;

        PackUtils.packLong(authorId, buffer, offset);
        offset += Long.BYTES;

        PackUtils.packLong(nextBookId, buffer, offset);

        return buffer;
    }

    /**
     *
     * @param record    Array de Bytes con la informacion del Author
     * @return          Devolvemos una nueva instancia de Author
     */
    public static Book fromBytes(byte[] record) {
        int offset = 0;

        long id = PackUtils.unpackLong(record, offset);
        offset += Long.BYTES;

        String title = PackUtils.unpackLimitedString(TITLE_LIMIT, record, offset);
        offset += TITLE_LIMIT * Character.BYTES;

        long authorId = PackUtils.unpackLong(record, offset);
        offset += Long.BYTES;

        long nextBookId = PackUtils.unpackLong(record, offset);

        return new Book(id, title, authorId, nextBookId);
    }

    /**
     *
     * @return Devolvemos el id de Book
     */
    public long getId() {
        return this.id;
    }

    /**
     *
     * @return Devolvemos el titulo de Book
     */
    public String getTitle() {
        return this.title;
    }

    /**
     *
     * @return Devolvemos el ID del autor de Book
     */
    public long getAuthorId() {
        return this.authorId;
    }

    /**
     *
     * @return  Devolvemos el ID del siguiente Book, en la lista de libros del Author
     */
    public long getNextBookId() {
        return this.nextBookId;
    }

    /**
     *
     * @param idBook ID del siguiente libro en la lista de libros del autor
     *
     * Declaramos en la clase, cual es el ID del siguiente libro en la listaMi
     */
    public void setNextBookId(long idBook) {
        this.nextBookId = idBook;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", authorId=" + authorId +
                ", nextBookId=" + nextBookId +
                '}';
    }
}
