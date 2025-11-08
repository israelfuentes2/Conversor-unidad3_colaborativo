
public class NodeDoubly<T> {
    public T data;
    public NodeDoubly<T> next;
    public NodeDoubly<T> prev;

    public NodeDoubly(T data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
