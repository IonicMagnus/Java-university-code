// Provided interface
interface SpecialFunctionality {
    void fire();
}

// Provided Person class, now with main method
public class Person {
    String name;
    int age;
    String address;

    public Person(String name, int age, String address) {
        System.out.println("Person constructor");
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
    }

    // Added main method for test-0
    public static void main(String[] args) {
        Worker worker = new Worker("John", 30, "123 Main St", "W123");
        worker.displayInfo();
        worker.updateWorkerInfo("456 Elm St");
        worker.displayInfo();
        worker.updateWorkerInfo(35);
        worker.displayInfo();
        worker.fire();
        worker.displayInfo();
    }
}

// Worker class
class Worker extends Person implements SpecialFunctionality {
    private String workerID;

    // Constructor chaining to Person
    public Worker(String name, int age, String address, String workerID) {
        super(name, age, address);
        this.workerID = workerID;
    }

    // Overloaded updateWorkerInfo for address
    public void updateWorkerInfo(String address) {
        this.address = address;
    }

    // Overloaded updateWorkerInfo for age
    public void updateWorkerInfo(int age) {
        this.age = age;
    }

    // Implement fire from SpecialFunctionality
    @Override
    public void fire() {
        this.address = "Fired";
        System.out.println("Worker " + workerID + " has been fired!");
    }
}