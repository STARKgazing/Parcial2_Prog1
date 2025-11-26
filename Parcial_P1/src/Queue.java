public class Queue<T> {
    private LinkedList<T> list;

    public Queue() {
        list = new LinkedList<>();
    }

    public void enqueue(T data) {
        list.add(data); // Añade al final
    }

    public T dequeue() {
        if (list.size() == 0) return null;
        T data = list.get(0);
        list.remove(data);
        return data;
    }

    public T peek() {
        if (list.size() == 0) return null;
        return list.get(0);
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }
}
