public class BoardingStack {
    private static class Node {
        BoardingRecord record;
        Node next;
        // We add constructor inside Node.
        Node(BoardingRecord record) {
            this.record = record;
        }
    }

    private Node top; // head of the linked list
    private int count; // Stores the number of records in the stack.

    public void push(BoardingRecord record) {
        if (record == null){
            return;
        }
        Node n = new Node(record);
        n.next = top;
        top = n;
        count++; // if we add something ,count will be increase.
    }

    public BoardingRecord pop() {
        // Returns null if the stack is empty.
        if (top == null) { 
            return null;
        }

        BoardingRecord out = top.record;
        // Moves the top to the next record
        top = top.next;
        count--;   // if we delete the value from stack ,count will be decrease.
        return out;
    }

    public BoardingRecord peek() {
        // Returns top point
        if (top == null){
            return null;
        }
        return top.record;
    }

    public boolean isEmpty() { // we controll the stack if it is empty, top will be null
        return top == null;
    }

    public int size() {
        // Returns how many records are in the stack
        return count;
    }

    public void printStack() {
        //returns if the stack is empty
        if (top == null) {
            System.out.println("Stack is empty.");
            return;
        }
        // Prints all records from top to bottom.
        Node cur = top;
        while (cur != null) {
            System.out.println(cur.record.callRecord());
            cur = cur.next;
        }
    }
}
