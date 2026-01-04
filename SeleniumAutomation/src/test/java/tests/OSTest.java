package tests;

import base.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import listeners.TestListener;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utilities.ConfigReader;
import utilities.LoginSessionManager;


import static pages.OrdersPage.*;

public class OSTest extends BaseTest {

    @BeforeClass
    public void initPage() {
        if (!LoginSessionManager.ensureLogin(ConfigReader.getProperty("UsrAdmin"), ConfigReader.getProperty("AdminPwd"))) {
            throw new RuntimeException("Login failed");
        }
    }

    @Test(priority = 1, testName = "Checking for the Price without tax field in payments/sale/order", groups = {"Sanity_PR1-T9112"})
    public void priceWithoutTaxInOrder() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxInOrderPage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 2, testName = "Checking for the Price without tax field in payments/sale/", groups = {"Sanity_PR1-T9112"})
    public void priceWithoutTaxInSale() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxInSalePage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }
    @Test(priority = 3, testName = "Checking for the Price without tax field in payments/sale/placeorderfordistributor", groups = {"Sanity_PR1-T9112"})
    public static void priceWithoutTaxInPrimary() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxInPrimaryPage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 4, testName = "Checking Price Calculation of Price without tax in payments/sale/order", groups = {"Sanity_PR1-T9112"})
    public static void priceWithoutTaxCalcInOrder() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxCalcInOrderPage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 5, testName = "Checking Price Calculation of Price without tax in payments/sale/", groups = {"Sanity_PR1-T9112"})
    public static void priceWithoutTaxCalcInSale() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxCalcInSalePage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }
    @Test(priority = 6, testName = "Checking Price Calculation of Price without tax in payments/sale/placeorderfordistributor", groups = {"Sanity_PR1-T9112"})
    public static void priceWithoutTaxCalcInPrimary() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxCalcInPrimaryPage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }
    @Test(priority = 7, testName = "Checking Price when showgstintransaction is 0 in payments/sale/order", groups = {"Sanity_PR1-T9112"})
    public static void priceInOrder() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceInOrderPage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 8, testName = "Checking Price when showgstintransaction is 0 in payments/sale/", groups = {"Sanity_PR1-T9112"})
    public static void priceInSale() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceInSalePage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }
    @Test(priority = 9, testName = "Checking Price when showgstintransaction is 0 in payments/sale/placeorderfordistributor", groups = {"Sanity_PR1-T9112"})
    public static void priceInPrimary() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceInPrimaryPage(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }
    @Test(priority = 10, testName = "Checking Placing Order with Price without tax field in payments/sale/order", groups = {"Sanity_PR1-T9112"})
    public void priceWithoutTaxInPlaceOrder() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxCalcInOrderPage(test);
            placeOrder(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 11, testName = "Checking Placing Order with Price without tax field in payments/sale/", groups = {"Sanity_PR1-T9112"})
    public void priceWithoutTaxInPlaceSale() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxCalcInSalePage(test);
            placeSale(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }
    @Test(priority = 12, testName = "Checking Placing Order with Price without tax field in payments/sale/placeorderfordistributor", groups = {"Sanity_PR1-T9112"})
    public static void priceWithoutTaxInPlacePrimary() throws InterruptedException {
        ExtentTest test = TestListener.getTest();
        try {
            priceWithoutTaxCalcInPrimaryPage(test);
            placeOrder(test);
            test.pass("Page executed successfully");
        } catch (AssertionError | Exception e) {
            test.fail("Test failed in page method: " + e.getMessage());
            throw e;
        }
    }
}
