
public class DoublyLinkedList<T> {
    private NodeDoubly<T> head;
    private NodeDoubly<T> tail;
    private int size;

    public DoublyLinkedList() {
        head = tail = null;
        size = 0;
    }

    public void addLast(T value) {
        NodeDoubly<T> node = new NodeDoubly<>(value);
        if (isEmpty()) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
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

    public NodeDoubly<T> getHead() { return head; }
}
