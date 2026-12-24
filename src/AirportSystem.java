public class AirportSystem {
    // keeping our three custom structures together here
    PassengerList passengerList;
    BoardingQueue boardingQueue;
    BoardingStack boardingStack;

    public AirportSystem() {
        passengerList = new PassengerList();
        boardingQueue = new BoardingQueue();
        boardingStack = new BoardingStack();
    }

    // passenger helpers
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

    // takes the next person in line and moves them to the completed stack
    public BoardingRecord processBoardingRequest() {
        BoardingRequest req = boardingQueue.dequeue();
        if (req == null) return null;

        // Warn if passenger ID is missing from the list
        if (passengerList.findPassenger(req.passengerId) == null) {
            System.out.println("Warning: passenger ID " + req.passengerId + " not found in list.");
        }

        BoardingRecord rec = new BoardingRecord(
                req.passengerId,
                req.flightNumber,
                System.currentTimeMillis()
        );
        boardingStack.push(rec);
        return rec;
    }

    // Sorts passengers by ticket class using bubble sort; good enough for lists of this size
    public void sortPassengersByTicketClass() {

        // Nothing to sort if the list is empty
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

    // maps class names to numbers so sorting stays readable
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