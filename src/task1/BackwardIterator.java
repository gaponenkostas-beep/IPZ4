package task1;

import java.util.Stack;

public class BackwardIterator<T> {
    private Stack<Node<T>> stack;

    public BackwardIterator(Node<T> head) {
        stack = new Stack<>();
        Node<T> current = head;
        while (current != null) {
            stack.push(current);
            current = current.next;
        }
    }

    public boolean hasPrevious() {
        return !stack.isEmpty();
    }

    public T previous() {
        if (!hasPrevious()) {
            throw new IllegalStateException("Немає попереднього елемента");
        }
        return stack.pop().data;
    }
}