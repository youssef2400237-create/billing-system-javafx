
public class Company extends User {
    private static final long serialVersionUID = 1L;
    private String companyName;

    public Company(String username, String password, String companyName) {
        super(username, password, "COMPANY");
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    @Override
    public String toString() {
        return super.toString() + ", companyName='" + companyName + "'";
    }
}
