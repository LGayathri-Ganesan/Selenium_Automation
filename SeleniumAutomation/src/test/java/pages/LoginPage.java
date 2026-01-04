package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.DriverFactory;


import java.time.Duration;

public class LoginPage {

    public void goToLoginPage(String url) {
        DriverFactory.getDriver().get(url + "/users/login");
    }

    public void login(String username, String password) {
        DriverFactory.getDriver().findElement(By.xpath("//input[@name='data[User][username]']")).sendKeys(username);
        DriverFactory.getDriver().findElement(By.xpath("//input[@name='data[User][password]']")).sendKeys(password);
        DriverFactory.getDriver().findElement(By.xpath("//input[@value='Login']")).click();

        new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.not(
                        ExpectedConditions.urlContains("/users/login")));
    }
}
