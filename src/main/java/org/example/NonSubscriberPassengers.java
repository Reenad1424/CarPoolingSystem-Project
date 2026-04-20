package org.example;

public class NonSubscriberPassengers extends Passenger{
    private boolean hasDiscountCoupon;

    public NonSubscriberPassengers(String name, String id,boolean hasDiscountCoupon) {
        super(name, id);
        this.hasDiscountCoupon=hasDiscountCoupon;
    }

    @Override
    public void reserveCar(Car car) throws Exception{
        if(car.getMaxCapacity() == 0){
            throw new Exception("The car " + car.getCode() + " is already full!");
        }

        this.reservedCar=car;
        double basePrice =car.getRoute().getPrice();

        if(hasDiscountCoupon){
            this.tripCost=basePrice-(basePrice*0.1);

        }else{
            this.tripCost=basePrice;
        }
        car.setMaxCapacity(car.getMaxCapacity()-1);

    }

    @Override
    public void displayInfo() {
        System.out.println("Passenger Name: "+name+" |Non subscriber");
        System.out.println("The car code: "+ reservedCar.getCode());
        System.out.println("Final cost: " + tripCost + " SAR");



    }
}
