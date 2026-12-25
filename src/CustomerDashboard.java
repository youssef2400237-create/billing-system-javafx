
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CustomerDashboard {
    private Service service;
    private Stage stage;
    private Customer customer;

    public CustomerDashboard(Service service, Stage stage, Customer customer) {
        this.service = service;
        this.stage = stage;
        this.customer = customer;
    }

    public void show() {
        BorderPane root = new BorderPane();
        Button logoutBtn = new Button("Logout");
        logoutBtn.setOnAction(e -> new LoginView(service, stage).show());

        HBox topBar = new HBox(10, new Label("Customer: " + customer.getCustomerName()), logoutBtn);
        topBar.setPadding(new Insets(10));
        root.setTop(topBar);

        VBox content = new VBox(10);
        content.setPadding(new Insets(10));

        TextField searchField = new TextField();
        searchField.setPromptText("Search My Bills...");
        ListView<Bill> billList = new ListView<>();

        Runnable refresh = () -> {
            billList.setItems(FXCollections.observableArrayList(
                    service.searchBills(service.getBillsByCustomer(customer.getUsername()), searchField.getText())));
        };

        searchField.textProperty().addListener((o, old, v) -> refresh.run());

        Button payBtn = new Button("Pay Selected Bill");
        payBtn.setOnAction(e -> {
            Bill selected = billList.getSelectionModel().getSelectedItem();
            if (selected != null && selected.getStatus().equals("UNPAID")) {
                service.payBill(selected.getBillId());
                refresh.run(); // Refresh to show updated status
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Bill Paid Successfully!");
                alert.show();
            }
        });

        refresh.run();
        content.getChildren().addAll(new Label("My Bills"), searchField, billList, payBtn);
        root.setCenter(content);

        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Customer Dashboard");
    }
}
