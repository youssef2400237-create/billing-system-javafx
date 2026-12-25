
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {
    private Service service;
    private Stage stage;

    public LoginView(Service service, Stage stage) {
        this.service = service;
        this.stage = stage;
    }

    public void show() {
        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 20;");

        Label title = new Label("Billing System Login");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField userField = new TextField();
        userField.setPromptText("Username");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");

        Button loginBtn = new Button("Login");
        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        loginBtn.setOnAction(e -> {
            User user = service.login(userField.getText(), passField.getText());
            if (user != null) {
                switch (user.getRole()) {
                    case "ADMIN":
                        new AdminDashboard(service, stage, (Admin) user).show();
                        break;
                    case "COMPANY":
                        new CompanyDashboard(service, stage, (Company) user).show();
                        break;
                    case "CUSTOMER":
                        new CustomerDashboard(service, stage, (Customer) user).show();
                        break;
                }
            } else {
                errorLabel.setText("Invalid credentials");
            }
        });

        root.getChildren().addAll(title, userField, passField, loginBtn, errorLabel);
        Scene scene = new Scene(root, 400, 300);
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();
    }
}
