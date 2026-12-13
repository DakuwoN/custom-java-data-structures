import java.util.NoSuchElementException;

public class MyStack implements IStack {
    // tracks the top of the stack and count
    private Node topOfStack;
    private int size;

    // Constructor
    public MyStack(){
        this.topOfStack = null;
        this.size = 0;
    }

	@Override
	public void push(Object item) {
        Node newNode = new Node(item, this.topOfStack);
        this.topOfStack = newNode;
        this.size++;

	}

	@Override
	public Object pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        Object removedData = this.topOfStack.data;
        this.topOfStack = this.topOfStack.next;
        this.size--;
        return removedData;

	}

	@Override
	public Object peek() {
        if(isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return this.topOfStack.data;

	}

	@Override
	public int indexOf(Object item) {
        Node current = this.topOfStack;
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

    // represents an individual stack object
    private class Node {
        Object data;
        Node next;

        Node(Object data, Node next) {
            this.data = data;
            this.next = next;
        }
    




    }









}
