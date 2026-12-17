public class BoardingQueue {
    // Node holding a single boarding request and a link to the next item in line.
    private static class Node {
        BoardingRequest request;
        Node next;
        Node(BoardingRequest request) {
            this.request = request;
        }
    }
    // front points to the next item to leave, rear points to the last item added.
    private Node front, rear;
    // Tracks current queue size.
    private int count;
    // Adds a request to the end of the queue.
    public void enqueue(BoardingRequest request) {
        Node node = new Node(request);
        // When empty, both front and rear refer to the new node.(Controlling)
        if (rear == null) {
            front = rear = node;
        }
        else {
            rear.next = node;
            rear = node; }
        count++;
    }
    // Removes and returns the "first" request in the queue, or null if it is empty.
    public BoardingRequest dequeue() {
        if (front == null) {
            return null;
        }
        BoardingRequest result = front.request;
        front = front.next;
        // Queue became empty after removing the last item, so clear rear too.
        if (front == null) {
            rear = null;
        }
        count--;
        return result;
    }
    public int size() {
        return count; }
    // If there are any requests waiting it checks.
    public boolean isEmpty() {
        return front == null;
    }
    // Prints all "queued" requests from front to rear.
    public void printQueue() {
        if (front == null) {
            System.out.println("(Queue is empty)");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.println(current.request);
            current = current.next;
        }
    }
}

