public class BoardingStack {
    private static class Node {
        BoardingRecord record;
        Node next;

        Node(BoardingRecord record, Node next) {
            this.record = record;
            this.next = next;
        }
    }
    private Node top; // head of the linked list
    private int count; // Stores the number of records in the stack.

    public void push(BoardingRecord record) {
        top = new Node(record, top);
        count++;
    }

    public BoardingRecord pop() {
        if (top == null) {
            return null; // Returns null if the stack is empty.
        }
        BoardingRecord result = top.record;
        top = top.next; // Moves the top to the next record
        count--;
        return result;
    }

    public BoardingRecord peek() {
        if (top == null) {
            return null;
        }
        return top.record;
    }
    public int size() {
        return count;     // Returns how many records are in the stack
    }

    public void printStack() {
        if (top == null) {
            System.out.println("(Stack is empty)");
            return;
        }
        // Prints all records from top to bottom.
        Node current = top;
        while (current != null) {
            System.out.println(current.record);
            current = current.next;
        }
    }
}
