
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SystemData implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<User> users;
    private List<Bill> bills;

    public SystemData() {
        this.users = new ArrayList<>();
        this.bills = new ArrayList<>();
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Bill> getBills() {
        return bills;
    }

    public void setBills(List<Bill> bills) {
        this.bills = bills;
    }
}
