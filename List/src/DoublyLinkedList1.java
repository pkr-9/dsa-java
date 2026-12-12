public class DoublyLinkedList1 {
    private static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public DoublyLinkedList1() {
        head = null;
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
            throw new IndexOutOfBoundsException("Invalid Index");
        }
    }

    // traverse from the nearest end
    private Node getNode(int index) {
        checkIndex(index);
        Node current;
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
    }

    public void addFirst(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    public void addLast(int value) {
        Node newNode = new Node(value);
        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void add(int value) {
        addLast(value);
    }

    public void add(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid Index");
        }
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == size) {
            addLast(value);
            return;
        }
        Node newNode = new Node(value);
        Node current = getNode(index);
        Node previous = current.prev;

        newNode.prev = previous;
        previous.next = newNode;
        newNode.next = current;
        current.prev = newNode;

        size++;
    }

    public int get(int index) {
        checkIndex(index);
        return getNode(index).data;
    }

    public int getFirst() {
        checkEmpty();
        return head.data;
    }

    public int getLast() {
        checkEmpty();
        return tail.data;
    }

    public int setValue(int index, int value) {
        checkIndex(index);
        Node current = getNode(index);
        int oldValue = current.data;
        current.data = value;
        return oldValue;
    }

    // internal helper to unlink any existing node
    private int unLink(Node node) {
        Node previousNode = node.prev;
        Node nextNode = node.next;

        // fix the left connection
        if (previousNode == null) {
            head = nextNode;
        } else {
            previousNode.next = nextNode;
        }

        // fix the right connection
        if (nextNode == null) {
            tail = previousNode;
        } else {
            nextNode.prev = previousNode;
        }
        int removedData = node.data;
        node.prev = null;
        node.next = null;
        size--;
        return removedData;
    }

    public int removeFirst() {
        checkEmpty();
        return unLink(head);
    }

    public int removeLast() {
        checkEmpty();
        return unLink(tail);
    }

    public int remove(int index) {
        checkIndex(index);
        return unLink(getNode(index));
    }

    public boolean removeValue(int value) {
        Node current = head;
        while (current != null) {
            if (current.data == value) {
                unLink(current);
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int indexOf(int value) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.data == value) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    // search backwards
    public int lastIndexOf(int value) {
        Node current = tail;
        int index = size - 1;
        while (current != null) {
            if (current.data == value) {
                return index;
            }
            current = current.prev;
            index--;
        }
        return -1;
    }

    public boolean contains(int value) {
        return indexOf(value) != -1;
    }

    // reverse the list by swapping links
    public void reverse() {
        Node current = head;
        while (current != null) {
            Node OriginalNext = current.next;
            current.next = current.prev;
            current.prev = OriginalNext;
            current = OriginalNext;
        }
        Node temp = head;
        head = tail;
        tail = temp;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    // forward traversal
    public void displayForward() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // forward traversal
    public void displayBackward() {
        Node current = tail;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        DoublyLinkedList1 list = new DoublyLinkedList1();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.addFirst(5);
        list.add(2, 99);

        list.displayForward();
        list.displayBackward();

        list.removeLast();
        list.removeFirst();

        list.displayForward();

        list.reverse();

        list.displayForward();
        list.displayBackward();
    }
}