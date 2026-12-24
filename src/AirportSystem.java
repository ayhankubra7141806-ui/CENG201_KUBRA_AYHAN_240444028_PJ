public class AirportSystem { //It defines reference of three base data structure 
    // We keep our three custom structures together in here
    PassengerList passengerList;
    BoardingQueue boardingQueue;
    BoardingStack boardingStack;

    public AirportSystem() { 
        //this part connects them to each other
        passengerList = new PassengerList();
        boardingQueue = new BoardingQueue();
        boardingStack = new BoardingStack();
    }

    // These are passenger helpers
    public void addPassenger(Passenger passenger) {
        passengerList.addPassenger(passenger);
    }

    public boolean removePassenger(int id) {
        return passengerList.removePassenger(id);
    }

    public Passenger findPassenger(int id) {
        return passengerList.findPassenger(id);
    }

    // queue and stack entry points
    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
    }

    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
    }

    // It takes the next person in line and moves them to the completed stack
    public BoardingRecord processBoardingRequest() {
        BoardingRequest req = boardingQueue.dequeue();
        if (req == null) return null;

        // This Warns us if passenger ID is missing from the list
        if (passengerList.findPassenger(req.passengerId) == null) {
            System.out.println("Warning: passenger ID " + req.passengerId + " not found in list.");
        }
        
        BoardingRecord rec = new BoardingRecord(
            // We call constructor
                req.passengerId,    // It passes the passenger and flight info fron the request into the new record.
                req.flightNumber,
                System.currentTimeMillis() //this gives us current time
        );
        boardingStack.push(rec);
        return rec;
    }
    // It removes the last completed boarding record from stack and puts the passenger back in queue if they are still in the list
    
public BoardingRecord undoLastBoarding() { // I added this for creativity part.
    // It takes the passenger from the undone boarding record and re-queues them
    BoardingRecord last = boardingStack.pop();
    if (last == null) {
        System.out.println("stack is empty.");
        return null;
    }

    Passenger p = passengerList.findPassenger(last.passengerId());
    if (p != null) {
        // If we wanna add back as a new request at the end of the queue
        boardingQueue.enqueue(new BoardingRequest(
                last.passengerId(),
                last.flightNumber(),
                System.currentTimeMillis()
        ));
    }
    return last;
}

    // Sorts passengers by ticket class using bubble sort; good enough for lists of this size
    public void sortPassengersByTicketClass() {

        // if the list is empty,there is nothing to sort
        if (passengerList.head == null){
            return;
        }

        boolean changed;
        do {
            changed = false;
            PassengerList.Node cur = passengerList.head;
            while (cur != null && cur.next != null) {
                if (classOrder(cur.data.ticketClass) > classOrder(cur.next.data.ticketClass)) {
                    // swap passenger objects instead of rewiring pointers
                    Passenger tmp = cur.data;
                    cur.data = cur.next.data;
                    cur.next.data = tmp;
                    changed = true;
                }
                cur = cur.next;
            }
        } while (changed);
    }

    // it maps ticket class names to numeric priority values so they can be compared during sorting
    private int classOrder(String ticketClass) {
        if ("Economy".equalsIgnoreCase(ticketClass)) return 1;
        if ("Business".equalsIgnoreCase(ticketClass)) return 2;
        if ("First".equalsIgnoreCase(ticketClass)) return 3;
        return 4;
    }

    public void printPassengers() {
        passengerList.printList();
    }

    // quick snapshot of everything currently in memory
    public void printSystemState() {
        System.out.println("--- System State ---");
        System.out.println("Passengers:");
        passengerList.printList();
        System.out.println("Queue (" + boardingQueue.size() + "):");
        boardingQueue.printQueue();
        System.out.println("Stack (" + boardingStack.size() + "):");
        boardingStack.printStack();
    }
}
