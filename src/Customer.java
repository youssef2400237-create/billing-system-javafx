
public class Customer extends User {
    private static final long serialVersionUID = 1L;
    private String customerName;

    public Customer(String username, String password, String customerName) {
        super(username, password, "CUSTOMER");
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return super.toString() + ", customerName='" + customerName + "'";
    }
}
