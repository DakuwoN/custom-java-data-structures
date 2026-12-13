# Custom Java Data Structures

Core data structures implemented from scratch in Java, plus a student record
database built on a binary search tree. Written for CSE 205 (Object Oriented
Programming and Data Structures) at Arizona State University, Fall 2026, and
collected here as a single project.

## What's inside

| File | What it is |
| --- | --- |
| `MyArrayList.java` | Array-backed list implementing the `MyList` interface, with dynamic resizing |
| `MyLinkedList.java` | Singly linked list implementing `MyList`, with a node-based iterator |
| `MyList.java` / `MyListIterator.java` | List and iterator interfaces shared by both list implementations |
| `MyStack.java` / `IStack.java` | Stack (LIFO) built on a linked structure |
| `MyQueue.java` / `IQueue.java` | Queue (FIFO) built on a linked structure |
| `MyBSTree.java` / `ITree.java` | Generic binary search tree: insert, search, size, in-order traversal |
| `MySorts.java` | Quicksort (Lomuto partition) and mergesort over a generic `IList<Integer>` |
| `IList.java` / `SortableArrayList.java` | Generic list interface and adapter used by the sorting algorithms |
| `Student.java` / `StudentBST.java` / `Main.java` | Student Record Database: menu-driven app that loads a roster file into a BST keyed by student ID |

## Student Record Database

`Main` loads student records (ID, name, grade) from a text file into a binary
search tree, then offers a menu to register a student, look up a record by ID,
update a grade, and find the highest/lowest grade in the database.

Sample data: `roster1.txt` (small) and `roster2.txt` (large).

## Running

Requires a JDK (developed on JDK 26). From the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

When prompted for a database filename, enter `roster1.txt`.

## Notes

- The quicksort and mergesort implementations were originally separate
  assignments, each in its own `MySorts` class; they are combined into one
  class here.
- `SortableArrayList` is the generic list adapter provided with the sorting
  assignments, renamed to avoid clashing with `MyArrayList`.
- Interfaces (`MyList`, `IStack`, `IQueue`, `ITree`, `IList`) were provided
  with the assignments; the implementations are my own.
