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
    private Node front;
    private Node rear;
    // Tracks current queue size.
    private int count;

    public void enqueue(BoardingRequest request) {
        if (request == null) {
            return;
        }
        Node n = new Node(request);
        // When empty, both front and rear refer to the new node.(Controlling)
        if (rear == null) {
            front = n;
            rear = n;
        } else {
            rear.next = n;
            rear = n;
        }
        count++;
    }
    // Removes and returns the "first" request in the queue, or null if it is empty.
    public BoardingRequest dequeue() {
        if (front == null) {
            return null;
        }

        BoardingRequest out = front.request;
        front = front.next;
        // Queue became empty after removing the last item, so clear rear too.
        if (front == null){
            rear = null;
        }
        count--;
        return out;
    }

    public BoardingRequest peek() {
        if (front == null) return null;
        return front.request;
    }
    // If there are any requests waiting it checks.
    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return count;
    }
    // Prints all "queued" requests from front to rear.
    public void printQueue() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }
        Node cur = front;
        while (cur != null) {
            cur.request.boardingRequestInfo();
            cur = cur.next;
        }
    }
