
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.util.Comparator;

public class Service {
    private SystemData data;

    public Service(SystemData data) {
        this.data = data;
    }

    // --- Authentication ---
    public User login(String username, String password) {
        return data.getUsers().stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    // --- User Management (Admin) ---
    public void addUser(User user) {
        data.getUsers().add(user);
        save();
    }

    public void updateUser(String oldUsername, User newUser) {
        for (int i = 0; i < data.getUsers().size(); i++) {
            if (data.getUsers().get(i).getUsername().equals(oldUsername)) {
                data.getUsers().set(i, newUser);
                break;
            }
        }
        save();
    }

    public void removeUser(String username) {
        data.getUsers().removeIf(u -> u.getUsername().equals(username));
        save();
    }

    public List<User> searchUsers(String query) {
        if (query == null || query.isEmpty())
            return data.getUsers();
        String lowerQuery = query.toLowerCase();
        return data.getUsers().stream()
                .filter(u -> u.getUsername().toLowerCase().contains(lowerQuery) ||
                        u.getRole().toLowerCase().contains(lowerQuery) ||
                        (u instanceof Company && ((Company) u).getCompanyName().toLowerCase().contains(lowerQuery)) ||
                        (u instanceof Customer && ((Customer) u).getCustomerName().toLowerCase().contains(lowerQuery)))
                .collect(Collectors.toList());
    }

    // --- Bill Management (Company) ---
    public void addBill(Bill bill) {
        data.getBills().add(bill);
        save();
    }

    public void updateBill(String billId, Bill newBill) {
        for (int i = 0; i < data.getBills().size(); i++) {
            if (data.getBills().get(i).getBillId().equals(billId)) {
                data.getBills().set(i, newBill);
                break;
            }
        }
        save();
    }

    public List<Bill> getBillsByCompany(String companyUsername) {
        return data.getBills().stream()
                .filter(b -> b.getCompanyUsername().equals(companyUsername))
                .collect(Collectors.toList());
    }

    public List<Bill> searchBills(List<Bill> list, String query) {
        if (query == null || query.isEmpty())
            return list;
        String lowerQuery = query.toLowerCase();
        return list.stream()
                .filter(b -> b.getBillId().toLowerCase().contains(lowerQuery) ||
                        b.getDetails().toLowerCase().contains(lowerQuery) ||
                        b.getCustomerUsername().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    // --- Customer Operations ---
    public List<Bill> getBillsByCustomer(String customerUsername) {
        return data.getBills().stream()
                .filter(b -> b.getCustomerUsername().equals(customerUsername))
                .collect(Collectors.toList());
    }

    public void payBill(String billId) {
        data.getBills().stream()
                .filter(b -> b.getBillId().equals(billId))
                .findFirst()
                .ifPresent(b -> {
                    b.setStatus(Bill.STATUS_PAID);
                    save();
                });
    }

    // --- Reports (Admin) ---
    public Map<String, Long> getBillCountPerCompany() {
        return data.getBills().stream()
                .collect(Collectors.groupingBy(Bill::getCompanyUsername, Collectors.counting()));
    }

    public String getCompanyWithMaxBills() {
        return getBillCountPerCompany().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
    }

    public String getCompanyWithMaxRevenue() {
        return data.getBills().stream()
                .collect(Collectors.groupingBy(Bill::getCompanyUsername, Collectors.summingDouble(Bill::getAmount)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
    }

    public Map<String, Long> getBillCountPerCustomer() {
        return data.getBills().stream()
                .collect(Collectors.groupingBy(Bill::getCustomerUsername, Collectors.counting()));
    }

    public String getCustomerWithMaxBills() {
        return getBillCountPerCustomer().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
    }

    public String getCustomerWithMaxRevenue() {
        return data.getBills().stream()
                .collect(Collectors.groupingBy(Bill::getCustomerUsername, Collectors.summingDouble(Bill::getAmount)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
    }

    public double getTotalRevenue() {
        return data.getBills().stream().mapToDouble(Bill::getAmount).sum();
    }

    private void save() {
        DataManager.saveData(data);
    }
}
