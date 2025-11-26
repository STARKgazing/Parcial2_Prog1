public class LinkedList<T> {
    private Node<T> head;
    private int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Agregar elemento al final de la lista
    public void add(T data) {
        Node<T> node = new Node<>(data);
        if (head == null) {
            head = node;
        } else {
            Node<T> current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(node);
        }
        size++;
    }

    // Obtener elemento por índice
    public T get(int index) {
        if (index < 0 || index >= size) return null;
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getData();
    }

    // Eliminar elemento por valor
    public boolean remove(T data) {
        if (head == null) return false;

        if (head.getData().equals(data)) {
            head = head.getNext();
            size--;
            return true;
        }

        Node<T> prev = head;
        Node<T> current = head.getNext();

        while (current != null) {
            if (current.getData().equals(data)) {
                prev.setNext(current.getNext());
                size--;
                return true;
            }
            prev = current;
            current = current.getNext();
        }
        return false;
    }

    // Eliminar todos los elementos
    public void clear() {
        head = null;
        size = 0;
    }

    // Verifica existencia de un elemento
    public boolean contains(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.getData().equals(data)) return true;
            current = current.getNext();
        }
        return false;
    }

    // Verifica si la lista está vacía
    public boolean isEmpty() {
        return size == 0;
    }

    // Número de elementos en la lista
    public int size() {
        return size;
    }
}
