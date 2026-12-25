
import java.io.*;

public class DataManager {
    private static final String FILE_PATH = "data.bin";

    public static void saveData(SystemData data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(data);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    public static SystemData loadData() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("No existing data found. Creating new system data.");
            // Create default admin if no data exists
            SystemData newData = new SystemData();
            newData.getUsers().add(new Admin("admin", "admin"));
            return newData;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (SystemData) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
            return new SystemData(); // Return empty on error to prevent crash
        }
    }
}
