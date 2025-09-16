import java.util.LinkedList;
import java.util.Queue;

// Passenger class
class Passenger {
    private String name;
    private String destination;
    private DispatchCenter dispatchCenter;

    // Constructor
    public Passenger(String name) {
        this.name = name;
    }

    // Request a ride
    public void requestRide(String destination, DispatchCenter dispatchCenter) {
        this.destination = destination;
        this.dispatchCenter = dispatchCenter;
        System.out.println("Passenger " + name + " requested a ride to " + destination);
        dispatchCenter.addPassengerRequest(this);
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDestination() {
        return destination;
    }

    // Clear dispatch center reference after ride assignment
    public void clearDispatchCenter() {
        this.dispatchCenter = null;
    }
}

// Taxi class
public class Taxi {
    private String id;
    private boolean isAvailable;
    private Passenger assignedPassenger;
    private DispatchCenter dispatchCenter;

    // Constructor
    public Taxi(String id) {
        this.id = id;
        this.isAvailable = false;
        this.assignedPassenger = null;
    }

    // Set availability
    public void setAvailable(boolean available) {
        if (available && !isAvailable) {
            System.out.println("Taxi " + id + " is now available");
            isAvailable = true;
            dispatchCenter.notifyTaxiAvailable(this);
        } else if (!available) {
            isAvailable = false;
        }
    }

    // Respond to ride assignment
    public void respondToRide(boolean accept) {
        if (assignedPassenger == null) {
            return;
        }
        if (accept) {
            System.out.println("Taxi " + id + " accepted the ride to " + assignedPassenger.getDestination());
            assignedPassenger.clearDispatchCenter();
            assignedPassenger = null;
            isAvailable = false;
        } else {
            System.out.println("Taxi " + id + " rejected the ride to " + assignedPassenger.getDestination() + ". Searching for another taxi...");
            dispatchCenter.handleRideRejection(this, assignedPassenger);
            assignedPassenger = null;
        }
    }

    // Assign passenger to taxi
    public void assignPassenger(Passenger passenger) {
        this.assignedPassenger = passenger;
    }

    // Set dispatch center (for registration)
    public void setDispatchCenter(DispatchCenter dispatchCenter) {
        this.dispatchCenter = dispatchCenter;
    }

    // Getters
    public String getId() {
        return id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Main method for test-0
    public static void main(String[] args) {
        DispatchCenter dispatchCenter = new DispatchCenter();
        Passenger alice = new Passenger("Alice");
        Passenger bob = new Passenger("Bob");
        Taxi taxi1 = new Taxi("Taxi-01");
        Taxi taxi2 = new Taxi("Taxi-02");
        Taxi taxi3 = new Taxi("Taxi-03");
        dispatchCenter.registerTaxi(taxi1);
        dispatchCenter.registerTaxi(taxi2);
        dispatchCenter.registerTaxi(taxi3);
        alice.requestRide("Airport", dispatchCenter);
        bob.requestRide("Downtown", dispatchCenter);
        taxi1.setAvailable(true);
        taxi2.setAvailable(true);
        taxi3.setAvailable(true);
        taxi1.respondToRide(true);
        taxi2.respondToRide(false);
        taxi3.respondToRide(true);
    }
}

// DispatchCenter class
class DispatchCenter {
    private Queue<Passenger> passengerQueue;
    private Queue<Taxi> taxiQueue;

    // Constructor
    public DispatchCenter() {
        this.passengerQueue = new LinkedList<>();
        this.taxiQueue = new LinkedList<>();
    }

    // Register taxi
    public void registerTaxi(Taxi taxi) {
        taxi.setDispatchCenter(this);
    }

    // Add passenger request to queue
    public void addPassengerRequest(Passenger passenger) {
        passengerQueue.add(passenger);
        assignRideIfPossible();
    }

    // Notify when taxi becomes available
    public void notifyTaxiAvailable(Taxi taxi) {
        if (taxi.isAvailable()) {
            taxiQueue.add(taxi);
            assignRideIfPossible();
        }
    }

    // Handle ride rejection
    public void handleRideRejection(Taxi rejectingTaxi, Passenger passenger) {
        passengerQueue.add(passenger);
        taxiQueue.add(rejectingTaxi);
        assignRideIfPossible();
    }

    // Assign ride if possible
    private void assignRideIfPossible() {
        while (!passengerQueue.isEmpty() && !taxiQueue.isEmpty()) {
            Passenger passenger = passengerQueue.poll();
            Taxi taxi = taxiQueue.poll();
            taxi.assignPassenger(passenger);
            System.out.println("Dispatch assigned Taxi " + taxi.getId() + " to passenger " + passenger.getName());
        }
    }
}