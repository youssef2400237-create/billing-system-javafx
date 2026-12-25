
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;

public class CompanyDashboard {
    private Service service;
    private Stage stage;
    private Company company;

    public CompanyDashboard(Service service, Stage stage, Company company) {
        this.service = service;
        this.stage = stage;
        this.company = company;
    }

    public void show() {
        BorderPane root = new BorderPane();
        Button logoutBtn = new Button("Logout");
        logoutBtn.setOnAction(e -> new LoginView(service, stage).show());

        HBox topBar = new HBox(10, new Label("Company: " + company.getCompanyName()), logoutBtn);
        topBar.setPadding(new Insets(10));
        root.setTop(topBar);

        VBox content = new VBox(10);
        content.setPadding(new Insets(10));

        TextField searchField = new TextField();
        searchField.setPromptText("Search Bills...");
        ListView<Bill> billList = new ListView<>();

        Runnable refresh = () -> {
            billList.setItems(FXCollections.observableArrayList(
                    service.searchBills(service.getBillsByCompany(company.getUsername()), searchField.getText())));
        };

        searchField.textProperty().addListener((o, old, v) -> refresh.run());

        // Add Bill Form
        HBox addBox = new HBox(5);
        TextField billIdF = new TextField();
        billIdF.setPromptText("ID");
        TextField amountF = new TextField();
        amountF.setPromptText("Amount");
        TextField custF = new TextField();
        custF.setPromptText("Customer User");
        TextField detailsF = new TextField();
        detailsF.setPromptText("Details");

        Button addBtn = new Button("Create Bill");
        addBtn.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountF.getText());
                Bill newBill = new Bill(billIdF.getText(), amount, LocalDate.now(), company.getUsername(),
                        custF.getText(), detailsF.getText());
                service.addBill(newBill);
                refresh.run();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        addBox.getChildren().addAll(billIdF, amountF, custF, detailsF, addBtn);

        refresh.run();
        content.getChildren().addAll(new Label("Manage Bills"), searchField, billList, addBox);
        root.setCenter(content);

        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Company Dashboard");
    }
}
