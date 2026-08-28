import java.util.NoSuchElementException;

public final class Sprint02ManualLinkedList<T> {

    private static final class Node<T> {
        private T value;
        private Node<T> next;
        private Node<T> previous;

        private Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        node.next = head;

        if (head != null) {
            head.previous = node;
        } else {
            tail = node;
        }

        head = node;
        size++;
    }

    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        node.previous = tail;

        if (tail != null) {
            tail.next = node;
        } else {
            head = node;
        }

        tail = node;
        size++;
    }

    public T removeFirst() {
        if (head == null) {
            return null;
        }

        T value = head.value;
        head = head.next;

        if (head != null) {
            head.previous = null;
        } else {
            tail = null;
        }

        size--;
        return value;
    }

    public T getFirst() {
        return head == null ? null : head.value;
    }

    public T get(int index) {
        checkIndex(index);
        Node<T> node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node.value;
    }

    public boolean removeValue(T value) {
        Node<T> node = head;
        while (node != null) {
            boolean same = value == null ? node.value == null : value.equals(node.value);
            if (same) {
                unlink(node);
                return true;
            }
            node = node.next;
        }
        return false;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    private void unlink(Node<T> node) {
        if (node.previous != null) {
            node.previous.next = node.next;
        } else {
            head = node.next;
        }

        if (node.next != null) {
            node.next.previous = node.previous;
        } else {
            tail = node.previous;
        }

        size--;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
    }
}