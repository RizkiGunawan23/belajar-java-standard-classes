import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesApp {
    public static void main(String[] args) {
        Properties properties = new Properties();

        try {
            properties.load(new FileInputStream("src/application.properties"));

            System.out.println(properties.getProperty("name.first"));
            System.out.println(properties.getProperty("name.last"));
            System.out.println(properties.getProperty("address.country"));
            System.out.println(properties.getProperty("address.city"));

            properties.put("education.level", "Associate's Degree");
            System.out.println(properties.getProperty("education.level"));
            properties.store(new FileOutputStream("name.properties"), "User Properties");
        } catch (FileNotFoundException e) {
            System.out.println(e);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
