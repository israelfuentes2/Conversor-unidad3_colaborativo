
public class StackManual<T> {
    private NodeSingly<T> top;
    private int size;

    public StackManual() {
        top = null;
        size = 0;
    }

    public void push(T value) {
        NodeSingly<T> node = new NodeSingly<>(value);
        node.next = top;
        top = node;
        size++;
    }

    public T pop() {
        if (isEmpty()) throw new RuntimeException("La pila está vacía");
        T value = top.data;
        top = top.next;
        size--;
        return value;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
