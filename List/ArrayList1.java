// package dsa.List;

public class ArrayList1 {
    private int[] data;
    private int size;

    // Default Constructor
    public ArrayList1() {
        data = new int[4]; // Capacity
        size = 0; // size
    }

    // Parameterized Constructor
    public ArrayList1(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Invalid Capacity");
        }
        data = new int[capacity];
        size = 0;
    }

    // Return number of stored elements - current size or length
    public int size() {
        return size;
    }

    // Return current capacity
    public int capacity() {
        return data.length;
    }

    // check if the list is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // validate an existing element index -> check if this index exists or not
    public void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid Index");
        }
    }

    // increase capacity when the array is full
    public void ensureCapacity() {
        if (size < data.length) {
            return;
        }
        int newCapacity;
        if (data.length == 0) {
            newCapacity = 1;
        } else {
            newCapacity = data.length * 2;
        }
        int[] newData = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    // reduce capacity to the current size
    public void reduce() {
        if (size == data.length) {
            return;
        }
        int[] newData = new int[size];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    // append an element
    public void add(int value) {
        ensureCapacity();
        data[size] = value;
        size++;
    }

    // insert an element at a specific index
    public void add(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid Index");
        }
        ensureCapacity();

        // shift the elements towards the right
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = value;
        size++;
    }

    // retrieve an element
    public int get(int index) {
        checkIndex(index);
        return data[index];
    }

    // replace an element and return its old value
    public int set(int index, int value) {
        checkIndex(index);
        int oldValue = data[index];
        data[index] = value;
        return oldValue;
    }

    // remove an element by index
    public int remove(int index) {
        checkIndex(index);
        int oldValue = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        data[size] = 0;
        return oldValue;
    }

    // find the first occurance -> Linear Search
    public int indexOf(int value) {
        for (int i = 0; i < size; i++) {
            if (data[i] == value) {
                return i;
            }
        }
        return -1;
    }

    // remove the first occurance of a value
    public boolean removeValue(int value) {
        int index = indexOf(value);
        if (index == -1)
            return false;
        remove(index);
        return true;
    }

    // find the last occurance
    public int lasIndexOf(int value) {
        for (int i = size - 1; i >= 0; i--) {
            if (data[i] == value) {
                return i;
            }
        }
        return -1;
    }

    // check whether an element exists
    public boolean contains(int value) {
        return indexOf(value) != -1;
    }

    // reverse the list in-place
    public void reverse() {
        int left = 0;
        int right = size - 1;
        while (left < right) {
            int temp = data[left];
            data[left] = data[right];
            data[right] = temp;

            left++;
            right--;
        }
    }

    // return an independent array of stored elements
    public int[] toArray() {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = data[i];
        }
        return result;
    }

    // remove all elements
    public void clear() {
        size = 0;
    }

    // display the list
    public void display() {
        System.out.print("[ ");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

    public static void main(String[] args) {

        ArrayList1 list = new ArrayList1(4);

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        list.display();

        System.out.println("Size: " + list.size());
        System.out.println("Capacity: " + list.capacity());

        list.add(2, 99);
        list.display();

        list.remove(1);
        list.display();

        list.set(0, 100);
        list.display();

        System.out.println(list.contains(99));
        System.out.println(list.indexOf(40));

        list.reverse();
        list.display();

        list.reduce();

        System.out.println("Capacity: " + list.capacity());
    }

}
