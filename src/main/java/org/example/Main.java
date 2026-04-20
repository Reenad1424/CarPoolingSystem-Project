package org.example;



public class Main {

    public static void main(String[] args) {
        Route r1 = new Route("Riyadh", "Dammam", 100.0);
        Route r2 = new Route("Jeddah", "Makkah", 50.0);

        Car[] cars = {
                new Car("C100", r1, 2),
                new Car("C150", r2, 0)
        };

        Passenger[] passengers = new Passenger[3];
        passengers[0] = new SubscriberPassengers("Ahmed", "123");
        passengers[1] = new NonSubscriberPassengers("Sara", "456", true);
        passengers[2] = new NonSubscriberPassengers("Khalid", "789", false);

        String[] startPoints = {"Riyadh", "Jeddah", "Riyadh"};
        String[] endPoints = {"Dammam", "Makkah", "Dammam"};

        // 1. [FEATURE] Counters for the Final Summary Report
        int successCount = 0;
        int failCount = 0;
        double totalRevenue = 0;

        for (int i = 0; i < passengers.length; i++) {
            System.out.println("============ [ Passenger " + (i + 1) + " ] ============");
            boolean carFound = false;

            // 2. [FEATURE] Dynamic Search: Finding a car that matches both Start & End addresses
            for (int j = 0; j < cars.length; j++) {
                String carStart = cars[j].getRoute().getStartAddress();
                String carEnd = cars[j].getRoute().getDestinationAddress();

                if (carStart.equalsIgnoreCase(startPoints[i]) && carEnd.equalsIgnoreCase(endPoints[i])) {
                    carFound = true;
                    try {
                        passengers[i].reserveCar(cars[j]);
                        passengers[i].displayInfo();

                        // 3. [UPDATE] Accumulate data for the final report
                        successCount++;
                        totalRevenue += passengers[i].getTripCost();

                        System.out.println("Route Info: " + carStart + " to " + carEnd);
                        System.out.println("Status: Booking Confirmed!");
                    } catch (Exception e) {
                        // 4. [EXCEPTION HANDLING] Catching capacity errors if the car is full
                        failCount++;
                        System.out.println("Status: Booking Failed!");
                        System.out.println("Reason: " + e.getMessage());
                    }
                    break;
                }
            }

            // 5. [LOGIC] Handling cases where no trip exists for the passenger's request
            if (!carFound) {
                failCount++;
                System.out.println("Status: No matching route found for this passenger.");
            }
            System.out.println("=========================================\n");
        }

        // 6. [FEATURE] Generating a Professional Final Business Report
        System.out.println("********** SYSTEM FINAL REPORT **********");
        System.out.println("✔  Total Successful Bookings: " + successCount);
        System.out.println("✖  Total Failed Attempts   : " + failCount);
        System.out.println("💰 Total Collected Revenue : " + totalRevenue + " SAR");
        System.out.println("*****************************************");
    }}





