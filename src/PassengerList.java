public class PassengerList {
    private class Node{
        Passenger passenger;
        Node next;
        // Creates a new node and stores the passenger inside it
        Node(Passenger passenger) {
            this.passenger = passenger;
            this.next = null;
        }
    }
    // Keeps the first node so we can reach the whole list.(This field is important)
    private Node firstNode;

    // Adds a new passenger to the end of the list.
    public void registerPassenger(Passenger passenger) {
        Node addedNode = new Node(passenger);
        // If the list is empty, the new passenger becomes the first node.
        if (firstNode == null) {
            firstNode = addedNode;
            return;
        }
        // Starts from the first node and moves through the list.
        Node currentNode = firstNode;
        // Continues until the last node is reached.
        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }
        // Connects the last node to the new passenger.
        currentNode.next = addedNode;
    }

    // Removes a passenger using their ID
    public void cancelPassenger(int id) {
        // Checks whether there is anyone in the list.
        if (firstNode == null) {
            System.out.println("The passenger list is empty.");
            return;
        }
        // Checks the first passenger separately.
        if (firstNode.passenger.passengerId() == id) {
            firstNode = firstNode.next;
            System.out.println("Passenger removed successfully.");
            return;
        }

        Node currentNode = firstNode;
        // Looks for the passenger by checking the next node.
        while (currentNode.next != null) {
            if (currentNode.next.passenger.passengerId() == id) {
                currentNode.next = currentNode.next.next;
                System.out.println("Passenger removed successfully.");
                return;
            }

            currentNode = currentNode.next;
        }
        // This message is printed if the ID does not exist.(if-else controlling)
        System.out.println("Passenger not found.");
    }

    // Finds and returns a passenger with the given ID.
    public Passenger locatePassenger(int id) {
        Node currentNode = firstNode;
        // Checks each passenger one by one.
        while (currentNode != null) {
            if (currentNode.passenger.passengerId() == id) {
                return currentNode.passenger;
            }

            currentNode = currentNode.next;
        }
        // Returns null if no matching passenger is found.
        return null;
    }

    // Prints the information of all passengers.
    public void displayPassengers() {
        if (firstNode == null) {
            System.out.println("The passenger list is empty.");
            return;
        }

        Node currentNode = firstNode;
        // Visits every node and displays its passenger information.(traverse)
        while (currentNode != null) {
            currentNode.passenger.passengerInfo();
            currentNode = currentNode.next;
        }
    }
    // Economy comes first, followed by Business and First.
    public void arrangeByClass() {
        // No arrangement is needed if the list has zero or one passenger.
        if (firstNode == null || firstNode.next == null) {
            return;
        }
        // Stores the new arrangement.
        Node newFirstNode = null;
        Node currentNode = firstNode;

        // Takes each passenger and places them.
        while (currentNode != null) {
            Node nextPassengerNode = currentNode.next;

            // Places the passenger at the beginning if their category comes first.(ıt controls them with if-else)
            if (newFirstNode == null ||
                    categoryOrder(currentNode.passenger.ticketClass()) <
                            categoryOrder(newFirstNode.passenger.ticketClass())) {

                currentNode.next = newFirstNode;
                newFirstNode = currentNode;

            } else {
                // Finds where the current passenger should be inserted.
                Node insertPos = newFirstNode;

                while (insertPos.next != null &&
                        categoryOrder(insertPos.next.passenger.ticketClass()) <= categoryOrder(currentNode.passenger.ticketClass())) {
                        insertPos = insertPos.next;
                }
                // Connects the passengers
                currentNode.next = insertPos.next;
                insertPos.next = currentNode;
            }
            currentNode = nextPassengerNode;
        }
        // Updates the first node after arranging all passengers.
        firstNode = newFirstNode;
    }

    // Gives each ticket category a number to determine its order.
    private int categoryOrder(String ticketClass) {
        if (ticketClass == null) {
            return 99;
        }

        if (ticketClass.equalsIgnoreCase("Economy")) {
            return 1;
        } else if (ticketClass.equalsIgnoreCase("Business")) {
            return 2;
        } else if (ticketClass.equalsIgnoreCase("First")) {
            return 3;
        }
        // Unknown categories are placed at the end
        return 99;
    }
}