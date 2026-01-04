package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import utilities.ConfigReader;
import utilities.DBReader;
import utilities.DriverFactory;

import java.io.*;
import java.sql.SQLException;
import java.util.Properties;



public class BaseTest {

    public static Properties testdata = null;
    public static Properties sqldata = null;

    // These will be used by the TestListener
    public static ExtentReports extent;
    public static ExtentTest test;

    public static void cleanScreenshotFolder() {
        String folderPath = System.getProperty("user.dir") + "/screenshots";
        File folder = new File(folderPath);

        if (folder.exists()) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (!file.isDirectory()) {
                        file.delete();
                    }
                }
                System.out.println("Screenshot folder cleaned.");
            }
        } else {
            // If folder doesn't exist, create it
            folder.mkdirs();
        }
    }
    // Thread-safe WebDriver
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    @BeforeClass(alwaysRun = true)
    public void setUp() throws IOException {
        // Set driver from DriverFactory (you must return WebDriver here)
        WebDriver webDriver = DriverFactory.getDriver();
        driver.set(webDriver);
        cleanScreenshotFolder();
        testdata = new Properties();
        sqldata = new Properties();
        try {
            // Load the properties file from the classpath
            InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("testdata.properties");

            if (inputStream == null) {
                throw new RuntimeException("testdata.properties file not found in resources folder");
            }

            testdata.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load testdata.properties: " + e.getMessage());
        }

        try {
            // Load the properties file from the classpath
            InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("sqldata.properties");

            if (inputStream == null) {
                throw new RuntimeException("testdata.properties file not found in resources folder");
            }

            sqldata.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load testdata.properties: " + e.getMessage());
        }

        // Setup DB
        DBReader.createConnection();
    }

    @AfterClass(alwaysRun = true)
    public void shutDown() throws SQLException {
        System.out.println("Database Connection Closed\nTeardown Complete");
        DBReader.con.close();

        getDriver().quit();
        driver.remove(); // clean up thread-local
    }
}
