
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;// all of that to make user interface 

public class AdminDashboard {
    private Service service;
    private Stage stage;
    private Admin admin;

    public AdminDashboard(Service service, Stage stage, Admin admin) {
        this.service = service;
        this.stage = stage;
        this.admin = admin;
    }//to make opject and pass it 

    public void show() {
        BorderPane root = new BorderPane();//make screan two half 
        TabPane tabPane = new TabPane();//divided bill and the usre  

        tabPane.getTabs().add(createUserTab());//make tap
        tabPane.getTabs().add(createReportsTab());
        tabPane.getTabs().add(createBillsTab());

        Button logoutBtn = new Button("Logout");
        logoutBtn.setOnAction(e -> new LoginView(service, stage).show());//make tab for logout

        HBox topBar = new HBox(10, new Label("Welcome Admin: " + admin.getUsername()), logoutBtn);
        topBar.setPadding(new Insets(10));
        root.setTop(topBar);
        root.setCenter(tabPane);

        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Admin Dashboard");
    }

    private Tab createUserTab() {
        VBox content = new VBox(10);
        content.setPadding(new Insets(10));

        TextField searchField = new TextField();
        searchField.setPromptText("Search Users...");
        ListView<User> userList = new ListView<>();
        userList.setItems(FXCollections.observableArrayList(service.searchUsers("")));

        searchField.textProperty().addListener((obs, old, newVal) -> {
            userList.setItems(FXCollections.observableArrayList(service.searchUsers(newVal)));
        });

        // Add User Form (Simplified)
        HBox addBox = new HBox(5);
        TextField newUsername = new TextField();
        newUsername.setPromptText("User");
        TextField newPass = new TextField();
        newPass.setPromptText("Pass");
        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("ADMIN", "COMPANY", "CUSTOMER");
        TextField extraField = new TextField();
        extraField.setPromptText("Company/Customer Name");

        Button addBtn = new Button("Add User");
        addBtn.setOnAction(e -> {
            String role = roleBox.getValue();
            if (role != null && !newUsername.getText().isEmpty()) {
                if (role.equals("ADMIN"))
                    service.addUser(new Admin(newUsername.getText(), newPass.getText()));
                else if (role.equals("COMPANY"))
                    service.addUser(new Company(newUsername.getText(), newPass.getText(), extraField.getText()));
                else if (role.equals("CUSTOMER"))
                    service.addUser(new Customer(newUsername.getText(), newPass.getText(), extraField.getText()));
                userList.setItems(FXCollections.observableArrayList(service.searchUsers(searchField.getText())));
            }
        });

        addBox.getChildren().addAll(newUsername, newPass, roleBox, extraField, addBtn);

        Button removeBtn = new Button("Remove Selected");
        removeBtn.setOnAction(e -> {
            User selected = userList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                service.removeUser(selected.getUsername());
                userList.setItems(FXCollections.observableArrayList(service.searchUsers(searchField.getText())));
            }
        });

        content.getChildren().addAll(new Label("Manage Users"), searchField, userList, addBox, removeBtn);
        return new Tab("Users", content);
    }

    private Tab createReportsTab() {
        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        Button refreshBtn = new Button("Refresh Reports");
        TextArea reportArea = new TextArea();
        reportArea.setEditable(false);

        Runnable updateReports = () -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Total Revenue: ").append(service.getTotalRevenue()).append("\n");
            sb.append("Company Max Bills: ").append(service.getCompanyWithMaxBills()).append("\n");
            sb.append("Company Max Revenue: ").append(service.getCompanyWithMaxRevenue()).append("\n");
            sb.append("Customer Max Bills: ").append(service.getCustomerWithMaxBills()).append("\n");
            sb.append("Customer Max Revenue: ").append(service.getCustomerWithMaxRevenue()).append("\n");

            sb.append("\nBill Counts Per Company:\n").append(service.getBillCountPerCompany());
            sb.append("\nBill Counts Per Customer:\n").append(service.getBillCountPerCustomer());
            reportArea.setText(sb.toString());
        };

        refreshBtn.setOnAction(e -> updateReports.run());
        updateReports.run(); // Initial load

        content.getChildren().addAll(new Label("System Reports"), refreshBtn, reportArea);
        return new Tab("Reports", content);
    }

    private Tab createBillsTab() {
      
        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        ListView<Bill> allBills = new ListView<>();

        content.getChildren().add(new Label("Bill Details are available in Reports tab mostly."));
        return new Tab("Bills View", content);
    }
}
