import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Reservation {
    public static final double DEPOSIT = 5000.0;

    private String bookingId;
    private Customer customer;
    private Vehicle vehicle;
    private LocalDate startDate;
    private LocalDate endDate;
    private int expectedKm;
    private LocalDateTime createdAt;
    private String status;   // "New", "Confirmed", "Cancelled"

    public Reservation(String bookingId, Customer customer, Vehicle vehicle,
                       LocalDate startDate, LocalDate endDate,
                       int expectedKm, LocalDateTime createdAt,
                       String status) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.expectedKm = expectedKm;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Vehicle getVehicle() { return vehicle; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getExpectedKm() { return expectedKm; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getStatus() { return status; }

    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setExpectedKm(int expectedKm) { this.expectedKm = expectedKm; }
    public void setStatus(String status) { this.status = status; }

    public long getDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1; // inclusive
    }

    public boolean canModify() {
        long hours = ChronoUnit.HOURS.between(createdAt, LocalDateTime.now());
        return hours <= 48;  // 2 days
    }

    @Override
    public String toString() {
        return bookingId + " - " + customer.getName() + " - " +
                vehicle.getModel() + " [" + startDate + " to " + endDate +
                "], Status: " + status;
    }
}
