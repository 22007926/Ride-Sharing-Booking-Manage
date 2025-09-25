import java.util.Scanner;

// RideRequest Class
class RideRequest {
    private int rideId;
    private String passengerName;
    private String pickupLocation;
    private String dropoffLocation;
    private float fare;

    // Parameterized constructor
    public RideRequest(int rideId, String passengerName, String pickupLocation,
            String dropoffLocation, float fare) {
        this.rideId = rideId;
        this.passengerName = passengerName;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.fare = fare;
    }

    // Getters and setters (Encapsulation)
    public int getRideId() {
        return rideId;
    }

    public void setRideId(int rideId) {
        this.rideId = rideId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public float getFare() {
        return fare;
    }

    public void setFare(float fare) {
        this.fare = fare;
    }

    // Display method
    public void display() {
        System.out.println("Ride ID: " + rideId);
        System.out.println("Passenger: " + passengerName);
        System.out.println("Pickup: " + pickupLocation);
        System.out.println("Dropoff: " + dropoffLocation);
        System.out.println("Fare: $" + fare);
        System.out.println("-----------------------------");
    }
}

// Node Class for Linked List
class Node {
    RideRequest data;
    Node next;

    public Node(RideRequest data) {
        this.data = data;
        this.next = null;
    }
}

// Singly Linked List Implementation
class SinglyLinkedList {
    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    // Insert at end
    public void insertAtEnd(RideRequest ride) {
        Node newNode = new Node(ride);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Delete by ID
    public boolean deleteById(int rideId) {
        if (head == null)
            return false;
        if (head.data.getRideId() == rideId) {
            head = head.next;
            return true;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.data.getRideId() == rideId) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Search by ID
    public RideRequest searchById(int rideId) {
        Node current = head;
        while (current != null) {
            if (current.data.getRideId() == rideId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Display all rides
    public void displayAll() {
        if (head == null) {
            System.out.println("No rides available.");
            return;
        }
        Node current = head;
        while (current != null) {
            current.data.display();
            current = current.next;
        }
    }

    // Get head node for recursion
    public Node getHead() {
        return head;
    }

    public boolean isEmpty() {
        return head == null;
    }
}

// Main Ride Sharing Manager Class
public class RideSharingManager {
    private SinglyLinkedList rideList;
    private Scanner scanner;
    private int nextRideId;

    public RideSharingManager() {
        rideList = new SinglyLinkedList();
        scanner = new Scanner(System.in);
        nextRideId = 1;
    }

    // Insertion Sort Algorithm
    public void sortRidesByFare() {
        if (rideList.isEmpty()) {
            System.out.println("No rides to sort.");
            return;
        }
        int size = 0;
        Node current = rideList.getHead();
        while (current != null) {
            size++;
            current = current.next;
        }
        RideRequest[] ridesArray = new RideRequest[size];
        current = rideList.getHead();
        for (int i = 0; i < size; i++) {
            ridesArray[i] = current.data;
            current = current.next;
        }
        for (int i = 1; i < size; i++) {
            RideRequest key = ridesArray[i];
            int j = i - 1;
            while (j >= 0 && ridesArray[j].getFare() > key.getFare()) {
                ridesArray[j + 1] = ridesArray[j];
                j = j - 1;
            }
            ridesArray[j + 1] = key;
        }
        System.out.println("\nRides Sorted by Fare (Low to High):");
        for (RideRequest r : ridesArray) {
            r.display();
        }
    }

    // Recursive Functions
    public void printReverseRecursive(Node current) {
        if (current == null)
            return;
        printReverseRecursive(current.next);
        current.data.display();
    }

    public float calculateTotalFareRecursive(Node current) {
        if (current == null)
            return 0;
        return current.data.getFare() + calculateTotalFareRecursive(current.next);
    }

    // Menu Operations
    public void addRideRequest() {
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();
        System.out.print("Enter pickup location: ");
        String pickup = scanner.nextLine();
        System.out.print("Enter dropoff location: ");
        String dropoff = scanner.nextLine();
        System.out.print("Enter fare: $");
        float fare = scanner.nextFloat();
        scanner.nextLine();

        RideRequest newRide = new RideRequest(nextRideId, name, pickup, dropoff, fare);
        rideList.insertAtEnd(newRide);
        System.out.println("Ride added successfully! Ride ID: " + nextRideId);
        nextRideId++;
    }

    public void deleteRideById() {
        if (rideList.isEmpty()) {
            System.out.println("No rides available to delete.");
            return;
        }
        System.out.print("Enter ride ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if (rideList.deleteById(id)) {
            System.out.println("Ride ID " + id + " deleted successfully.");
        } else {
            System.out.println("Ride ID " + id + " not found.");
        }
    }

    public void searchRideById() {
        if (rideList.isEmpty()) {
            System.out.println("No rides available to search.");
            return;
        }
        System.out.print("Enter ride ID to search: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        RideRequest ride = rideList.searchById(id);
        if (ride != null) {
            System.out.println("Ride found:");
            ride.display();
        } else {
            System.out.println("Ride ID " + id + " not found.");
        }
    }

    public void displayAllRides() {
        rideList.displayAll();
    }

    // Menu System
    public void showMenu() {
        while (true) {
            System.out.println("\n--- Ride Sharing Booking Manager ---");
            System.out.println("1. Add Ride Request");
            System.out.println("2. Delete Ride by ID");
            System.out.println("3. Search Ride by ID");
            System.out.println("4. Display All Rides");
            System.out.println("5. Sort Rides by Fare (Insertion Sort)");
            System.out.println("6. Print Rides in Reverse (Recursion)");
            System.out.println("7. Calculate Total Fare (Recursion)");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        addRideRequest();
                        break;
                    case 2:
                        deleteRideById();
                        break;
                    case 3:
                        searchRideById();
                        break;
                    case 4:
                        displayAllRides();
                        break;
                    case 5:
                        sortRidesByFare();
                        break;
                    case 6:
                        if (rideList.isEmpty()) {
                            System.out.println("No rides available.");
                        } else {
                            printReverseRecursive(rideList.getHead());
                        }
                        break;
                    case 7:
                        float total = calculateTotalFareRecursive(rideList.getHead());
                        System.out.println("Total Fare: $" + total);
                        break;
                    case 8:
                        System.out.println("Exiting program. Goodbye!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        RideSharingManager manager = new RideSharingManager();
        manager.showMenu();
    }
}
