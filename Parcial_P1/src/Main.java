public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE BIBLIOTECA ===\n");

        Library library = new Library("Biblioteca Central");

        // Crear autores
        Author cervantes = new Author("Miguel de Cervantes", "Española", 1547);
        Author garciaMarquez = new Author("Gabriel García Márquez", "Colombiana", 1927);
        Author orwell = new Author("George Orwell", "Británica", 1903);

        // Crear libros
        Book book1 = new Book("El Quijote", "978-84-376-0494-7", cervantes, 1605);
        Book book2 = new Book("Cien años de soledad", "978-84-376-0495-4", garciaMarquez, 1967);
        Book book3 = new Book("1984", "978-84-376-0496-1", orwell, 1949);
        Book book4 = new Book("El amor en los tiempos del cólera", "978-84-376-0497-8", garciaMarquez, 1985);

        // Agregar libros a la biblioteca
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);

        System.out.println("Libros agregados:");
        System.out.println(library.getStatistics());

        // Búsqueda por ISBN
        System.out.println("\nBúsqueda por ISBN 978-84-376-0494-7:");
        Book foundByIsbn = library.findBookByIsbn("978-84-376-0494-7");
        System.out.println(foundByIsbn != null ? foundByIsbn : "No encontrado");

        // Búsqueda por título parcial
        System.out.println("\nBúsqueda por título 'amor':");
        LinkedList<Book> searchTitle = library.findBooksByTitle("amor");
        for (int i = 0; i < searchTitle.size(); i++) {
            System.out.println("  - " + searchTitle.get(i));
        }

        // Búsqueda por autor
        System.out.println("\nBúsqueda por autor 'García Márquez':");
        LinkedList<Book> searchAuthor = library.findBooksByAuthor("García Márquez");
        for (int i = 0; i < searchAuthor.size(); i++) {
            System.out.println("  - " + searchAuthor.get(i));
        }

        // Crear historial de préstamos
        LoanHistory history = new LoanHistory();

        // Simular préstamos
        System.out.println("\nPrestando libros:");
        if (book1.lend()) history.record(new LoanOperation(book1, true));
        if (book2.lend()) history.record(new LoanOperation(book2, true));
        System.out.println(library.getStatistics());

        // Usuarios en espera del libro2
        WaitingUser user1 = new WaitingUser("Alice");
        WaitingUser user2 = new WaitingUser("Bob");
        book2.getWaitingQueue().enqueue(user1);
        book2.getWaitingQueue().enqueue(user2);

        System.out.println("\nUsuarios en espera de 'Cien años de soledad':");
        WaitingQueue wq = book2.getWaitingQueue();
        for (int i = 0; i < wq.size(); i++) {
            System.out.println("  - " + wq.peek());
            wq.enqueue(wq.dequeue()); // rotar temporalmente para mostrar todos
        }

        // Deshacer último préstamo
        System.out.println("\nDeshaciendo último préstamo:");
        LoanOperation undone = history.undo();
        System.out.println("Se deshizo: " + undone);

        // Devolver libro2 y prestarlo al siguiente usuario
        book2.returnBook();
        WaitingUser next = book2.lendToNextUser();
        if (next != null) {
            System.out.println("\nEl libro 'Cien años de soledad' se prestó a: " + next);
        }

        // Eliminar un libro
        System.out.println("\nEliminando libro '1984'");
        library.removeBook(book3);

        // Mostrar libros disponibles y prestados
        System.out.println("\nLibros disponibles:");
        LinkedList<Book> available = library.getAvailableBooks();
        for (int i = 0; i < available.size(); i++) System.out.println("  - " + available.get(i));

        System.out.println("\nLibros prestados:");
        LinkedList<Book> loaned = library.getLoanedBooks();
        for (int i = 0; i < loaned.size(); i++) System.out.println("  - " + loaned.get(i));

        // Estadísticas finales
        System.out.println("\nEstadísticas finales:");
        System.out.println(library.getStatistics());

        System.out.println("\nDemostración completada. Todas las funcionalidades han sido probadas.");
    }
}
