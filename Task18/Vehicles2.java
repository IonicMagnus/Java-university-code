public abstract class Vehicles2{
    protected String brand;
    protected Engine engine;

    public Vehicles2(String brand, Engine engine){
        this.brand = brand;
        this.engine = engine;
    }

    public abstract void startEngine();
}

class Engine {
    private int horsepower;

    public Engine(int horse){
        this.horsepower = horse;
    }

    public int getHorsePower(){
        return this.horsepower;
    }
}

class Bike extends Vehicles2{
    private boolean hasCarrier;

    public Bike(String brand,boolean hasCarrier, Engine engine){
        super(brand, engine);
        this.hasCarrier = hasCarrier;
    }

    @Override
    public void startEngine(){
        System.out.println("Starting bike with " + this.engine.getHorsePower() + " horsepowers");
    }
}

class Car extends Vehicles2{
    private int numDoors;

    public Car(String brand,int doors, Engine engine){
        super(brand, engine);
        this.numDoors = doors;
    }

    @Override
    public void startEngine(){
        System.out.println("Starting car with " + this.engine.getHorsePower() + " horsepowers");
    }

}

class ElectricCar extends Car {
    private int batteryCapacity;

    public ElectricCar(String brand, int numDoors, int batteryCapacity, Engine engine){
        super(brand, numDoors, engine);
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void startEngine(){
        System.out.println("Starting electric car silently with " + this.engine.getHorsePower() + " horsepowers");
    }
}