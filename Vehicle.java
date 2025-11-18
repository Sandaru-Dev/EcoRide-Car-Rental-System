public class Vehicle {
    private String carId;
    private String model;
    private String category;          // "Compact Petrol", "Hybrid"
    private double dailyRate;
    private String availability;      // "Available", "Reserved", "Under Maintenance"

    public Vehicle(String carId, String model, String category,
                   double dailyRate, String availability) {
        this.carId = carId;
        this.model = model;
        this.category = category;
        this.dailyRate = dailyRate;
        this.availability = availability;
    }

    public String getCarId() { return carId; }
    public String getModel() { return model; }
    public String getCategory() { return category; }
    public double getDailyRate() { return dailyRate; }
    public String getAvailability() { return availability; }

    public void setModel(String model) { this.model = model; }
    public void setCategory(String category) { this.category = category; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }
    public void setAvailability(String availability) { this.availability = availability; }

    @Override
    public String toString() {
        return carId + " - " + model + " (" + category + "), Rate: " + dailyRate +
               ", Status: " + availability;
    }
}
