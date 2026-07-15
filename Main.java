abstract class Vehicle {
    private String vehicleNumber, modelName;
    private double rentalRatePerDay;
    private int rentalDays;

    Vehicle(String vehicleNumber, String modelName,
            double rentalRatePerDay, int rentalDays) {
        this.vehicleNumber = vehicleNumber;
        this.modelName = modelName;
        this.rentalRatePerDay = rentalRatePerDay;
        this.rentalDays = rentalDays;
    }

    public String getVehicleNumber() { 
    	return vehicleNumber; 
    }
    public String getModelName() {
    	return modelName; 
    }
    public double getRentalRatePerDay() { 
    	return rentalRatePerDay;
    }
    public int getRentalDays() {
    	return rentalDays; 
    }

    abstract double calculateRentalCost();
    abstract void displayVehicleDetails();
}

class Car extends Vehicle {
    Car(String no, String model, double rate, int days) {
        super(no, model, rate, days);
    }

    double calculateRentalCost() {
        return getRentalRatePerDay() * getRentalDays() + 500;
    }

    void displayVehicleDetails() {
        System.out.println("Car : " + getModelName() + " - " + getVehicleNumber());
    }
}

class Bike extends Vehicle {
    Bike(String no, String model, double rate, int days) {
        super(no, model, rate, days);
    }

    double calculateRentalCost() {
        return getRentalRatePerDay() * getRentalDays() + 100;
    }

    void displayVehicleDetails() {
        System.out.println("Bike : " + getModelName() + " - " + getVehicleNumber());
    }
}

class Bus extends Vehicle {
    Bus(String no, String model, double rate, int days) {
        super(no, model, rate, days);
    }

    double calculateRentalCost() {
        return getRentalRatePerDay() * getRentalDays() + (800 * getRentalDays());
    }

    void displayVehicleDetails() {
        System.out.println("Bus : " + getModelName() + " - " + getVehicleNumber());
    }
}
public class Main {
	public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Car("TN01", "i20", 2000, 3),
            new Bike("TN03", "R15", 800, 2),
            new Bus("TN05", "Volvo", 5000, 4),
         
        };

        double total = 0, max = 0;
        Vehicle highest = null;

        for (Vehicle v : vehicles) {
            v.displayVehicleDetails();
            double cost = v.calculateRentalCost();
            System.out.println("Rental Cost: ₹" + cost);

            total += cost;

            if (cost > max) {
                max = cost;
                highest = v;
            }
        }

        System.out.println("\nTotal Rental Collection: ₹" + total);

        System.out.println("\nHighest Rental Income Vehicle:");
        highest.displayVehicleDetails();
        System.out.println("Income: ₹" + max);
    }
}
