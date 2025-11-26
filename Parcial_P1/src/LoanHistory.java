public class LoanHistory {
    private LinkedList<LoanOperation> stack;

    public LoanHistory() {
        stack = new LinkedList<>();
    }

    // Registrar un préstamo o devolución
    public void record(LoanOperation operation) {
        stack.add(operation); // push
    }

    // Ver el último préstamo sin eliminarlo
    public LoanOperation peek() {
        if (stack.size() == 0) return null;
        return stack.get(stack.size() - 1);
    }

    // Deshacer el último préstamo
    public LoanOperation undo() {
        if (stack.size() == 0) return null;
        LoanOperation last = stack.get(stack.size() - 1);
        stack.remove(last);
        if (last.isLent()) {
            // Si era un préstamo, devolvemos el libro
            last.getBook().returnBook();
        } else {
            // Si era una devolución, prestamos el libro de nuevo
            last.getBook().lend();
        }
        return last;
    }

    // Consultar cuántos registros hay
    public int size() {
        return stack.size();
    }

    // Ver si la pila está vacía
    public boolean isEmpty() {
        return stack.isEmpty();
    }
}
