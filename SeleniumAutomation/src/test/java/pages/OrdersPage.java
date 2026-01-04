package pages;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utilities.ConfigReader;
import utilities.DriverFactory;
import java.time.Duration;
import java.util.List;
import java.util.Set;


import static utilities.QueryHelper.settingChange;

public class OrdersPage {
    public static WebDriver driver = DriverFactory.getDriver();
    public static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    public static final String url = ConfigReader.getProperty("Url");

    public OrdersPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // REQUIRED!
    }

    // ------------------------WebElements--------------------------------

    public static By zoneSelection = By.xpath("//*[@id='selectwarehouse']/span/div/button");

    public static By zoneSelector = By.xpath("//*[@id='selectwarehouse']/span[1]/div/ul/li[2]/a/label");

    public static By depoSelection = By.xpath("//*[@id='selectwarehouse']/span[2]/div/button");

    public static By depoSelector = By.xpath("//*[@id='selectwarehouse']/span[2]/div/ul/li[2]/a/label");

    public static By depoRadio = By.xpath("//*[@id='outselectdiv']/div[1]/div[1]/div/label[3]");

    public static By depoDropdown = By.id("select2-outletId-container");

    public static By depoSearch = By.xpath("/html/body/span/span/span[1]/input");

    public static By depoButton = By.id("select2-outletId-results");

    public static By skuCaseQty = By.xpath("//*[@id='cases_1']");

    public static By step1Next = By.xpath("//*[@id='wizard']/div[1]/a[2]");

    public static By finish = By.xpath("//*[@id='wizard']/div[1]/a[1]");

    public static By step2Prev = By.xpath("//*[@id='wizard']/div[1]/a[3]");

    public static By priceWithoutTax = By.xpath("//*[@id='addedproducttable']/thead/tr/th[8]");

    public static By priceWithoutTaxSale = By.xpath("//*[@id='addedproducttable']/thead/tr/th[9]");

    public static By zoneSelectorPrimary = By.xpath("//*[@id='selectwarehouse']/span/div/ul/li[6]/a/label");

    public static By depoButtonPrimary = By.xpath("//*[@id='outselectdiv']/div[1]/div[1]/span[1]/div/button");

    public static By skuCaseQtyPrimary = By.id("cases_1");

    public static By skuPrice = By.id("price_1");

    public static By skuPriceCalc = By.xpath("//*[@id='productrow_1_0']/td[6]");

    public static By paymentModeButton = By.xpath("//*[@id='PaymentModeSecond']/span[1]/div/button");

    public static By orderPlaced = By.xpath("//div[contains(@class, 'alert') and contains(text(), 'The ORDER is Placed')]");



    //--------------------Test case operations-------------------------
    public static void goToOrdersPage(String pathUrl) {

        driver.get(url+pathUrl);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.urlToBe(url+pathUrl));

        assert DriverFactory.getDriver().getCurrentUrl().equals(url+pathUrl)
                : url+pathUrl+" Page URL not loaded properly!";
    }
    public static void priceWithoutTaxInOrderPage(ExtentTest test) throws InterruptedException{

        settingChange("showgstintransaction", "1");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/users/getuserinfo");
        goToOrdersPage("/payments/sale/order");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoRadio)).click();
        driver.findElement(depoDropdown).click();
        Thread.sleep(1000);
        driver.findElement(depoSearch).clear();
        driver.findElement(depoSearch).sendKeys("5,Bellandur Hub,05");
        Thread.sleep(1000);
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(depoButton));
        for (WebElement option : options) {
            if (option.getText().contains("5,Bellandur Hub,05")) {
                option.click();
                break;
            }
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String PriceWithoutTaxLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(priceWithoutTax)).getText();
        if(!PriceWithoutTaxLabel.equals("Price without tax")){
            test.fail("Label should not be: " + PriceWithoutTaxLabel);
            Assert.fail("Label matched incorrectly");
        } else {
            test.pass("Label validation passed: " + PriceWithoutTaxLabel);
        }
    }
    public static void priceWithoutTaxInSalePage(ExtentTest test)throws InterruptedException {
        settingChange("showgstintransaction", "1");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/payments/sale/");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoRadio)).click();
        driver.findElement(depoDropdown).click();
        Thread.sleep(1000);
        driver.findElement(depoSearch).clear();
        driver.findElement(depoSearch).sendKeys("5,Bellandur Hub,05");
        Thread.sleep(1000);
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(depoButton));
        for (WebElement option : options) {
            if (option.getText().contains("5,Bellandur Hub,05")) {
                option.click();
                break;
            }
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String PriceWithoutTaxLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(priceWithoutTaxSale)).getText();
        if(!PriceWithoutTaxLabel.equals("Price without tax")){
            test.fail("Label should not be: " + PriceWithoutTaxLabel);
            Assert.fail("Label matched incorrectly");
        } else {
            test.pass("Label validation passed: " + PriceWithoutTaxLabel);
        }
    }

    public static void priceWithoutTaxInPrimaryPage(ExtentTest test)throws InterruptedException {
        settingChange("showgstintransaction", "1");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/payments/sale/placeorderfordistributor");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelectorPrimary)).click();
        // Click the dropdown
        WebElement dropdownButton = wait.until(ExpectedConditions.elementToBeClickable(depoButtonPrimary));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdownButton);

        // Wait up to 10s for the options to become visible
        By optionsLocator = By.xpath("//*[@id='outselectdiv']/div[1]/div[1]/span[1]/div/ul/li");

        try {
            List<WebElement> options = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

            for (WebElement option : options) {
                System.out.println("Option found: " + option.getText());
                if (option.getText().contains("1,Bellandur W1, 1")) {
                    option.click();
                    System.out.println("Clicked the desired option.");
                    break;
                }
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown options never became visible.");
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQtyPrimary)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQtyPrimary)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String PriceWithoutTaxLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(priceWithoutTax)).getText();
        if(!PriceWithoutTaxLabel.equals("Price without tax")){
            test.fail("Label should not be: " + PriceWithoutTaxLabel);
            Assert.fail("Label matched incorrectly");
        } else {
            test.pass("Label validation passed: " + PriceWithoutTaxLabel);
        }
    }
    public static void priceWithoutTaxCalcInOrderPage(ExtentTest test) throws InterruptedException {
        settingChange("showgstintransaction", "1");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/payments/sale/order");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoRadio)).click();
        driver.findElement(depoDropdown).click();
        Thread.sleep(1000);
        driver.findElement(depoSearch).clear();
        driver.findElement(depoSearch).sendKeys("5,Bellandur Hub,05");
        Thread.sleep(1000);
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(depoButton));
        for (WebElement option : options) {
            if (option.getText().contains("5,Bellandur Hub,05")) {
                option.click();
                break;
            }
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        String skuValue = null;
        try {
            skuValue = driver.findElement(skuPrice).getAttribute("value").toLowerCase();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step2Prev))));
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String skuValueInUi = driver.findElement(skuPriceCalc).getText().toLowerCase();
        System.out.println(skuValue+"=="+skuValueInUi);
        if(!skuValueInUi.equals(skuValue)){
            Assert.fail("Calculation is incorrect - "+skuValueInUi);
        } else {
            test.pass("Calculation validation passed: " + skuValueInUi);
        }
    }
    public static void priceWithoutTaxCalcInSalePage(ExtentTest test)throws InterruptedException {
        settingChange("showgstintransaction", "1");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/payments/sale/");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoRadio)).click();
        driver.findElement(depoDropdown).click();
        Thread.sleep(1000);
        driver.findElement(depoSearch).clear();
        driver.findElement(depoSearch).sendKeys("5,Bellandur Hub,05");
        Thread.sleep(1000);
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(depoButton));
        for (WebElement option : options) {
            if (option.getText().contains("5,Bellandur Hub,05")) {
                option.click();
                break;
            }
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        String skuValue = null;
        try {
            skuValue = driver.findElement(skuPrice).getAttribute("value").toLowerCase();
            System.out.println(skuValue);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step2Prev))));
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String skuValueInUi = driver.findElement(skuPriceCalc).getText().toLowerCase();
        System.out.println(skuValue+"=="+skuValueInUi);
        if(!skuValueInUi.equals(skuValue)){
            Assert.fail("Calculation is incorrect - "+skuValueInUi);
        } else {
            test.pass("Calculation validation passed: " + skuValueInUi);
        }
    }
    public static void priceWithoutTaxCalcInPrimaryPage(ExtentTest test)throws InterruptedException {
        settingChange("showgstintransaction", "1");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/payments/sale/placeorderfordistributor");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelectorPrimary)).click();// Click the dropdown
        WebElement dropdownButton = wait.until(ExpectedConditions.elementToBeClickable(depoButtonPrimary));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdownButton);

        // Wait up to 10s for the options to become visible
        By optionsLocator = By.xpath("//*[@id='outselectdiv']/div[1]/div[1]/span[1]/div/ul/li");

        try {
            List<WebElement> options = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

            for (WebElement option : options) {
                System.out.println("Option found: " + option.getText());
                if (option.getText().contains("1,Bellandur W1, 1")) {
                    option.click();
                    System.out.println("Clicked the desired option.");
                    break;
                }
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown options never became visible.");
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        String skuValue = null;
        try {
            skuValue = driver.findElement(skuPrice).getAttribute("value").toLowerCase();
            System.out.println(skuValue);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQtyPrimary)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQtyPrimary)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step2Prev))));
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String skuValueInUi = driver.findElement(skuPriceCalc).getText().toLowerCase();
        System.out.println(skuValue+"=="+skuValueInUi);
        if(!skuValueInUi.equals(skuValue)){
            Assert.fail("Calculation is incorrect - "+skuValueInUi);
        } else {
            test.pass("Calculation validation passed: " + skuValueInUi);
        }
    }
    public static void priceInOrderPage(ExtentTest test) throws InterruptedException{
        settingChange("showgstintransaction", "0");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/users/getuserinfo");
        goToOrdersPage("/payments/sale/order");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoRadio)).click();
        driver.findElement(depoDropdown).click();
        Thread.sleep(1000);
        driver.findElement(depoSearch).clear();
        driver.findElement(depoSearch).sendKeys("5,Bellandur Hub,05");
        Thread.sleep(1000);
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(depoButton));
        for (WebElement option : options) {
            if (option.getText().contains("5,Bellandur Hub,05")) {
                option.click();
                break;
            }
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String PriceWithoutTaxLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(priceWithoutTax)).getText();
        if(!PriceWithoutTaxLabel.equals("Price")){
            test.fail("Label should not be: " + PriceWithoutTaxLabel);
            Assert.fail("Label matched incorrectly");
        } else {
            test.pass("Label validation passed: " + PriceWithoutTaxLabel);
        }
    }
    public static void priceInSalePage(ExtentTest test) throws InterruptedException{
        settingChange("showgstintransaction", "0");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/users/getuserinfo");
        goToOrdersPage("/payments/sale/");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(depoRadio)).click();
        driver.findElement(depoDropdown).click();
        Thread.sleep(1000);
        driver.findElement(depoSearch).clear();
        driver.findElement(depoSearch).sendKeys("5,Bellandur Hub,05");
        Thread.sleep(1000);
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(depoButton));
        for (WebElement option : options) {
            if (option.getText().contains("5,Bellandur Hub,05")) {
                option.click();
                break;
            }
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQty)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String PriceWithoutTaxLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(priceWithoutTaxSale)).getText();
        if(!PriceWithoutTaxLabel.equals("Price")){
            test.fail("Label should not be: " + PriceWithoutTaxLabel);
            Assert.fail("Label matched incorrectly");
        } else {
            test.pass("Label validation passed: " + PriceWithoutTaxLabel);
        }
    }
    public static void priceInPrimaryPage(ExtentTest test) throws InterruptedException{
        settingChange("showgstintransaction", "0");
        settingChange("enterskuprice", "1");
        goToOrdersPage("/users/getuserinfo/");
        goToOrdersPage("/payments/sale/placeorderfordistributor");
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelection)).click();
        wait.until(ExpectedConditions.elementToBeClickable(zoneSelectorPrimary)).click();
        // Click the dropdown
        WebElement dropdownButton = wait.until(ExpectedConditions.elementToBeClickable(depoButtonPrimary));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdownButton);

        // Wait up to 10s for the options to become visible
        By optionsLocator = By.xpath("//*[@id='outselectdiv']/div[1]/div[1]/span[1]/div/ul/li");

        try {
            List<WebElement> options = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

            for (WebElement option : options) {
                System.out.println("Option found: " + option.getText());
                if (option.getText().contains("1,Bellandur W1, 1")) {
                    option.click();
                    System.out.println("Clicked the desired option.");
                    break;
                }
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown options never became visible.");
        }
        Thread.sleep(10000);
        System.out.println("Waiting for SKU's to load");
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQtyPrimary)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(skuCaseQtyPrimary)).sendKeys("1");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        String PriceWithoutTaxLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(priceWithoutTax)).getText();
        if(!PriceWithoutTaxLabel.equals("Price")){
            test.fail("Label should not be: " + PriceWithoutTaxLabel);
            Assert.fail("Label matched incorrectly");
        } else {
            test.pass("Label validation passed: " + PriceWithoutTaxLabel);
        }
    }
    public static void placeSale(ExtentTest test) throws InterruptedException {
        String originalWindow = driver.getWindowHandle();
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", wait.until(ExpectedConditions.elementToBeClickable(step1Next)));
        Thread.sleep(2000);
        WebElement dropdownButton = wait.until(ExpectedConditions.elementToBeClickable(paymentModeButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdownButton);
        By optionsLocator = By.xpath("//*[@id='PaymentModeSecond']/span[1]/div/ul/li");
        try {
            List<WebElement> options = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
            for (WebElement option : options) {
                System.out.println("Option found: " + option.getText());
                if (option.getText().contains("Cash")) {
                    option.click();
                    System.out.println("Clicked the desired option.");
                    break;
                }
            }
        } catch (TimeoutException e) {
            System.out.println("Dropdown options never became visible.");
        }


        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", wait.until(ExpectedConditions.elementToBeClickable(finish)));
        Thread.sleep(10000);
        wait.until(driver -> driver.getWindowHandles().size() > 1);
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        String currentUrl = driver.getCurrentUrl();
        System.out.println("New tab URL: " + currentUrl);
        if (currentUrl.contains("printsalereceipt")) {
            System.out.println("URL contains 'printsalereceipt'.");
        } else {
            throw new AssertionError("URL does not contain 'printsalereceipt'. Found: " + currentUrl);
        }

        if (currentUrl.contains("paymentId=")) {
            String paymentId = currentUrl.split("paymentId=")[1];
            test.info("Payment Info: "+currentUrl);
        }
        driver.close();
        driver.switchTo().window(originalWindow);
    }
    public static void placeOrder(ExtentTest test) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(step1Next))));
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", (wait.until(ExpectedConditions.elementToBeClickable(finish))));
        Thread.sleep(5000);
        String orderPlacedText = wait.until(ExpectedConditions.visibilityOfElementLocated(orderPlaced)).getText();
        System.out.println(orderPlacedText);
        if(!orderPlacedText.equals("The ORDER is Placed")){
            test.fail("Order error: " + orderPlacedText);
            Assert.fail("Order Test failed");
        } else {
            test.pass("Order placement passed: " + orderPlacedText);
        }

    }
}