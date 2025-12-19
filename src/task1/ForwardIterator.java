package task1;


public class ForwardIterator<T> {
    private Node<T> current;

    public ForwardIterator(Node<T> head) {
        this.current = head;
    }

    public boolean hasNext() {
        return current != null;
    }

    public T next() {
        if (!hasNext()) {
            throw new IllegalStateException("Немає наступного елемента");
        }
        T data = current.data;
        current = current.next;
        return data;
    }
}