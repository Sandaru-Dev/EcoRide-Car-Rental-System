import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class Main {

    // In-memory "database"
    private static final List<Vehicle> vehicles = new ArrayList<>();
    private static final List<Customer> customers = new ArrayList<>();
    private static final List<Reservation> reservations = new ArrayList<>();

    private static final Scanner scanner = new Scanner(System.in);

    // Pricing table row
    private static class PricingRow {
        double dailyFee;
        int freeKmPerDay;
        double extraPerKm;
        double taxRate;

        PricingRow(double dailyFee, int freeKmPerDay, double extraPerKm, double taxRate) {
            this.dailyFee = dailyFee;
            this.freeKmPerDay = freeKmPerDay;
            this.extraPerKm = extraPerKm;
            this.taxRate = taxRate;
        }
    }

    // Category → pricing row
    private static final Map<String, PricingRow> PRICING = new HashMap<>();

    static {
        PRICING.put("Compact Petrol", new PricingRow(5000, 100, 50, 0.10));
        PRICING.put("Hybrid",         new PricingRow(7500, 150, 60, 0.12));
        PRICING.put("Electric",       new PricingRow(10000,200, 40, 0.08));
        PRICING.put("Luxury SUV",     new PricingRow(15000,250, 75, 0.15));
    }

    public static void main(String[] args) {
        seedSampleData();
        runMenu();
    }

    private static void runMenu() {
        while (true) {
            System.out.println("\n=== Welcome to EcoRide ===");
            System.out.println("1. Manage Vehicles");
            System.out.println("2. Manage Customers");
            System.out.println("3. New Reservation");
            System.out.println("4. Manage Reservations");
            System.out.println("5. Generate Invoice");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = readInt();
            switch (choice) {
                case 1 -> menuVehicles();
                case 2 -> menuCustomers();
                case 3 -> createReservation();
                case 4 -> menuReservations();
                case 5 -> generateInvoice();
                case 0 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // ---------------- Vehicles ----------------

    private static void menuVehicles() {
        while (true) {
            System.out.println("\n--- Vehicles ---");
            System.out.println("1. View vehicles");
            System.out.println("2. Add vehicle");
            System.out.println("3. Remove vehicle");
            System.out.println("4. Change availability");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = readInt();
            switch (choice) {
                case 1 -> listVehicles();
                case 2 -> addVehicle();
                case 3 -> removeVehicle();
                case 4 -> changeAvailability();
                case 0 -> { return; }
                default -> System.out.println("Invalid");
            }
        }
    }

    private static void listVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles.");
            return;
        }
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

  private static void addVehicle() {
    System.out.print("Car ID: ");
    String id = scanner.nextLine();
    System.out.print("Model: ");
    String model = scanner.nextLine();

    System.out.println("Category options:");
    System.out.println("1. Compact Petrol");
    System.out.println("2. Hybrid");
    System.out.println("3. Electric");
    System.out.println("4. Luxury SUV");
    System.out.print("Choose: ");
    int opt = readInt();

    String category;
    Vehicle newVehicle;

    switch (opt) {
        case 1 -> {
            category = "Compact Petrol";
            PricingRow row = PRICING.get(category);
            System.out.println("Default daily rate for " + category + " is " + row.dailyFee);
            System.out.print("Enter daily rate (or same value): ");
            double rate = readDouble();
            newVehicle = new CompactPetrolVehicle(id, model, rate, "Available");
        }
        case 2 -> {
            category = "Hybrid";
            PricingRow row = PRICING.get(category);
            System.out.println("Default daily rate for " + category + " is " + row.dailyFee);
            System.out.print("Enter daily rate (or same value): ");
            double rate = readDouble();
            newVehicle = new HybridVehicle(id, model, rate, "Available");
        }
        case 3 -> {
            category = "Electric";
            PricingRow row = PRICING.get(category);
            System.out.println("Default daily rate for " + category + " is " + row.dailyFee);
            System.out.print("Enter daily rate (or same value): ");
            double rate = readDouble();
            newVehicle = new ElectricVehicle(id, model, rate, "Available");
        }
        case 4 -> {
            category = "Luxury SUV";
            PricingRow row = PRICING.get(category);
            System.out.println("Default daily rate for " + category + " is " + row.dailyFee);
            System.out.print("Enter daily rate (or same value): ");
            double rate = readDouble();
            newVehicle = new LuxurySuvVehicle(id, model, rate, "Available");
        }
        default -> {
            System.out.println("Invalid category.");
            return;
        }
    }

    vehicles.add(newVehicle);
    System.out.println("Vehicle added.");
}


    private static void removeVehicle() {
        System.out.print("Car ID to remove: ");
        String id = scanner.nextLine();
        Vehicle v = findVehicleById(id);
        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        vehicles.remove(v);
        System.out.println("Vehicle removed.");
    }

    private static void changeAvailability() {
        System.out.print("Car ID: ");
        String id = scanner.nextLine();
        Vehicle v = findVehicleById(id);
        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        System.out.println("1. Available");
        System.out.println("2. Reserved");
        System.out.println("3. Under Maintenance");
        System.out.print("Choose: ");
        int opt = readInt();
        String status = switch (opt) {
            case 1 -> "Available";
            case 2 -> "Reserved";
            case 3 -> "Under Maintenance";
            default -> v.getAvailability();
        };
        v.setAvailability(status);
        System.out.println("Updated.");
    }

    // ---------------- Customers ----------------

    private static void menuCustomers() {
        while (true) {
            System.out.println("\n--- Customers ---");
            System.out.println("1. View customers");
            System.out.println("2. Add customer");
            System.out.println("3. Remove customer");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = readInt();
            switch (choice) {
                case 1 -> listCustomers();
                case 2 -> addCustomer();
                case 3 -> removeCustomer();
                case 0 -> { return; }
                default -> System.out.println("Invalid");
            }
        }
    }

    private static void listCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers.");
            return;
        }
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    private static void addCustomer() {
        System.out.print("Customer ID (NIC/Passport): ");
        String id = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Contact: ");
        String contact = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        customers.add(new Customer(id, name, contact, email));
        System.out.println("Customer added.");
    }

    private static void removeCustomer() {
        System.out.print("Customer ID to remove: ");
        String id = scanner.nextLine();
        Customer c = findCustomerById(id);
        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }
        customers.remove(c);
        System.out.println("Customer removed.");
    }

    // ---------------- Reservations ----------------

    private static void createReservation() {
        System.out.println("\n--- New Reservation ---");
        System.out.print("Booking ID: ");
        String bookingId = scanner.nextLine();

        System.out.print("Customer ID: ");
        String custId = scanner.nextLine();
        Customer customer = findCustomerById(custId);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Select category:");
        System.out.println("1. Compact Petrol");
        System.out.println("2. Hybrid");
        System.out.println("3. Electric");
        System.out.println("4. Luxury SUV");
        System.out.print("Choose: ");
        int opt = readInt();
        String category = switch (opt) {
            case 1 -> "Compact Petrol";
            case 2 -> "Hybrid";
            case 3 -> "Electric";
            case 4 -> "Luxury SUV";
            default -> null;
        };
        if (category == null) {
            System.out.println("Invalid category.");
            return;
        }

        List<Vehicle> available = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getCategory().equals(category) && v.getAvailability().equals("Available")) {
                available.add(v);
            }
        }
        if (available.isEmpty()) {
            System.out.println("No available vehicles in this category.");
            return;
        }

        System.out.println("Available vehicles:");
        for (int i = 0; i < available.size(); i++) {
            System.out.println((i + 1) + ". " + available.get(i));
        }
        System.out.print("Choose vehicle: ");
        int index = readInt() - 1;
        if (index < 0 || index >= available.size()) {
            System.out.println("Invalid choice.");
            return;
        }
        Vehicle chosen = available.get(index);

        System.out.print("Start date (YYYY-MM-DD): ");
        LocalDate start = LocalDate.parse(scanner.nextLine());
        System.out.print("End date   (YYYY-MM-DD): ");
        LocalDate end = LocalDate.parse(scanner.nextLine());
        System.out.print("Expected total km: ");
        int expectedKm = readInt();

        // business rules
        if (start.isBefore(LocalDate.now().plusDays(3))) {
            System.out.println("Start date must be at least 3 days from today.");
            return;
        }
        if (end.isBefore(start)) {
            System.out.println("End date must be after start date.");
            return;
        }

        Reservation r = new Reservation(
                bookingId, customer, chosen,
                start, end, expectedKm,
                LocalDateTime.now(), "New"
        );
        reservations.add(r);
        chosen.setAvailability("Reserved");
        System.out.println("Reservation created. Deposit LKR " + Reservation.DEPOSIT + " will be charged.");
    }

    private static void menuReservations() {
        while (true) {
            System.out.println("\n--- Manage Reservations ---");
            System.out.println("1. View all reservations");
            System.out.println("2. Search by customer name");
            System.out.println("3. View by date");
            System.out.println("4. Cancel reservation");
            System.out.println("5. Update reservation");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = readInt();
            switch (choice) {
                case 1 -> listReservations();
                case 2 -> searchReservationsByName();
                case 3 -> searchReservationsByDate();
                case 4 -> cancelReservation();
                case 5 -> updateReservation();
                case 0 -> { return; }
                default -> System.out.println("Invalid");
            }
        }
    }

    private static void listReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations.");
            return;
        }
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    private static void searchReservationsByName() {
        System.out.print("Name contains: ");
        String name = scanner.nextLine().toLowerCase();
        for (Reservation r : reservations) {
            if (r.getCustomer().getName().toLowerCase().contains(name)) {
                System.out.println(r);
            }
        }
    }

    private static void searchReservationsByDate() {
        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate d = LocalDate.parse(scanner.nextLine());
        for (Reservation r : reservations) {
            if (!d.isBefore(r.getStartDate()) && !d.isAfter(r.getEndDate())) {
                System.out.println(r);
            }
        }
    }

    private static void cancelReservation() {
        System.out.print("Booking ID: ");
        String id = scanner.nextLine();
        Reservation r = findReservationById(id);
        if (r == null) {
            System.out.println("Reservation not found.");
            return;
        }
        if (!r.canModify()) {
            System.out.println("Cannot cancel: more than 2 days since booking.");
            return;
        }
        r.setStatus("Cancelled");
        r.getVehicle().setAvailability("Available");
        System.out.println("Reservation cancelled.");
    }

    private static void updateReservation() {
        System.out.print("Booking ID: ");
        String id = scanner.nextLine();
        Reservation r = findReservationById(id);
        if (r == null) {
            System.out.println("Reservation not found.");
            return;
        }
        if (!r.canModify()) {
            System.out.println("Cannot update: more than 2 days since booking.");
            return;
        }

        System.out.print("New start date (YYYY-MM-DD): ");
        LocalDate start = LocalDate.parse(scanner.nextLine());
        System.out.print("New end date   (YYYY-MM-DD): ");
        LocalDate end = LocalDate.parse(scanner.nextLine());
        System.out.print("New expected km: ");
        int expected = readInt();

        if (start.isBefore(LocalDate.now().plusDays(3))) {
            System.out.println("Start date must be at least 3 days from today.");
            return;
        }
        if (end.isBefore(start)) {
            System.out.println("End date must be after start date.");
            return;
        }

        r.setStartDate(start);
        r.setEndDate(end);
        r.setExpectedKm(expected);
        System.out.println("Reservation updated.");
    }

    // ---------------- Invoices ----------------

    private static void generateInvoice() {
        System.out.print("Booking ID: ");
        String id = scanner.nextLine();
        Reservation r = findReservationById(id);
        if (r == null) {
            System.out.println("Reservation not found.");
            return;
        }
        System.out.print("Actual km driven: ");
        int actualKm = readInt();

        Invoice invoice = calculateInvoice(r, actualKm);
        r.setStatus("Confirmed");
        r.getVehicle().setAvailability("Available");

        System.out.println(invoice);
    }

    private static Invoice calculateInvoice(Reservation r, int actualKm) {
        Vehicle v = r.getVehicle();
        PricingRow row = PRICING.get(v.getCategory());
        long days = r.getDays();

        double basePrice = row.dailyFee * days;

        int freeKmTotal = row.freeKmPerDay * (int) days;
        int extraKm = Math.max(0, actualKm - freeKmTotal);
        double extraCharge = extraKm * row.extraPerKm;

        double discount = (days >= 7) ? basePrice * 0.10 : 0.0;

        double subTotal = basePrice + extraCharge - discount;
        double tax = subTotal * row.taxRate;
        double gross = subTotal + tax;

        double deposit = Reservation.DEPOSIT;
        double finalPayable = gross - deposit;

        String invoiceId = "INV-" + System.currentTimeMillis();
        return new Invoice(invoiceId, r, basePrice, extraCharge, discount, tax, deposit, finalPayable);
    }

    // ---------------- Helpers ----------------

    private static Vehicle findVehicleById(String id) {
        for (Vehicle v : vehicles) {
            if (v.getCarId().equals(id)) return v;
        }
        return null;
    }

    private static Customer findCustomerById(String id) {
        for (Customer c : customers) {
            if (c.getId().equals(id)) return c;
        }
        return null;
    }

    private static Reservation findReservationById(String id) {
        for (Reservation r : reservations) {
            if (r.getBookingId().equals(id)) return r;
        }
        return null;
    }

    private static int readInt() {
        while (true) {
            try {
                String line = scanner.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException ex) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                String line = scanner.nextLine();
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException ex) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static void seedSampleData() {
    vehicles.add(new HybridVehicle("C001", "Toyota Aqua", 7500, "Available"));
    vehicles.add(new ElectricVehicle("C002", "Nissan Leaf", 10000, "Available"));
    vehicles.add(new CompactPetrolVehicle("C003", "Toyota Axio", 5000, "Available"));
    vehicles.add(new LuxurySuvVehicle("C004", "BMW X5", 15000, "Available"));

    customers.add(new Customer("930025987V", "Sugath Perera", "0771234567", "amal123@gmail.com"));
    customers.add(new Customer("990512984V", "Naveen Silva", "0777123456", "sara.Silva@gmail.com"));
}

}
