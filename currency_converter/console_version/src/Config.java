import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private static final String CONFIG_FILE = "config.properties";
    public static String API_KEY;

    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            Properties props = new Properties();
            props.load(fis);
            API_KEY = props.getProperty("API_KEY");
        } catch (IOException e) {
            System.err.println("Error loading API key from config.properties");
            API_KEY = "";
        }
    }
}
