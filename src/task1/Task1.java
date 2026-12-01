
class OMasyvas<T> {

    private T[] array;

    // Constructor
    @SuppressWarnings("unchecked")
    public OMasyvas(int size) {
        array = (T[]) new Object[size];
    }

    // Set method
    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Index is out of bounds");
        }

        array[index] = value;
    }

    // Get method
    public T get(int index) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Index is out of bounds");
        }

        return array[index];
    }

    // toString method
    @Override
    public String toString() {
        String result = "[";

        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                result += ", ";
            }

            result += i + "=>\"" + array[i] + "\"";
        }

        result += "]";
        return result;
    }
}

public class Task1 {
    public static void main(String[] args) throws Exception {

        // Create OMasyvas object
        OMasyvas<String> myArray = new OMasyvas<>(3);

        // Set values
        myArray.set(0, "value1");
        myArray.set(1, "value2");
        myArray.set(2, "value3");

        // Print array
        System.out.println(myArray);

        // Get values
        System.out.println("Element at index 0: " + myArray.get(0));
        System.out.println("Element at index 1: " + myArray.get(1));
        System.out.println("Element at index 2: " + myArray.get(2));
    }
}
