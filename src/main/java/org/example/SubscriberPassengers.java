package org.example;

public class SubscriberPassengers extends Passenger{


    public SubscriberPassengers(String name, String id) {
        super(name, id);
    }

    @Override
    public void reserveCar(Car car)throws Exception {
        if(car.getMaxCapacity() == 0){
            throw new Exception("The car " + car.getCode() + " is already full!");
        }
      this.reservedCar=car;
      this.tripCost=car.getRoute().getPrice()*0.5;
      car.setMaxCapacity(car.getMaxCapacity()-1);


    }

    @Override
    public void displayInfo() {
        System.out.println("Passenger name: "+name+" | Subscriber Passenger(50% discount)");
        System.out.println("The car Code: "+reservedCar.getCode());
        System.out.println("Final cost: " + tripCost + " SAR");



    }
}
