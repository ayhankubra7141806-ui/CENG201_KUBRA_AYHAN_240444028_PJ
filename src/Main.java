public class Main {
    public static void main(String[] args) {
        // TASK 1: First, we test the passenger linked list.
        System.out.println("TASK 1: PASSENGER LINKED LIST");
        PassengerList list = new PassengerList();
        Passenger[] sample = makePassengers();

        // We add the first 5 passengers to our linked list.
        // This helps us check if adding passengers works correctly.
        for (int i = 0; i < 5; i++) {
            list.addPassenger(sample[i]);
        }
        System.out.println("Added 5 passengers.");

        // Now we remove passenger ID 3 from the list.
        list.removePassenger(3);
        System.out.println("Removed passenger ID 3.");

        // Let's search for passenger ID 2 to see if the search works
        Passenger found = list.findPassenger(2);
        System.out.println("Search ID 2:");
        // If we find the passenger, we print their information.
        if (found != null) {
            found.passengerInfo();
        }
        else{
            System.out.println("Not found");
        }
        // Here we can see the passengers left in the list.
        System.out.println("Final passenger list:");
        list.printList();

        // TASK 2: Now we test our boarding queue.
        // Queue uses FIFO
        //The first request added will be the first one to leave the queue
        System.out.println("TASK 2: BOARDING QUEUE");
        BoardingQueue queue = new BoardingQueue();
        // We create 8 boarding requests and add them to the queue.
        for (int i = 1; i <= 8; i++) {
            queue.enqueue(new BoardingRequest(i, "TK" + (100 + i), i * 1000L));
        }
        // Let's remove the first 3 requests and check their information.
        System.out.println("Added 8 requests; dequeue 3:");

        for (int i = 0; i < 3; i++) {
            BoardingRequest req = queue.dequeue();
            System.out.println("Processed:");
            if (req != null){
                req.boardingRequestInfo();
            }
        }
        // With peek, we can see the next request without removing it.
        BoardingRequest nextReq = queue.peek();
        if (nextReq != null) {
            System.out.println("Next in queue (peek):");
            nextReq.boardingRequestInfo();
        }
        // We check if the queue is empty and how many requests remain.
        System.out.println("Is queue empty? " + queue.isEmpty());
        System.out.println("Remaining queue (" + queue.size() + "):");
        queue.printQueue();

        // TASK 3: Here we test the boarding stack.
        // Stack uses LIFO, so the last record added is the first one removed.
        System.out.println("TASK 3: BOARDING STACK");
        BoardingStack stack = new BoardingStack();
        // We add 5 boarding records to the stack.
        for (int i = 1; i <= 5; i++) {
            stack.push(new BoardingRecord(i, "TK" + (100 + i), i * 2000L));
        }
        // Now we remove 2 records from the top of the stack.
        System.out.println("Added 5 records; pop 2:");

        BoardingRecord p1 = stack.pop();
        // Check if the first record was removed successfully.
        if (p1 != null) System.out.println("Popped: " + p1.callRecord());
        BoardingRecord p2 = stack.pop();
        // We also print the second removed record.
        if (p2 != null) System.out.println("Popped: " + p2.callRecord());

        BoardingRecord topRec = stack.peek();
        if (topRec != null) System.out.println("Top record (peek): " + topRec.callRecord());
        // Finally, we check the stack and print the remaining records.
        System.out.println("Is stack empty? " + stack.isEmpty());
        System.out.println("Remaining stack (" + stack.size() + "):");
        stack.printStack();

        // TASK 4: Now we bring all our structures together.
        // In this part, we test the complete airport system.
        System.out.println("TASK 4: INTEGRATED AIRPORT SYSTEM");
        AirportSystem airport = new AirportSystem();
        // First, we add all sample passengers to the airport system.
        for (Passenger p : sample) {
            airport.addPassenger(p);
        }
        // We create 5 boarding requests for different passengers.
        // Each request gets the current time as its request time.
        for (int i = 1; i <= 5; i++) {
            airport.addBoardingRequest(new BoardingRequest(i, "TK" + (100 + i), System.currentTimeMillis()));
        }
        // We also add 2 records to the stack to test the record history.
        airport.addBoardingRecord(new BoardingRecord(20, "TK120", System.currentTimeMillis()));
        airport.addBoardingRecord(new BoardingRecord(21, "TK121", System.currentTimeMillis()));

        // We process 4 boarding requests one by one.
        // Each completed request is moved from the queue to the stack.
        for (int i = 0; i < 4; i++) {
            BoardingRecord done = airport.processBoardingRequest();
            if (done != null) System.out.println("Boarding processed: " + done.callRecord());
        }
        //search for passenger ID 4 in our airport system.
        Passenger sysFound = airport.findPassenger(4);
        System.out.println("System lookup ID 4:");
        if (sysFound != null) sysFound.passengerInfo();
        // Here we see the current passengers, queue and stack.
        airport.printSystemState();
        // Test undoLastBoarding
        System.out.println("UNDO LAST BOARDING:");
        // We take the last boarding record out of the stack.
        // If the passenger still exists, the method adds a new
        // boarding request for them at the end of the queue.
        BoardingRecord undone = airport.undoLastBoarding();
        // Print the record that we have undone.
        if (undone != null) {
            System.out.println("Boarding undone: " + undone.callRecord());
        }

        System.out.println("System state after undo:");
        airport.printSystemState();
        System.out.println("Passengers sorted by ticket class (Economy, Business, First):");

        // We use bubble sort to change the order of passengers.
        airport.sortPassengersByTicketClass();
        // Show the list after sorting.
        airport.printPassengers();
    }

    private static Passenger[] makePassengers() {
        // We add 10 passengers to test Main.
        return new Passenger[] {
                new Passenger(1, "Alina Işık", "TK101", "Business", 2),
                new Passenger(2, "Deniz Kaya", "TK102", "Economy", 3),
                new Passenger(3, "Ece Tekin", "TK103", "First", 1),
                new Passenger(4, "Mert Aydın", "TK104", "Economy", 4),
                new Passenger(5, "Selin Arslan", "TK105", "Business", 2),
                new Passenger(6, "Can Öztürk", "TK106", "First", 1),
                new Passenger(7, "Elif Kaya", "TK107", "Economy", 3),
                new Passenger(8, "Ali Kara", "TK108", "Business", 2),
                new Passenger(9, "Ayça Yılmaz", "TK109", "Economy", 4),
                new Passenger(10, "Emre Yıldız", "TK110", "First", 1)
        };
    }
}