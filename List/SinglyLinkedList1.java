public class SinglyLinkedList1 {
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public SinglyLinkedList1() {
        this.head = null;
        this.tail = null;
        this.size = 0;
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

    // internal helper method to retrieve a node index-wise
    private Node getNode(int index) {
        checkIndex(index);
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    // insert at begining
    public void addFirst(int value) {
        Node newNode = new Node(value);
        newNode.next = head; // pont head to the new node
        head = newNode; // update the reference

        // If the list was initially empty, both head and tail must point to the new
        // node
        if (tail == null) {
            tail = newNode;
        }
        size++;
    }

    // insert at the end
    public void addLast(int value) {
        Node newNode = new Node(value);
        if (head == null) { // when the linkedlist is empty
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode; // update the reference
        }
        size++;
    }

    // default insertion
    public void add(int value) {
        addLast(value);
    }

    // insert at a specific index
    public void add(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid Index");
        }
        if (index == 0) {
            addFirst(value);
        }
        Node newNode = new Node(value);
        Node prevNode = getNode(index - 1);
        newNode.next = prevNode.next;
        prevNode.next = newNode;
        size++;
    }

    // retrieve an element
    public int get(int index) {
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

    // update an existing element
    public int set(int index, int value) {
        checkIndex(index);
        int oldValue = getNode(index).data;
        getNode(index).data = value;
        return oldValue;
    }

    // remove first
    public int removeFirst() {
        checkEmpty();
        int oldValue = head.data;
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        }
        return oldValue;
    }

    /*
     * When to Prefer the Node removed Version
     * 1. If you ever change removeFirst() to return the removed Node instead of
     * int,
     * clearing removed.next = null; prevents callers from walking into the active
     * list through the returned node.
     * 
     * 2. If Node holds large objects or you are writing a doubly linked list where
     * clearing pointers makes detachment explicit.
     * 
     * 
     * public int removeFirst() {
     * checkEmpty();
     * Node removed = head;
     * head = head.next;
     * size--;
     * if (head == null) {
     * tail = null;
     * }
     * removed.next = null;
     * return removed.data;
     * }
     */

    // remove the last element
    public int removeLast() {
        checkEmpty();
        if (size == 1) {
            return removeFirst();
        }
        int removedValue = tail.data;
        Node previous = getNode(size - 2);
        previous.next = null;
        tail = previous;
        size--;
        return removedValue;
    }

    // remove element at a specific index
    public int remove(int index) {
        checkIndex(index);
        if (index == 0) {
            removeFirst();
        }
        if (index == size - 1) {
            removeLast();
        }
        Node previous = getNode(index - 1);
        Node removed = previous.next;
        previous.next = removed.next;
        removed.next = null;
        size--;
        return removed.data;
    }

    // remove first occurrence of a value
    public boolean removeValue(int value) {
        Node current = head;
        Node previous = null;
        while (current != null) {
            if (current.data == value) {
                if (previous == null) {
                    removeFirst();
                    return true;
                }
                previous.next = current.next;
                if (current == tail) {
                    tail = previous;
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

    public boolean contains(int value) {
        return indexOf(value) != -1;
    }

    // reverse the LinkedList
    public void reverse() {
        Node previous = null;
        Node current = head;
        tail = head;
        while (current != null) {
            Node nextNode = current.next;
            current.next = previous;
            previous = current;
            current = nextNode;
        }
        head = previous;
    }

    // retrieve the middle element - returns the 2nd middle for even-sized lists
    public int middle() {
        checkEmpty();
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

    /*
     * This method finds and returns the middle element of the singly linked list in
     * O(n) time and O(1) space using the slow-and-fast pointer technique (also
     * called the tortoise-and-hare algorithm).
     * 
     * slow moves 1 node per step while fast moves 2 nodes per step. By the time
     * fast reaches the end of the list, slow has traveled half as far—landing right
     * at the middle.
     * 
     * 
     * Tracing Odd vs. Even Lengths
     * Odd length (10 -> 20 -> 30 -> 40 -> 50 -> null, 5 nodes):
     * 
     * Start: slow = 10, fast = 10
     * 
     * Step 1: slow = 20, fast = 30
     * 
     * Step 2: slow = 30, fast = 50
     * 
     * Loop stops because fast.next is null. Returns 30 (the exact middle).
     * 
     * Even length (10 -> 20 -> 30 -> 40 -> null, 4 nodes):
     * 
     * Start: slow = 10, fast = 10
     * 
     * Step 1: slow = 20, fast = 30
     * 
     * Step 2: slow = 30, fast = null (fast.next.next moves past the tail to null)
     * 
     * Loop stops because fast is null. Returns 30—the second of the two middle
     * elements (20 and 30).
     * 
     * Two Subtle Details Worth Noting
     * 
     * 1. Order of loop conditions matters: Always keep fast != null before
     * fast.next
     * != null. Because && short-circuits in Java, if fast is null, fast.next is
     * never evaluated.
     * 
     * 2. First middle vs. second middle: Because slow advances before checking
     * whether
     * fast has already hit the end on an even-length list, it lands on the second
     * middle (30 out of 4). To get the first middle (20) on even lists instead, the
     * loop condition would check fast.next != null && fast.next.next != null.
     */

    // detect an accidential cycle
    public boolean hasCycle() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) { // Compares node references
                return true;
            }
        }
        return false;
    }
    /*
     * This method checks whether a singly linked list contains a cycle (a node
     * whose next pointer loops back to an earlier node instead of eventually
     * reaching null) in O(n) time and O(1) extra space.
     * 
     * It uses Floyd's Cycle-Finding Algorithm (also known as the tortoise-and-hare
     * algorithm).slow moves 1 step at a time while fast moves 2 steps at a time. If
     * there is no cycle, fast hits the end (null).
     * If there is a cycle, both pointers enter the loop and fast eventually catches
     * up to slow (slow == fast).
     * 
     * if (slow == fast) { return true; } — Compares node references (whether slow
     * and fast point to the exact same Node object in memory), not data values.
     * 
     * Matching references prove a cycle exists.return false; — Reached only if fast
     * or fast.next becomes null, proving the list terminates cleanly.
     * 
     * Why fast Is Guaranteed to Meet slow
     * Inside a CycleOnce both pointers are inside a cycle of length L, fast moves 2
     * steps per turn while slow moves 1 step per turn—meaning fast closes the gap
     * on slow by 1 node per step.
     * Because the distance between them shrinks by 1 each step and wraps around the
     * loop, fast cannot skip past slow forever; they must land on the same node.
     * 
     * Why This Is Useful for a Singly Linked List
     * Even when a list tracks size, a corrupted or accidentally wired next pointer
     * can create a loop.
     * Calling hasCycle() prevents infinite loops during traversal, printing, or
     * searching—and since it uses slow == fast on references rather than a HashSet
     * of visited nodes, it uses no extra memory.
     */

    // remove all elements
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    // traverse and display the list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        SinglyLinkedList1 list = new SinglyLinkedList1();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addFirst(5);

        list.display();

        list.add(2, 99);
        list.display();

        list.removeFirst();
        list.removeLast();
        list.display();

        System.out.println("Middle: " + list.middle());

        list.reverse();
        list.display();

        System.out.println("Head: " + list.getFirst());
        System.out.println("Tail: " + list.getLast());
        System.out.println("Cycle: " + list.hasCycle());
    }

}
