package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportClass {
    public static ExtentSparkReporter reporter;
    public static ExtentReports extent;
    public static ExtentTest test;
    public static ExtentReports reportSetUp() {
        String path = System.getProperty("user.dir") + "/reports/index.html";
        reporter = new ExtentSparkReporter(path);

        // Set title and theme
        reporter.config().setDocumentTitle("Bizom OS Automation Report");
        reporter.config().setReportName("Bizom Order & Sale Web Automation Report");
        reporter.config().setTheme(Theme.STANDARD);
        reporter.config().enableTimeline(true);
        reporter.config().setCSS(
                ".report-name { font-size: 28px !important; font-family: 'Arial Black', Gadget, sans-serif !important; color: #00BCD4 !important; }" +
                        "body, .test-content, .test-status, .details { font-size: 20px !important; }" +
                        ".nav-wrapper { background-color: #263238 !important; }" +
                        ".card .chart { height: 600px !important; }" +
                        ".card canvas { height: 100% !important; width: 100% !important; }" +
                        ".card-title { font-size: 22px !important; font-weight: bold !important; }"
        );

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Module", "Order & Sale");
        return extent;
    }
}