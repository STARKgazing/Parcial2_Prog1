public class WaitingQueue {
    private LinkedList<WaitingUser> queue;

    public WaitingQueue() {
        queue = new LinkedList<>();
    }

    // Agregar usuario a la espera
    public void enqueue(WaitingUser user) {
        queue.add(user);
    }

    // Ver el primer usuario sin eliminarlo
    public WaitingUser peek() {
        if (queue.isEmpty()) return null;
        return queue.get(0);
    }

    // Quitar usuario de la espera y prestarle el libro
    public WaitingUser dequeue() {
        if (queue.isEmpty()) return null;
        WaitingUser user = queue.get(0);
        queue.remove(user);
        return user;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }
}
