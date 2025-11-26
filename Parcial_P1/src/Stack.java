public class Stack<T> {
    private LinkedList<T> list;

    public Stack() {
        list = new LinkedList<>();
    }

    public void push(T data) {
        list.add(data); // Añade al final
    }

    public T pop() {
        if (list.size() == 0) return null;
        T data = list.get(list.size() - 1);
        list.remove(data);
        return data;
    }

    public T peek() {
        if (list.size() == 0) return null;
        return list.get(list.size() - 1);
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }
}
