public class PassengerList {
    // plain node for single linked list
    static class Node {
        Passenger data;
        Node next;

        // Creates a new node and stores the passenger inside it
        Node(Passenger data) {
            this.data = data;
        }
    }

    Node head;
    // Because we start from head

    // Adds a new passenger to the end of the list.
    public void addPassenger(Passenger p) {
        if (p == null) {
            return;
        }
        if(findPassenger(p.passengerId) !=null)
        {
            return;
        }

        Node n = new Node(p);
        // If the list is empty, the new passenger becomes the first node.
        if (head == null) {
            head = n;
            return;
        }
        // Starts from the first node and moves through the list.
        Node cur = head;
        // Continues until the last node is reached.
        while (cur.next != null) { // It traverses the list while cur.next != null.
            cur = cur.next;
        }
        // Connects the last node to the new passenger.
        cur.next = n;
    }


    // deletes by id, returns true if something was actually removed
    public boolean removePassenger ( int id){
        if (head == null) {
            return false;
        }

        if (head.data.passengerId == id) {
            head = head.next;
            return true;
        }
        // Searches nodes after head and removes the first passenger matching the given id
        Node prev = head;
        Node cur = head.next;
        while (cur != null) {
            if (cur.data.passengerId == id) {
                prev.next = cur.next;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }
    // Finds the specified id.
    public Passenger findPassenger ( int id){
        Node cur = head;
        while (cur != null) {
            if (cur.data.passengerId == id) return cur.data;
            cur = cur.next;
        }
        return null;
    }
    // Prints the information of all passengers.
    public void printList () {
        if (head == null) {
            System.out.println("Passenger list is empty.");
            return;
        }
        Node cur = head;
        while (cur != null) {
            cur.data.passengerInfo(); // it calls method that passengerInfo().
            cur = cur.next;
        }
    }
}
