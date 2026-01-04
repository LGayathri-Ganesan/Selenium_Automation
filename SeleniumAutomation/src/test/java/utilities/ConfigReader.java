package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class ConfigReader {
    public static String getDbServer(){return getProperty("DB_SERVER");}
    public static String getDbName(){return getProperty("DB_NAME");}
    public static String getDbUserName(){
        return getProperty("USER_NAME");
    }
    public static String getDbUserPassword(){
        return getProperty("PASSWORD");
    }

    private static Properties properties = new Properties();

    static {
        try {
            // Load the properties file from the classpath
            InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("testdata.properties");

            if (inputStream == null) {
                throw new RuntimeException("testdata.properties file not found in resources folder");
            }

            properties.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load testdata.properties: " + e.getMessage());
        }
    }

    // Method to get property by key
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}