import java.util.*;

class Driver {
    private String name;
    private long contact;

    Driver(String name, long contact) {
        this.name = name;
        this.contact = contact;
    }

    public void displayDriver() {
        System.out.println("Driver : " + name);
        System.out.println("Contact: " + contact);
    }
}

class Cab {
    private static int id = 1000;
    private String uberId;
    private String number;
    private String type;
    private int capacity;
    private String status = "AVAILABLE";
    private Driver driver;

    Cab(String number, String type, int capacity, Driver driver) {
        this.uberId = "UBER" + id++;
        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.driver = driver;
    }

    public void displayCab() {
        System.out.println("\nCab ID   : " + uberId);
        System.out.println("Type     : " + type);
        System.out.println("Capacity : " + capacity);
        System.out.println("Status   : " + status);
        System.out.println("Number   : " + number);
        driver.displayDriver();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getUberId() {
        return uberId;
    }
}

class Passenger {
    private String name;
    private int seats;

    Passenger(String name, int seats) {
        this.name = name;
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    public String getName() {
        return name;
    }
}

class Uber {
    private ArrayList<Cab> cabs = new ArrayList<>();
    private Passenger passenger;
    private Cab currentCab;
    private Scanner sc = new Scanner(System.in);

    Uber() {
        cabs.add(new Cab("MH01-1234", "Sedan", 4, new Driver("Om", 9876543210L)));
        cabs.add(new Cab("MH02-5678", "SUV", 6, new Driver("Kunal", 9876543211L)));
        cabs.add(new Cab("MH03-9999", "Hatchback", 3, new Driver("Yash", 9876543212L)));

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Seats required: ");
        int seats = sc.nextInt();

        passenger = new Passenger(name, seats);
    }

    public void homeModule() {
        while (true) {
            System.out.println("\n1. Book Ride");
            System.out.println("2. Cancel Ride");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: bookRide(); break;
                case 2: cancelRide(); break;
                case 3:
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void bookRide() {
        System.out.println("\nAvailable Cabs:");

        for (Cab cab : cabs) {
            if (cab.getStatus().equals("AVAILABLE") &&
                passenger.getSeats() <= cab.getCapacity()) {
                cab.displayCab();
            }
        }

        System.out.print("\nEnter Cab ID: ");
        String id = sc.next();

        for (Cab cab : cabs) {
            if (cab.getUberId().equals(id) &&
                cab.getStatus().equals("AVAILABLE")) {

                currentCab = cab;
                cab.setStatus("BOOKED");

                System.out.println("\nRide Booked Successfully!");
                cab.displayCab();
                return;
            }
        }

        System.out.println("Invalid Cab ID");
    }

    private void cancelRide() {
        if (currentCab == null) {
            System.out.println("No active ride");
            return;
        }

        currentCab.setStatus("AVAILABLE");
        System.out.println("Ride Cancelled");
        currentCab = null;
    }
}

class UberApp {
    public static void main(String[] args) {
        Uber app = new Uber();
        app.homeModule();
    }
}