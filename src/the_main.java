
import javafx.application.Application;
import javafx.stage.Stage;

public class the_main extends Application {
    private Service service;

    @Override
    public void start(Stage primaryStage) {
        SystemData data = DataManager.loadData();
        service = new Service(data);

        new LoginView(service, primaryStage).show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
