package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    By txtUserName = By.xpath("//input[@id='username']");

    By txtUserPassword = By.xpath("//input[@id='password']");

    By btnLogin = By.xpath("//input[@id='login-submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLoginBtn() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.btnLogin));
        element.click();
    }

    public void setTxtUserName(String userName) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.txtUserName));
        element.sendKeys(userName);
    }

    public void setTxtUserPassword(String pwd) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.txtUserPassword));
        element.sendKeys(pwd);
    }

}
