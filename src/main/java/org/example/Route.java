package org.example;

public class Route  {
    private String startAddress;
    private String destinationAddress;
    private double price;

    public Route(String startAddress ,String destinationAddress,double price) {
        this.startAddress = startAddress;
        this.destinationAddress=destinationAddress;

        if(price < 0) {
            this.price = 0;
        } else {
            this.price = price;
        }

    }

    public String getStartAddress() {
        return startAddress;
    }

    public void setStartAddress(String startAddress) {
        this.startAddress = startAddress;
    }

    public String getDestinationAddress() {
        return destinationAddress;
    }

    public void setDestinationAddress(String destinationAddress) {
        this.destinationAddress = destinationAddress;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    @Override
    public String toString() {
        return startAddress + " -> " + destinationAddress + " (Price: " + price + ")";
    }

}
