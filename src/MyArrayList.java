// Complete the implementation of your MyArrayList class in this file
import java.util.NoSuchElementException;

public class MyArrayList implements MyList {
    // Implement the required fields and methods here
    private int capacity = 8;
    private int size = 0;
    private Object[] storage = new Object[8];


    @Override
    public void addToEnd(Object item) {
        if (size == capacity) {
            makeCapacity(capacity * 2);
        }
        storage[size] = item;
        size++;

    }

    @Override
    public void insertAt(int index, Object item){
        if (index < 0 || index > size) {
            throw new NoSuchElementException();
        }
        if (size == capacity) {
            makeCapacity(capacity * 2);
        }

        for (int i = size; i > index; i--) {
            storage[i] = storage[i- 1];
        }
        storage[index] = item;
        size++;

    }

    @Override
    public void removeAt(int index){
        if (index < 0 || index >= size) {
            throw new NoSuchElementException();
        }

        for (int i = index; i < size -1; i++) {
            storage[i] = storage[i + 1];
        }
        storage[size - 1] = null;
        size--;

    }

    @Override
    public Object getAt(int index){
        if (index < 0 || index >= size) {
            throw new NoSuchElementException();
        }
        return storage[index];

    }

    @Override
    public int getSize(){
        return size;
    }

    public void makeCapacity(int minCapacity){
        if (minCapacity < size || minCapacity == capacity) {
            return;
        }
        int newCapacity = Math.max(8, minCapacity);
        Object[] newStorage = new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            newStorage[i] = storage[i];
        }
        storage = newStorage;
        capacity = newCapacity;

    }

    public void trimExcess(){
        makeCapacity(size);
    }
    
    
   
    // Do not alter the code below 
    @Override
    public MyListIterator getIterator() {
        return new MyArrayListIterator();
    }
    
    private class MyArrayListIterator implements MyListIterator {
        int currentIndex = -1;

        @Override
        public Object next() {
            ++currentIndex;
            return storage[currentIndex];
        }

        @Override
        public boolean hasNext() {
            return currentIndex < size - 1;
        }
    }   
}