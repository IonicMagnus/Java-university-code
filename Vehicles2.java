// Abstract Vehicles2 class (renamed from Vehicle)
public abstract class Vehicles2 {
    protected String brand;
    protected Engine engine;

    // Constructor
    public Vehicles2(String brand, Engine engine) {
        this.brand = brand;
        this.engine = engine;
    }

    // Abstract startEngine method
    public abstract void startEngine();

    // Main method for test-0
    public static void main(String[] args) {
        Engine carEngine = new Engine(150);
        Car myCar = new Car("Toyota", 4, carEngine);
        myCar.startEngine();

        Engine bikeEngine = new Engine(20);
        Bike myBike = new Bike("Yamaha", true, bikeEngine);
        myBike.startEngine();

        Engine electricCarEngine = new Engine(200);
        ElectricCar tesla = new ElectricCar("Tesla", 4, 75, electricCarEngine);
        tesla.startEngine();
    }
}

// Engine class
class Engine {
    private int horsePower;

    // Constructor
    public Engine(int horsePower) {
        this.horsePower = horsePower;
    }

    // Getter for horsePower
    public int getHorsePower() {
        return horsePower;
    }
}

// Car class
class Car extends Vehicles2 {
    protected int numDoors;

    // Constructor
    public Car(String brand, int numDoors, Engine engine) {
        super(brand, engine);
        this.numDoors = numDoors;
    }

    // Implement startEngine
    @Override
    public void startEngine() {
        System.out.println("Starting car with " + engine.getHorsePower() + " horsepowers");
    }
}

// Bike class
class Bike extends Vehicles2 {
    private boolean hasCarrier;

    // Constructor
    public Bike(String brand, boolean hasCarrier, Engine engine) {
        super(brand, engine);
        this.hasCarrier = hasCarrier;
    }

    // Implement startEngine
    @Override
    public void startEngine() {
        System.out.println("Starting bike with " + engine.getHorsePower() + " horsepowers");
    }
}

// ElectricCar class
class ElectricCar extends Car {
    private int batteryCapacity;

    // Constructor
    public ElectricCar(String brand, int numDoors, int batteryCapacity, Engine engine) {
        super(brand, numDoors, engine);
        this.batteryCapacity = batteryCapacity;
    }

    // Implement startEngine
    @Override
    public void startEngine() {
        System.out.println("Starting electric car silently with " + engine.getHorsePower() + " horsepowers");
    }
}