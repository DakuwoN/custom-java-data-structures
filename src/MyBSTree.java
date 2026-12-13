public class MyBSTree<T extends Comparable <T>> implements ITree<T> {
    private Node root;
    private int size;

    public MyBSTree() {
        this.root = null;
        this.size = 0;
    }

    @Override
    public void insert(T item) {
        if (item == null) {
            return;
        }

        if(root == null) {
            root = new Node(item);
            size++;
        } else {
            root.insert(item);
        }
    }

    @Override
    public boolean containsItem(T item) {
        if (item == null) {
            return false;
        }
        return containsHelper(root, item);
    }

    private boolean containsHelper(Node current, T item){
        if (current == null) {
            return false;
        }

        int compareValue = item.compareTo(current.data);
        if (compareValue == 0) {
            return true;
        } else if (compareValue < 0) {
            return containsHelper(current.left, item);
        } else {
            return containsHelper(current.right, item);
        }
    }

    @Override
    public int getSize(){
        return this.size;
    }

    @Override
    public void printInOrder(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return inOrderHelper(root).trim();
    }

    private String inOrderHelper(Node current){
        if (current == null) {
            return "";
        }
        String result = "";
        result += inOrderHelper(current.left);
        result += current.data.toString() + " ";
        result += inOrderHelper(current.right);
        return result;
    }

    class Node {
        public T data;
        public Node left;
        public Node right;

        public Node(T data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

        public void insert(T item) {
            int compareValue = item.compareTo(this.data);

            if (compareValue < 0) {
                if (this.left == null) {
                    this.left = new Node(item);
                    size++;
                } else {
                    this.left.insert(item);
                }
            } else if (compareValue > 0) {
                if (this.right == null) {
                    this.right = new Node(item);
                    size++;
                } else {
                    this.right.insert(item);
                }
            }
        }
    }



	
}