public class StudentBST {
    private class Node {
        Student data;
        Node left;
        Node right;

        Node(Student data){
            this.data = data;
        }
    }

    private Node root;

    public void insert(Student student) {
        root = insertRecord(root, student);
    }

    // Insert a student record 
    private Node insertRecord(Node current, Student student) {
        if (current == null) {
            return new Node(student);
        }

        if (student.getId() < current.data.getId()) {
            current.left = insertRecord(current.left, student);
        } else if (student.getId() > current.data.getId()) {
            current.right = insertRecord(current.right, student);
        } else {
            // Update record if student exists
            current.data = student;
        }
        return current;
    }

    // Search for student 
    public Student search(int id) {
        return searchRecord(root, id);
    }

    private Student searchRecord(Node current, int id) {
        if (current == null) {
            return null;
        }

        if (id == current.data.getId()) {
            return current.data;
        }
        return id < current.data.getId() ? searchRecord(current.left, id) : 
        searchRecord(current.right, id);
    }

    // Find student with highest grade
    public Student getHighestGrade() {
        return findHighestRecord(root);
    }

    private Student findHighestRecord(Node current) {
        if (current == null) {
            return null;
        }

        Student best = current.data;
        Student leftBest = findHighestRecord(current.left);
        Student rightBest = findHighestRecord(current.right);

        if(leftBest != null && leftBest.getGrade() > best.getGrade()) {
            best = leftBest;
        }
        if(rightBest != null && rightBest.getGrade() > best.getGrade()) {
            best = rightBest;
        }
        return best;
    }

    // Student with lowest grade 
    public Student getLowestGrade() {
        return findLowestRecord(root);
    }

    private Student findLowestRecord(Node current){
        if(current == null){
            return null;
        }

        Student lowest = current.data;
        Student leftLowest = findLowestRecord(current.left);
        Student rightLowest = findLowestRecord(current.right);

        if(leftLowest != null && leftLowest.getGrade() < lowest.getGrade()) {
            lowest = leftLowest;
        }
        if(rightLowest != null && rightLowest.getGrade() < lowest.getGrade()) {
            lowest = rightLowest;
        }
        return lowest;
    }







}