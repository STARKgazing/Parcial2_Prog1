public class Book {
    private String title;
    private String isbn;
    private Author author;
    private int publicationYear;
    private boolean available;
    private int timesLoaned;

    private WaitingQueue waitingQueue; // Cola de usuarios en espera

    public Book(String title, String isbn, Author author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.timesLoaned = 0;
        this.waitingQueue = new WaitingQueue();
    }

    // Getters y setters
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public Author getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }
    public boolean isAvailable() { return available; }
    public int getTimesLoaned() { return timesLoaned; }
    public WaitingQueue getWaitingQueue() { return waitingQueue; }

    public void setTitle(String title) { this.title = title; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setAuthor(Author author) { this.author = author; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setTimesLoaned(int timesLoaned) { this.timesLoaned = timesLoaned; }

    // Prestar libro si está disponible
    public boolean lend() {
        if (available) {
            available = false;
            timesLoaned++;
            return true;
        }
        return false;
    }

    // Devolver libro
    public void returnBook() {
        available = true;
    }

    // Prestar libro al siguiente usuario en espera
    public WaitingUser lendToNextUser() {
        if (available && !waitingQueue.isEmpty()) {
            WaitingUser nextUser = waitingQueue.dequeue();
            lend();
            return nextUser;
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("%s (ISBN: %s) — %s — %d — %s", 
                title, isbn, author.getName(), publicationYear, available ? "Disponible" : "Prestado");
    }
}
