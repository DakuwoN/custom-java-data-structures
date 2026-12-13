// Complete the implementation of your MyArrayList class in this file
import java.util.NoSuchElementException;

public class MyQueue implements IQueue {
    private Node front;
    private Node back;
    private int size;

    private class Node {
        Object data;
        Node next;

        Node(Object data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    public MyQueue() {
        this.front = null;
        this.back = null;
        this.size = 0;
    }

	@Override
	public void enqueue(Object item) {
        Node newNode = new Node(item, null);
        if (isEmpty()) {
            this.front = newNode;
            this.back = newNode;
        } else {
            this.back.next = newNode;
            this.back = newNode;
        }
        this.size++;

	}

	@Override
	public Object dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        Object removedData = this.front.data;
        this.front = this.front.next;
        this.size--;

        if(isEmpty()) {
            this.back = null;
        }
        return removedData;

	}

	@Override
	public Object peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return this.front.data;
	}

	@Override
	public int indexOf(Object item) {
        Node current = this.front;
        int index = 0;

        while (current != null) {
            if (item == null) {
                if (current.data == null) {
                    return index;
                }
            } else if (item.equals(current.data)) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;

	}

	@Override
	public int size() {
        return this.size;

	}

	@Override
	public boolean isEmpty() {
        return this.size == 0;

	}


}
