public class Invoice {
    private String invoiceId;
    private Reservation reservation;
    private double basePrice;
    private double extraKmCharge;
    private double discount;
    private double tax;
    private double depositDeduction;
    private double finalPayable;

    public Invoice(String invoiceId, Reservation reservation,
                   double basePrice, double extraKmCharge,
                   double discount, double tax,
                   double depositDeduction, double finalPayable) {
        this.invoiceId = invoiceId;
        this.reservation = reservation;
        this.basePrice = basePrice;
        this.extraKmCharge = extraKmCharge;
        this.discount = discount;
        this.tax = tax;
        this.depositDeduction = depositDeduction;
        this.finalPayable = finalPayable;
    }

    @Override
    public String toString() {
        Vehicle v = reservation.getVehicle();
        return """
               ================== INVOICE ==================
               Invoice ID   : %s
               Booking ID   : %s
               Customer     : %s
               Car          : %s (%s)
               Daily Rate   : LKR %.2f
               Rental Days  : %d
               Base Price   : LKR %.2f
               Extra Km     : LKR %.2f
               Discount     : LKR %.2f
               Tax          : LKR %.2f
               Deposit      : - LKR %.2f
               ---------------------------------------------
               Final Payable: LKR %.2f
               =============================================
               """.formatted(
                invoiceId,
                reservation.getBookingId(),
                reservation.getCustomer().getName(),
                v.getModel(),
                v.getCategory(),
                v.getDailyRate(),
                reservation.getDays(),
                basePrice,
                extraKmCharge,
                discount,
                tax,
                depositDeduction,
                finalPayable
        );
    }
}
