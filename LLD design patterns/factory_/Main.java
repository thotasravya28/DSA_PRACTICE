package factory_;

public class Main {

    public static void main(String[] args) {
        Vehicle car = VehicleFactory.createVehicle("car");
        car.start();

        Vehicle bike = VehicleFactory.createVehicle("bike");
        bike.start();


    }
    
}
