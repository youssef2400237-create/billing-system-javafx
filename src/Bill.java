
import java.io.Serializable;
import java.time.LocalDate;

public class Bill implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final String STATUS_PAID = "PAID";
    public static final String STATUS_UNPAID = "UNPAID";

    private String billId;
    private double amount;
    private LocalDate date;
    private String status;
    private String companyUsername; // Link to Company
    private String customerUsername; // Link to Customer
    private String details;

    public Bill(String billId, double amount, LocalDate date, String companyUsername, String customerUsername,
            String details) {
        this.billId = billId;
        this.amount = amount;
        this.date = date;
        this.status = STATUS_UNPAID; // Default
        this.companyUsername = companyUsername;
        this.customerUsername = customerUsername;
        this.details = details;
    }

    public String getBillId() {
        return billId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCompanyUsername() {
        return companyUsername;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public String getDetails() {
        return details;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "id='" + billId + '\'' +
                ", amount=" + amount +
                ", status='" + status + '\'' +
                ", company='" + companyUsername + '\'' +
                ", customer='" + customerUsername + '\'' +
                '}';
    }
}
