public class Library {
    private String name;
    private LinkedList<Book> books;
    private LinkedList<Author> authors;

    public Library(String name) {
        this.name = name;
        this.books = new LinkedList<>();
        this.authors = new LinkedList<>();
    }

    public boolean addBook(Book book) {
        if (book == null) return false;

        books.add(book);
        addAuthor(book.getAuthor());
        return true;
    }

    public boolean removeBook(Book book) {
        if (book == null) return false;
        return books.remove(book);
    }

    public void addAuthor(Author author) {
        if (author != null && !authors.contains(author)) {
            authors.add(author);
        }
    }

    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && b.getIsbn().equals(isbn))
                return b;
        }
        return null;
    }

    public LinkedList<Book> findBooksByTitle(String title) {
        LinkedList<Book> found = new LinkedList<>();

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                found.add(b);
            }
        }
        return found;
    }

    public LinkedList<Book> findBooksByAuthor(String authorName) {
        LinkedList<Book> found = new LinkedList<>();

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && b.getAuthor().getName().toLowerCase().contains(authorName.toLowerCase())) {
                found.add(b);
            }
        }
        return found;
    }

    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> available = new LinkedList<>();

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && b.isAvailable()) {
                available.add(b);
            }
        }
        return available;
    }

    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loaned = new LinkedList<>();

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && !b.isAvailable()) {
                loaned.add(b);
            }
        }
        return loaned;
    }

    public String getStatistics() {
        int total = books.size();
        int available = getAvailableBooks().size();
        int loaned = total - available;

        return String.format(
                "Estadísticas de la Biblioteca:\n" +
                "- Total de Libros: %d\n" +
                "- Libros Disponibles: %d\n" +
                "- Libros Prestados: %d\n" +
                "- Autores Registrados: %d\n",
                total, available, loaned, authors.size()
        );
    }

    @Override
    public String toString() {
        return String.format(
                "Biblioteca: %s — Total libros: %d — Autores registrados: %d",
                name, books.size(), authors.size()
        );
    }
}
