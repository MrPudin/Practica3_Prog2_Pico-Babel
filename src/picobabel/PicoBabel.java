package picobabel;

import acm.program.CommandLineProgram;
import domain.Author;
import domain.Book;
import files.AuthorsFile;
import files.BooksFile;
import files.Logger;

import java.io.*;
import java.util.StringTokenizer;

public class PicoBabel extends CommandLineProgram {

    private static final String MOVEMENTS = "movements.csv";
    private static final String LOG       = "logger.log";
    private static final String AUTHORS   = "authorsDB.dat";
    private static final String BOOKS     = "booksDB.dat";

    private BufferedReader movements;
    private Logger         logger;
    private AuthorsFile    authorsDB;
    private BooksFile      booksDB;

    public static void main(String[] args) {
        new PicoBabel().start(args);
    }

    @Override
    public void run() {
        try {
            openFiles();
            resetData();
            processMovements();
        } catch (IOException e) {
            println("Glups !!!");
            e.printStackTrace(getWriter());
        } finally {
            try {
                closeFiles();
            } catch (IOException e) {
                e.printStackTrace(getWriter());
            }
        }
    }

    private void openFiles() throws IOException {
        movements = new BufferedReader(new FileReader(MOVEMENTS));
        logger = new Logger(LOG);
        authorsDB = new AuthorsFile(AUTHORS);
        booksDB = new BooksFile(BOOKS);
    }

    private void resetData() throws IOException {
        authorsDB.reset();
        booksDB.reset();
    }

    private void closeFiles() throws IOException {
        movements.close();
        logger.close();
        authorsDB.close();
        booksDB.close();
    }

    private void processMovements() throws IOException {
        String line = this.movements.readLine();
        while (line != null) {
            processMovement(line);
            line = this.movements.readLine();
        }
    }

    private void processMovement(String line) throws IOException {
        StringTokenizer st = new StringTokenizer(line, ",");
        String op = st.nextToken();

        processMovementSelection(op, st);
    }

    private void processMovementSelection(String operation, StringTokenizer args) throws IOException {
        switch (operation) {
            case "ALTA_AUTOR" -> addAuthorOperation(args);
            case "ALTA_LIBRO" -> addBookOperation(args);
            case "INFO_AUTOR" -> infoAuthorOperation(args);
            case "INFO_LIBRO" -> infoBookOperation(args);
            default -> this.logger.errorUnknownOperation("operación inválida: \"" + operation + "\"");
        }
    }



    // Author Add Operations

    private void addAuthorOperation(StringTokenizer args) throws IOException {
        String author = args.nextToken();
        addAuthorOperation(author);
    }

    private void addAuthorOperation(String name) throws IOException {
        long id = this.authorsDB.nextAuthorId();
        Author author = new Author(id, name);

        this.authorsDB.writeAuthor(author);
        this.logger.okNewAuthor(author);
    }


    // Book Add Operations

    private void addBookOperation(StringTokenizer args) throws IOException {
        String book = args.nextToken();
        long authorId = Long.parseLong(args.nextToken());
        addBookOperation(book, authorId);
    }

    private void addBookOperation(String bookTitle, long authorId) throws IOException {
        if (authorsDB.isValidId(authorId)) {
            long id = this.booksDB.nextBookId();
            Book book = new Book(id, bookTitle, authorId);

            this.booksDB.writeBook(book);


            Author author = authorsDB.readAuthor(authorId);
            author.addBookId(id);
            this.authorsDB.writeAuthor(author);

            this.logger.okNewBook(book);

        } else {
            this.logger.errorNewBook(authorId);
        }

    }

    // Author Info Operations

    private void infoAuthorOperation(StringTokenizer args) throws  IOException {
        long authorId = Long.parseLong(args.nextToken());
        infoAuthorOperation(authorId);
    }

    private void infoAuthorOperation(long authorId) throws IOException {
        if (authorsDB.isValidId(authorId)) {
            Author author = authorsDB.readAuthor(authorId);
            Book[] authorBooks = booksDB.getBooksForAuthor(author);
            for (int i = 0; i < authorBooks.length-1; ++i) {
                authorBooks[i].setNextBookId(authorBooks[i+1].getId());
            }
            this.logger.okInfoAutor(author, authorBooks);
        } else {
            this.logger.errorInfoAutor(authorId);
        }
    }

    // Book Info Operations

    private void infoBookOperation(StringTokenizer args) throws IOException {
        long bookId = Long.parseLong(args.nextToken());
        infoBookOperation(bookId);
    }

    private void infoBookOperation(long bookId) throws IOException {
        if (booksDB.isValidId(bookId)) {
            Book book = booksDB.readBook(bookId);
            Author author = authorsDB.readAuthor(book.getAuthorId());
            this.logger.okInfoBook(book, author);
        } else {
            this.logger.errorInfoBook(bookId);
        }
    }

}
