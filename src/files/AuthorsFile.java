package files;

import domain.Author;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class AuthorsFile {

    private final RandomAccessFile authors;

    /**
     *
     * @param fname
     * @throws IOException
     */
    public AuthorsFile(String fname) throws IOException {
        this.authors = new RandomAccessFile(fname, "rw");
    }

    /**
     *
     * @param author        Instancia de la clase Author
     * @throws IOException
     */
    public void writeAuthor(Author author) throws IOException {
        long position = (author.getId() - 1) * Author.SIZE;
        authors.seek(position);
        authors.write(author.toBytes());
    }

    /**
     *
     * @param idAuthor      ID de la instancia de la clase Author
     * @return              Devolvemos el fromBytes de la clase Author
     * @throws IOException
     */
    public Author readAuthor(long idAuthor) throws IOException {
        long position = (idAuthor - 1) * Author.SIZE;
        authors.seek(position);
        byte[] record = new byte[Author.SIZE];
        authors.readFully(record);
        return Author.fromBytes(record);
    }

    /**
     *
     * @return              Devolvemos el numero de Autores que tenemos registrados
     * @throws IOException
     */
    public long numAuthors() throws IOException {
        return authors.length() / Author.SIZE;
    }

    /**
     *
     * @return              Augmentamos en una unidad la cantidad de Authors
     * @throws IOException
     */
    public long nextAuthorId() throws IOException {
        return numAuthors() + 1;
    }

    /**
     *
     * @param idAuthor      ID del Author que vamos a comprobar
     * @return              Devolvemos true si la ID del Author esta dentro de los numeros de autores que tenemos
     * @throws IOException
     */
    public boolean isValidId(long idAuthor) throws IOException {
        return idAuthor >= 1 && idAuthor <= numAuthors();
    }

    /**
     * @throws IOException
     *
     * Reseteamos el archivo
     */
    public void reset() throws IOException {
        authors.setLength(0);
    }

    /**
     * @throws IOException
     *
     * Cerramos el archivo
     */
    public void close() throws IOException {
        authors.close();
    }
}
