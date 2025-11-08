
public class SinglyLinkedList<T> {
    private NodeSingly<T> head;
    private NodeSingly<T> tail;
    private int size;

    public SinglyLinkedList() {
        head = tail = null;
        size = 0;
    }

    public void addLast(T value) {
        NodeSingly<T> node = new NodeSingly<>(value);
        if (isEmpty()) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        NodeSingly<T> current = head;
        for (int i = 0; i < index; i++) current = current.next;
        return current.data;
    }
}
