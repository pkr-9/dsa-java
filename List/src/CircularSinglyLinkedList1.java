public class CircularSinglyLinkedList1 {
    private static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node tail;
    private int size;

    public CircularSinglyLinkedList1() {
        tail = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void checkEmpty() {

        if (size == 0) {
            throw new IllegalStateException("List is empty");
        }
    }

    private void checkIndex(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
    }

    // Retrieve a node using its index
    private Node getNode(int index) {
        checkIndex(index);

        Node current = tail.next;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current;
    }

    // Insert at beginning
    public void addFirst(int value) {

        Node newNode = new Node(value);

        if (tail == null) {

            newNode.next = newNode;
            tail = newNode;

        } else {

            newNode.next = tail.next;
            tail.next = newNode;
        }

        size++;
    }

    // Insert at end
    public void addLast(int value) {

        Node newNode = new Node(value);

        if (tail == null) {

            newNode.next = newNode;
            tail = newNode;

        } else {

            newNode.next = tail.next;
            tail.next = newNode;

            tail = newNode;
        }

        size++;
    }

    public void add(int value) {
        addLast(value);
    }

    // Insert at an arbitrary index
    public void add(int index, int value) {

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (index == 0) {
            addFirst(value);
            return;
        }

        if (index == size) {
            addLast(value);
            return;
        }

        Node previous = getNode(index - 1);

        Node newNode = new Node(value);

        newNode.next = previous.next;
        previous.next = newNode;

        size++;
    }

    public int get(int index) {
        return getNode(index).data;
    }

    public int getFirst() {
        checkEmpty();
        return tail.next.data;
    }

    public int getLast() {
        checkEmpty();
        return tail.data;
    }

    public int set(int index, int value) {

        Node current = getNode(index);

        int oldValue = current.data;
        current.data = value;

        return oldValue;
    }

    // Remove first element
    public int removeFirst() {
        checkEmpty();

        Node removed = tail.next;

        if (size == 1) {
            tail = null;
        } else {
            tail.next = removed.next;
        }

        removed.next = null;
        size--;

        return removed.data;
    }

    // Remove last element
    public int removeLast() {
        checkEmpty();

        if (size == 1) {
            return removeFirst();
        }

        Node previous = getNode(size - 2);
        Node removed = tail;

        previous.next = tail.next;

        tail = previous;

        removed.next = null;
        size--;

        return removed.data;
    }

    // Remove an element by index
    public int remove(int index) {
        checkIndex(index);

        if (index == 0) {
            return removeFirst();
        }

        if (index == size - 1) {
            return removeLast();
        }

        Node previous = getNode(index - 1);
        Node removed = previous.next;

        previous.next = removed.next;

        removed.next = null;
        size--;

        return removed.data;
    }

    // Remove first occurrence of a value
    public boolean removeValue(int value) {

        if (tail == null) {
            return false;
        }

        Node previous = tail;
        Node current = tail.next;

        for (int i = 0; i < size; i++) {

            if (current.data == value) {

                if (size == 1) {

                    tail = null;

                } else {

                    previous.next = current.next;

                    if (current == tail) {
                        tail = previous;
                    }
                }

                current.next = null;
                size--;

                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    public int indexOf(int value) {

        if (tail == null) {
            return -1;
        }

        Node current = tail.next;

        for (int i = 0; i < size; i++) {

            if (current.data == value) {
                return i;
            }

            current = current.next;
        }

        return -1;
    }

    public boolean contains(int value) {
        return indexOf(value) != -1;
    }

    // Reverse the circular list
    public void reverse() {

        if (size <= 1) {
            return;
        }

        Node originalHead = tail.next;

        Node previous = tail;
        Node current = originalHead;

        for (int i = 0; i < size; i++) {

            Node nextNode = current.next;

            current.next = previous;

            previous = current;
            current = nextNode;
        }

        tail = originalHead;
    }

    // Rotate the list one position to the left
    public void rotate() {

        if (tail != null) {
            tail = tail.next;
        }
    }

    // Rotate left by k positions
    // Negative values rotate to the right
    public void rotate(int k) {

        if (size == 0) {
            return;
        }

        k = k % size;

        if (k < 0) {
            k += size;
        }

        for (int i = 0; i < k; i++) {
            tail = tail.next;
        }
    }

    public void clear() {
        tail = null;
        size = 0;
    }

    // Display one complete cycle
    public void display() {

        if (tail == null) {
            System.out.println("Empty list");
            return;
        }

        Node head = tail.next;
        Node current = head;

        do {

            System.out.print(current.data + " -> ");
            current = current.next;

        } while (current != head);

        System.out.println("(head)");
    }

    public static void main(String[] args) {

        CircularSinglyLinkedList1 list = new CircularSinglyLinkedList1();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        list.display();

        list.rotate();
        list.display();

        list.rotate(2);
        list.display();

        list.addFirst(99);
        list.display();

        list.removeLast();
        list.display();

        list.reverse();
        list.display();
    }
}
