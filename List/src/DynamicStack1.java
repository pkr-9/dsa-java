public class DynamicStack1 {
    private int[] data;
    private int top;

    public DynamicStack1() {
        data = new int[4];
        top = -1;
    }

    public DynamicStack1(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Invalid capacity");
        }
        data = new int[capacity];
        top = -1;
    }

    // number of stored elements
    public int size() {
        return top + 1;
    }

    public int capacity() {
        return data.length;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    // is the current backing array full
    public boolean isFull() {
        return top + 1 == data.length;
    }

    private void checkEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack underflow");
        }
    }

    // manually increase array capacity
    private void grow() {
        int newCapacity;
        if (data.length == 0) {
            newCapacity = 1;
        } else {
            newCapacity = data.length * 2;
        }

        int[] newData = new int[newCapacity];
        for (int i = 0; i <= top; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    // insert at top
    public void push(int value) {
        if (isFull()) {
            grow();
        }
        top++;
        data[top] = value;
    }

    // remove and return the top element
    public int pop() {
        checkEmpty();
        int removedValue = data[top];
        data[top] = 0;
        top--;
        return removedValue;
    }

    // return top element without removing it
    public int peek() {
        checkEmpty();
        return data[top];
    }

    // return bottom element
    public int bottom() {
        checkEmpty();
        return data[0];
    }

    // search from the top - return a 1-based distance from the top
    public int search(int value) {
        for (int i = top; i >= 0; i--) {
            if (data[i] == value) {
                return top - i + 1;
            }
        }
        return -1;
    }

    public boolean contains(int value) {
        return search(value) != -1;
    }

    // manually reduce unused capacity
    public void trimToSize() {
        int currentSize = top + 1;
        if (currentSize == data.length) {
            return;
        }
        int[] newData = new int[currentSize];
        for (int i = 0; i < currentSize; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    // remove all stored elements logically
    public void clear() {
        top = -1;
    }

    // display from top to bottom
    public void display() {
        if (isEmpty()) {
            System.out.println("Empty stack");
            return;
        }
        System.out.println("TOP");
        for (int i = top; i >= 0; i--) {
            System.out.println("| " + data[i] + " |");
        }
        System.out.println("BOTTOM");
    }

    public static void main(String[] args) {

        DynamicStack1 stack = new DynamicStack1(2);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Size: " + stack.size());
        System.out.println("Capacity: " + stack.capacity());

        stack.display();

        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Peek: " + stack.peek());

        System.out.println("Search 20: " + stack.search(20));

        stack.trimToSize();

        System.out.println("Capacity: " + stack.capacity());

        stack.clear();

        System.out.println("Empty: " + stack.isEmpty());
    }
}