package files;

import domain.Author;
import domain.Book;

import java.io.IOException;
import java.io.RandomAccessFile;

public class BooksFile {

    private final RandomAccessFile books;

    /**
     *
     * @param fname
     * @throws IOException
     */
    public BooksFile(String fname) throws IOException {
        this.books = new RandomAccessFile(fname, "rw");
    }

    /**
     *
     * @param book          Instancia de la clase Book
     * @throws IOException
     */
    public void writeBook(Book book) throws IOException {
        long position = (book.getId() - 1) * Book.SIZE;
        books.seek(position);
        books.write(book.toBytes());
    }

    /**
     *
     * @param idBook        ID de la instancia Book
     * @return              Devolvemos el fromBytes de la clase Book
     * @throws IOException
     */
    public Book readBook(long idBook) throws IOException {
        long position = (idBook - 1) * Book.SIZE;
        books.seek(position);
        byte[] record = new byte[Book.SIZE];
        books.readFully(record);
        return Book.fromBytes(record);
    }

    /**
     *
     * @param author        Instancia de la clase Author
     * @return              Devolvemos un array de Books de los libros del Author
     * @throws IOException
     *
     * Creamos un array de tipo Books del tamaño de los libros que tiene el Author
     * Iteramos por todos los libros que tenemos guardados y miramos que libros son del Autor
     * Devolvemos el array de libros
     */
    public Book[] getBooksForAuthor(Author author) throws IOException {
        Book[] books = new Book[author.getNumBooks()];
        int index = 0;
        for (long i = 1; i <= numBooks(); i++) {
            Book book = readBook(i);
            if (book.getAuthorId() == author.getId()) {
                books[index++] = book;
            }
        }

        return books;
    }

    /**
     *
     * @return              Devolvemos el numero de Autores que tenemos registrados
     * @throws IOException
     */
    public long numBooks() throws IOException {
        return books.length() / Book.SIZE;
    }

    /**
     *
     * @return              Augmentamos en una unidad la cantidad de Books
     * @throws IOException
     */
    public long nextBookId() throws IOException {
        return numBooks() + 1;
    }

    /**
     *
     * @param idBook        ID del Book que vamos a comprobar
     * @return              Devolvemos true si la ID del Book esta dentro de los numeros de autores que tenemos
     * @throws IOException
     */
    public boolean isValidId(long idBook) throws IOException {
        return idBook >= 1 && idBook <= numBooks();
    }

    /**
     * @throws IOException
     *
     * Reseteamos el archivo
     */
    public void reset() throws IOException {
        books.setLength(0);
    }

    /**
     * @throws IOException
     *
     * Cerramos el archivo
     */
    public void close() throws IOException {
        books.close();
    }
}
