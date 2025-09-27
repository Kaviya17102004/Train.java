import java.util.*;
class TrainDetails {
    String trainNo, name, source, destination;
    int totalSeats;
    boolean[] seatBooked;
    TrainDetails(String trainNo, String name, String source, String destination, int totalSeats) {
        this.trainNo = trainNo;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.seatBooked = new boolean[totalSeats + 1];
    }
    public String toString() {
        return "Train No: " + trainNo +
                " | Name: " + name +
                " | Source: " + source +
                " | Destination: " + destination +
                " | Available Seats: " + getAvailableSeats();
    }
    int getAvailableSeats() {
        int count = 0;
        for (int i = 1; i <= totalSeats; i++) {
            if (!seatBooked[i]) count++;
        }
        return count;
    }
    int bookSeat() {
        for (int i = 1; i <= totalSeats; i++) {
            if (!seatBooked[i]) {
                seatBooked[i] = true;
                return i;
            }
        }
        return -1;
    }
    void cancelSeat(int seatNo) {
        if (seatNo > 0 && seatNo <= totalSeats) {
            seatBooked[seatNo] = false;
        }
    }
    static String getSeatType(int seatNo) {
        int type = seatNo % 5;
        switch (type) {
            case 1: return "Lower";
            case 2: return "Middle";
            case 3: return "Upper";
            case 4: return "Side Lower";
            case 0: return "Side Upper";
            default: return "Unknown";
        }
    }
}
class Passenger {
    static int idCounter = 1;
    int id;
    String name, gender;
    int age, seatNo;
    String seatType;
    TrainDetails train;
    Passenger(String name, int age, String gender, TrainDetails train, int seatNo) {
        this.id = idCounter++;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.train = train;
        this.seatNo = seatNo;
        this.seatType = TrainDetails.getSeatType(seatNo);
    }
    public String toString() {
        return "ID: " + id + " | " + name + " (" + age + ", " + gender +
                ") | Train: " + train.name +
                " | Seat No: " + seatNo + " (" + seatType + ")";
    }
}
public class Train {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<TrainDetails> trains = new ArrayList<>();
    static ArrayList<Passenger> passengers = new ArrayList<>();
    public static void main(String[] args) {
        String[] cities = {"Chennai", "Coimbatore", "Erode", "Salem", "Trichy",
                "Madurai", "Bangalore", "Tiruppur", "Delhi", "Mumbai"};
        for (int i = 101; i <= 150; i++) {
            String trainNo = String.valueOf(i);
            String name = "Express " + i;
            String source = cities[i % cities.length];
            String destination = cities[(i + 3) % cities.length];
            trains.add(new TrainDetails(trainNo, name, source, destination, 40));
        }
        while (true) {
            System.out.println("\n==== Railway Reservation System ====");
            System.out.println("1. View Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: viewTrains(); break;
                case 2: bookTicket(); break;
                case 3: viewBookings(); break;
                case 4: cancelTicket(); break;
                case 5: System.out.println("Exiting... Thank you!"); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
    static void viewTrains() {
        for (TrainDetails t : trains) {
            System.out.println(t);
        }
    }
    static void bookTicket() {
        System.out.print("Enter Train No: ");
        String no = sc.nextLine();
        TrainDetails selected = null;
        for (TrainDetails t : trains) {
            if (t.trainNo.equals(no)) {
                selected = t; break;
            }
        }
        if (selected == null) {
            System.out.println(" Train not found!"); return;
        }
        int seatNo = selected.bookSeat();
        if (seatNo == -1) {
            System.out.println("No seats available!");
            return;
        }
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();
        passengers.add(new Passenger(name, age, gender, selected, seatNo));
        System.out.println("Ticket booked successfully! Seat No: " + seatNo + " (" + TrainDetails.getSeatType(seatNo) + ")");
    }
    static void viewBookings() {
        if (passengers.isEmpty()) {
            System.out.println("No bookings yet!");
            return;
        }
        for (Passenger p : passengers) {
            System.out.println(p);
        }
    }
    static void cancelTicket() {
        System.out.print("Enter Passenger ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        Passenger toRemove = null;
        for (Passenger p : passengers) {
            if (p.id == id) {
                toRemove = p; break;
            }
        }
        if (toRemove == null) {
            System.out.println("Passenger not found");
        } else {
            toRemove.train.cancelSeat(toRemove.seatNo);
            passengers.remove(toRemove);
            System.out.println("Ticket cancelled successfully");
        }
    }
}
