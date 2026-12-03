package dsa.linkedlist;

public class LinkedList {
    private Node head;
    private Node tail;
    private int size;

    public int size() { return size; }

    public boolean isEmpty() { return size == 0; }

    public void add(int element) { addLast(element); }

    public void addFirst(int element) {
        Node node = new Node(element);
        node.next = head;
        head = node;
        if (tail == null) tail = node;
        size++;
    }

    public void addLast(int element) {
        Node node = new Node(element);
        if (tail == null) head = tail = node;
        else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public int get(int index) { return nodeAt(index).element; }

    public int getFirst() {
        ensureNotEmpty();
        return head.element;
    }

    public int getLast() {
        ensureNotEmpty();
        return tail.element;
    }

    public boolean contains(int element) {
        for (Node node = head; node != null; node = node.next) {
            if (node.element == element) return true;
        }
        return false;
    }

    public int remove(int index) {
        checkIndex(index);
        if (index == 0) return removeFirst();
        Node previous = nodeAt(index - 1);
        Node removed = previous.next;
        previous.next = removed.next;
        if (removed == tail) tail = previous;
        size--;
        return removed.element;
    }

    public int removeFirst() {
        ensureNotEmpty();
        int element = head.element;
        head = head.next;
        size--;
        if (head == null) tail = null;
        return element;
    }

    public int removeLast() {
        ensureNotEmpty();
        if (size == 1) return removeFirst();
        Node previous = nodeAt(size - 2);
        int element = tail.element;
        previous.next = null;
        tail = previous;
        size--;
        return element;
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    private Node nodeAt(int index) {
        checkIndex(index);
        Node current = head;
        for (int count = 0; count < index; count++) current = current.next;
        return current;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("The specified index is out of bounds for the list");
        }
    }

    private void ensureNotEmpty() {
        if (isEmpty()) throw new IllegalArgumentException("The list is empty");
    }

    private static class Node {
        private final int element;
        private Node next;

        private Node(int element) { this.element = element; }
    }
}
