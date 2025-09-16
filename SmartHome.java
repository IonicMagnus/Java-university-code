public class SmartHome {
    // Base class Appliance
    static class Appliance {
        private String brand;
        private double powerConsumption;

        // Constructor
        public Appliance(String brand, double powerConsumption) {
            this.brand = brand;
            this.powerConsumption = powerConsumption;
        }

        // Methods
        public void turnOn() {
            System.out.println("Turning on " + brand + " appliance");
        }

        public void turnOff() {
            System.out.println("Turning off " + brand + " appliance");
        }

        // Getters and Setters
        public String getBrand() {
            return brand;
        }

        public void setBrand(String brand) {
            this.brand = brand;
        }

        public double getPowerConsumption() {
            return powerConsumption;
        }

        public void setPowerConsumption(double powerConsumption) {
            this.powerConsumption = powerConsumption;
        }
    }

    // WashingMachine class inheriting from Appliance
    static class WashingMachine extends Appliance {
        private int drumSize;

        // Constructor
        public WashingMachine(String brand, double powerConsumption, int drumSize) {
            super(brand, powerConsumption);
            this.drumSize = drumSize;
        }

        // Additional method
        public void washClothes() {
            System.out.println("Washing clothes in a " + getBrand() + " washing machine");
        }

        // Getter and Setter
        public int getDrumSize() {
            return drumSize;
        }

        public void setDrumSize(int drumSize) {
            this.drumSize = drumSize;
        }
    }

    // Refrigerator class inheriting from Appliance
    static class Refrigerator extends Appliance {
        private double temperature;

        // Constructor
        public Refrigerator(String brand, double powerConsumption, double temperature) {
            super(brand, powerConsumption);
            this.temperature = temperature;
        }

        // Additional method
        public void coolItems() {
            System.out.println("Cooling items in a " + getBrand() + " refrigerator at " + temperature + "°C");
        }

        // Getter and Setter
        public double getTemperature() {
            return temperature;
        }

        public void setTemperature(double temperature) {
            this.temperature = temperature;
        }
    }

    // SmartWashingMachine class inheriting from WashingMachine
    static class SmartWashingMachine extends WashingMachine {
        private boolean hasWiFi;

        // Constructor
        public SmartWashingMachine(String brand, double powerConsumption, int drumSize, boolean hasWiFi) {
            super(brand, powerConsumption, drumSize);
            this.hasWiFi = hasWiFi;
        }

        // Method to handle WiFi check
        public void connectToWiFi() {
            if (hasWiFi) {
                System.out.println("Smart Washing Machine connected to WiFi");
            } else {
                System.out.println("This washing machine does not support WiFi");
            }
        }

        // Getter
        public boolean hasWiFi() {
            return hasWiFi;
        }

        // Setter
        public void setHasWiFi(boolean hasWiFi) {
            this.hasWiFi = hasWiFi;
        }
    }
}