public class LoanOperation {
    private Book book;
    private boolean lent; // true = préstamo, false = devolución

    public LoanOperation(Book book, boolean lent) {
        this.book = book;
        this.lent = lent;
    }

    public Book getBook() {
        return book;
    }

    public boolean isLent() {
        return lent;
    }

    @Override
    public String toString() {
        return String.format("Libro: %s — Acción: %s", book.getTitle(), lent ? "Préstamo" : "Devolución");
    }
}
